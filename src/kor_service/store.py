import json
import sqlite3
import time
import uuid
from contextlib import contextmanager
from cryptography.fernet import Fernet
from .auth import Principal
from .common import Problem, now, digest, json_bytes

DDL = '''
CREATE TABLE IF NOT EXISTS schema_version(version INTEGER NOT NULL);
INSERT INTO schema_version SELECT 1 WHERE NOT EXISTS(SELECT 1 FROM schema_version);
CREATE TABLE IF NOT EXISTS objects(tenant TEXT,subject TEXT,kind TEXT,id TEXT,revision INTEGER,data BLOB,updated_at TEXT,PRIMARY KEY(tenant,subject,kind,id));
CREATE TABLE IF NOT EXISTS changes(seq INTEGER PRIMARY KEY AUTOINCREMENT,tenant TEXT,subject TEXT,kind TEXT,id TEXT,revision INTEGER,deleted INTEGER);
CREATE INDEX IF NOT EXISTS change_scope ON changes(tenant,subject,kind,seq);
CREATE TABLE IF NOT EXISTS blobs(tenant TEXT,subject TEXT,digest TEXT,data BLOB,size INTEGER,media_type TEXT,created_at TEXT,PRIMARY KEY(tenant,subject,digest));
CREATE TABLE IF NOT EXISTS jobs(
 tenant TEXT NOT NULL,subject TEXT NOT NULL,id TEXT NOT NULL,idem_scope TEXT NOT NULL,idem_key TEXT NOT NULL,fingerprint TEXT NOT NULL,
 envelope BLOB NOT NULL,principal BLOB NOT NULL,transport TEXT NOT NULL DEFAULT 'queued',admission TEXT NOT NULL DEFAULT 'unknown',outcome TEXT NOT NULL DEFAULT 'unknown',
 receipt BLOB,owner_ref TEXT,owner_revision INTEGER NOT NULL DEFAULT 0,attempts INTEGER NOT NULL DEFAULT 0,next_attempt REAL NOT NULL DEFAULT 0,
 lease_until REAL NOT NULL DEFAULT 0,lease_token TEXT,last_error TEXT,created_at TEXT NOT NULL,
 PRIMARY KEY(tenant,subject,id),UNIQUE(tenant,subject,idem_scope,idem_key));
CREATE INDEX IF NOT EXISTS due_jobs ON jobs(transport,next_attempt,lease_until);
CREATE TABLE IF NOT EXISTS intents(seq INTEGER PRIMARY KEY AUTOINCREMENT,tenant TEXT,subject TEXT,kind TEXT,object_id TEXT,revision INTEGER,data BLOB,state TEXT DEFAULT 'awaiting_binding',UNIQUE(tenant,subject,kind,object_id,revision));
'''

class Store:
    def __init__(self, path, key):
        self.path = path; self.crypto = Fernet(key)
        path.parent.mkdir(parents=True, exist_ok=True)
        with self.connection() as db:
            db.execute('PRAGMA journal_mode=WAL'); db.executescript(DDL)
            if db.execute('SELECT version FROM schema_version').fetchone()[0] != 1: raise ValueError('Unsupported migration')
        path.chmod(0o600)
    @contextmanager
    def connection(self):
        db = sqlite3.connect(self.path, timeout=15, isolation_level=None); db.row_factory = sqlite3.Row
        db.execute('PRAGMA synchronous=FULL')
        try: yield db
        finally: db.close()
    @contextmanager
    def transaction(self):
        with self.connection() as db:
            db.execute('BEGIN IMMEDIATE')
            try:
                yield db; db.commit()
            except BaseException:
                db.rollback(); raise
    def enc(self, value): return self.crypto.encrypt(json_bytes(value))
    def dec(self, value): return json.loads(self.crypto.decrypt(value)) if value is not None else None
    def get(self, p, kind, identifier):
        with self.connection() as db:
            r = db.execute('SELECT data,revision FROM objects WHERE tenant=? AND subject=? AND kind=? AND id=?', (p.tenant,p.subject,kind,identifier)).fetchone()
        if r is None: raise Problem(404,'not_found','Object not found or not visible')
        return self.dec(r[0]),r[1]
    def list(self,p,kind):
        with self.connection() as db:
            rows=db.execute('SELECT data,revision FROM objects WHERE tenant=? AND subject=? AND kind=? ORDER BY id LIMIT 500',(p.tenant,p.subject,kind)).fetchall()
        return [(self.dec(r[0]),r[1]) for r in rows]
    def put(self,p,kind,identifier,data,expected=None,immutable=False,emit=False):
        scope=(p.tenant,p.subject,kind,identifier)
        with self.transaction() as db:
            row=db.execute('SELECT revision,data FROM objects WHERE tenant=? AND subject=? AND kind=? AND id=?',scope).fetchone()
            current=row[0] if row else 0
            if immutable and row:
                if self.dec(row[1])==data: return current
                raise Problem(409,'immutable_conflict','Immutable identifiers cannot be overwritten')
            if expected is not None and expected!=current: raise Problem(409,'revision_conflict','Refresh current revision before retrying')
            revision=current+1
            db.execute('INSERT INTO objects VALUES(?,?,?,?,?,?,?) ON CONFLICT(tenant,subject,kind,id) DO UPDATE SET revision=excluded.revision,data=excluded.data,updated_at=excluded.updated_at',scope+(revision,self.enc(data),now()))
            db.execute('INSERT INTO changes(tenant,subject,kind,id,revision,deleted) VALUES(?,?,?,?,?,0)',scope+(revision,))
            if emit:
                # Local intent, not an invented IK envelope. Atomic with local commit.
                db.execute('INSERT INTO intents(tenant,subject,kind,object_id,revision,data) VALUES(?,?,?,?,?,?)',scope+(revision,self.enc(data)))
        return revision
    def delete(self,p,kind,identifier):
        scope=(p.tenant,p.subject,kind,identifier)
        with self.transaction() as db:
            row=db.execute('SELECT revision FROM objects WHERE tenant=? AND subject=? AND kind=? AND id=?',scope).fetchone()
            if row is None: raise Problem(404,'not_found','Object not found or not visible')
            db.execute('DELETE FROM objects WHERE tenant=? AND subject=? AND kind=? AND id=?',scope)
            db.execute('INSERT INTO changes(tenant,subject,kind,id,revision,deleted) VALUES(?,?,?,?,?,1)',scope+(row[0]+1,))
    def sync_kind(self,p,kind,cursor,limit,*,id_field,data_field):
        with self.connection() as db:
            rows=db.execute("SELECT * FROM changes WHERE tenant=? AND subject=? AND kind=? AND seq>? ORDER BY seq LIMIT ?",(p.tenant,p.subject,kind,cursor,limit)).fetchall()
            items=[]; consumed=cursor; size=0
            for r in rows:
                current=db.execute("SELECT data,revision FROM objects WHERE tenant=? AND subject=? AND kind=? AND id=?",(p.tenant,p.subject,kind,r['id'])).fetchone()
                item={id_field:r['id'],'revision':current[1] if current else r['revision'],'deleted':current is None,data_field:self.dec(current[0]) if current else None}
                item_size=len(json_bytes(item))
                if items and size+item_size>1_048_576: break
                items.append(item);size+=item_size;consumed=r['seq']
        return {'items':items,'next_cursor':str(consumed),'has_more':bool(rows) and (len(rows)==limit or consumed!=rows[-1]['seq'])}
    def sync(self,p,cursor,limit):
        return self.sync_kind(p,'projection',cursor,limit,id_field='projection_id',data_field='projection')
    def sync_mobile_surfaces(self,p,cursor,limit):
        return self.sync_kind(p,'mobile_surface',cursor,limit,id_field='surface_id',data_field='surface')
    def put_blob(self,p,data,media_type,quota):
        sha=digest(data)
        with self.transaction() as db:
            if not db.execute('SELECT 1 FROM blobs WHERE tenant=? AND subject=? AND digest=?',(p.tenant,p.subject,sha)).fetchone():
                used=db.execute('SELECT COALESCE(SUM(size),0) FROM blobs WHERE tenant=? AND subject=?',(p.tenant,p.subject)).fetchone()[0]
                if used+len(data)>quota: raise Problem(413,'storage_quota','Subject storage quota exceeded')
                db.execute('INSERT INTO blobs VALUES(?,?,?,?,?,?,?)',(p.tenant,p.subject,sha,self.crypto.encrypt(data),len(data),media_type,now()))
        return {'digest_sha256':sha,'size_bytes':len(data),'media_type':media_type,'source_ref':'kor-source:sha256:'+sha}
    def get_blob(self,p,sha):
        with self.connection() as db:
            row=db.execute('SELECT data,media_type FROM blobs WHERE tenant=? AND subject=? AND digest=?',(p.tenant,p.subject,sha)).fetchone()
        if row is None: raise Problem(404,'not_found','Source not found or not visible')
        data=self.crypto.decrypt(row[0])
        if digest(data)!=sha: raise Problem(500,'integrity_failure','Stored source failed integrity verification')
        return data,row[1]
    def delete_blob(self,p,sha):
        with self.transaction() as db:
            row=db.execute('SELECT 1 FROM blobs WHERE tenant=? AND subject=? AND digest=?',(p.tenant,p.subject,sha)).fetchone()
            if row is None: raise Problem(404,'not_found','Source not found or not visible')
            db.execute('DELETE FROM blobs WHERE tenant=? AND subject=? AND digest=?',(p.tenant,p.subject,sha))
    def status_row(self,r):
        return {'interaction_id':r['id'],'transport_state':r['transport'],'admission_state':r['admission'],'outcome_state':r['outcome'],'attempt_count':r['attempts'],'ik_receipt':self.dec(r['receipt']),'owner_state_ref':r['owner_ref'],'last_error_code':r['last_error']}
    def status(self,p,identifier):
        with self.connection() as db:
            row=db.execute('SELECT * FROM jobs WHERE tenant=? AND subject=? AND id=?',(p.tenant,p.subject,identifier)).fetchone()
        if row is None: raise Problem(404,'not_found','Interaction not found or not visible')
        return self.status_row(row)
    def submit(self,p,envelope,v):
        if not all(isinstance(x,str) and x for x in [v.id,v.idempotency_key,v.idempotency_scope,v.fingerprint]): raise Problem(503,'invalid_binding','Canonical binding returned incomplete identity')
        with self.transaction() as db:
            existing=db.execute('SELECT * FROM jobs WHERE tenant=? AND subject=? AND (id=? OR (idem_scope=? AND idem_key=?))',(p.tenant,p.subject,v.id,v.idempotency_scope,v.idempotency_key)).fetchall()
            if existing:
                if any(r['fingerprint']!=v.fingerprint or r['idem_scope']!=v.idempotency_scope or r['idem_key']!=v.idempotency_key for r in existing): raise Problem(409,'idempotency_conflict','Identity/key reused for different canonical request')
                return self.status_row(existing[0])
            db.execute('INSERT INTO jobs(tenant,subject,id,idem_scope,idem_key,fingerprint,envelope,principal,created_at) VALUES(?,?,?,?,?,?,?,?,?)',(p.tenant,p.subject,v.id,v.idempotency_scope,v.idempotency_key,v.fingerprint,self.enc(envelope),self.enc({'tenant':p.tenant,'subject':p.subject,'scopes':sorted(p.scopes)}),now()))
        return self.status(p,v.id)
    def claim(self,clock=None):
        clock=time.time() if clock is None else clock
        with self.transaction() as db:
            row=db.execute("SELECT * FROM jobs WHERE ((transport IN ('queued','retry_wait') AND next_attempt<=?) OR (transport='sending' AND lease_until<?)) ORDER BY created_at LIMIT 1",(clock,clock)).fetchone()
            if row is None: return None
            token=str(uuid.uuid4())
            db.execute("UPDATE jobs SET transport='sending',attempts=attempts+1,lease_until=?,lease_token=? WHERE tenant=? AND subject=? AND id=?",(clock+60,token,row['tenant'],row['subject'],row['id']))
            result=dict(row);result['lease_token']=token;result['attempts']+=1
            return result
    def finish(self,row,observation=None,error=None):
        with self.transaction() as db:
            current=db.execute('SELECT * FROM jobs WHERE tenant=? AND subject=? AND id=? AND lease_token=?',(row['tenant'],row['subject'],row['id'],row['lease_token'])).fetchone()
            if current is None: return False
            transport='failed' if error and row['attempts']>=10 else 'retry_wait' if error else 'transported'
            db.execute('UPDATE jobs SET transport=?,lease_until=0,lease_token=NULL,next_attempt=?,last_error=? WHERE tenant=? AND subject=? AND id=?',(transport,time.time()+min(3600,2**min(row['attempts'],11)),error,row['tenant'],row['subject'],row['id']))
            if observation: self.observe(db,current,observation)
        return True
    def observe(self,db,row,o):
        if o.interaction_id!=row['id'] or o.admission not in {'unknown','accepted','rejected','blocked'} or o.outcome not in {'unknown','succeeded','failed'} or type(o.owner_revision) is not int or o.owner_revision<0: raise Problem(502,'invalid_owner_observation','Invalid owner observation')
        if o.admission!='unknown' and not o.receipt: raise Problem(502,'missing_receipt','Admission requires canonical receipt')
        if o.outcome!='unknown' and not (o.receipt or o.owner_state_ref): raise Problem(502,'missing_outcome_evidence','Outcome requires authoritative evidence')
        if o.owner_revision<row['owner_revision']: return
        if row['outcome']!='unknown' and o.outcome not in {'unknown',row['outcome']}: raise Problem(409,'terminal_outcome_conflict','Conflicting terminal observations')
        if row['admission']=='rejected' and o.admission=='accepted': raise Problem(409,'admission_conflict','Rejected interaction cannot silently become accepted')
        admission=o.admission if o.admission!='unknown' else row['admission']
        outcome=o.outcome if o.outcome!='unknown' else row['outcome']
        if admission=='rejected' and outcome=='succeeded': raise Problem(502,'invalid_owner_observation','Rejected interactions cannot succeed')
        db.execute('UPDATE jobs SET admission=?,outcome=?,receipt=COALESCE(?,receipt),owner_ref=COALESCE(?,owner_ref),owner_revision=? WHERE tenant=? AND subject=? AND id=?',(admission,outcome,self.enc(o.receipt) if o.receipt else None,o.owner_state_ref,o.owner_revision,row['tenant'],row['subject'],row['id']))
    def reconcile(self,p,identifier,binding):
        with self.connection() as db:
            row=db.execute('SELECT * FROM jobs WHERE tenant=? AND subject=? AND id=?',(p.tenant,p.subject,identifier)).fetchone()
        if row is None: raise Problem(404,'not_found','Interaction not found or not visible')
        observation=binding.reconcile(self.dec(row['envelope']),p)
        if observation:
            with self.transaction() as db:
                current=db.execute('SELECT * FROM jobs WHERE tenant=? AND subject=? AND id=?',(p.tenant,p.subject,identifier)).fetchone()
                self.observe(db,current,observation)
        return self.status(p,identifier)

class Worker:
    def __init__(self,store,binding): self.store,self.binding=store,binding
    def once(self):
        row=self.store.claim()
        if row is None: return False
        try:
            data=self.store.dec(row['principal']);p=Principal(data['tenant'],data['subject'],frozenset(data['scopes']))
            envelope=self.store.dec(row['envelope']);v=self.binding.validate(envelope,p)
            if v.fingerprint!=row['fingerprint']: raise Problem(409,'binding_fingerprint_changed','Canonical fingerprint changed')
            self.store.finish(row,self.binding.deliver(envelope,p))
        except Exception as exc:
            self.store.finish(row,error=exc.code if isinstance(exc,Problem) else 'delivery_unavailable')
        return True
