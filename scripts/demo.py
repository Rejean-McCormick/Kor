"""Local HTTP demo; no external messages or claimed owner effects."""
import argparse,hashlib,json
from pathlib import Path
from urllib.parse import urlparse
import httpx
p=argparse.ArgumentParser();p.add_argument('--base',default='http://127.0.0.1:8080');p.add_argument('--token-file',type=Path,default=Path('var/local/token.txt'));args=p.parse_args()
with httpx.Client(base_url=args.base,headers={'Authorization':'Bearer '+args.token_file.read_text().strip()},timeout=20,trust_env=urlparse(args.base).hostname not in {'localhost','127.0.0.1'}) as c:
    me=c.get('/v1/me');me.raise_for_status()
    projection={'projection_specversion':'korio/2.0','projection_id':'demo-projection-0001','interaction_ref':{'id':'demo-owner-interaction-0001','specversion':'ik/1.1','class':'event','profile':{'id':'orgo.work.instruction.published','version':'1.1.0'}},'audience':{'subject_ref':me.json()['subject']},'presentation':{'kind':'instruction','title':'Bienvenue dans Kor','summary':'Projection de démonstration persistée et synchronisable.','body':'Aucune tâche métier ni autorité n’est créée par cette démonstration.'},'created_at':'2026-01-01T00:00:00Z'}
    result=c.post('/v1/projections',json=projection);result.raise_for_status()
    sync=c.get('/v1/sync/projections');sync.raise_for_status()
    rendered=c.post('/v1/email/render',json={'projection_id':projection['projection_id'],'profile':'compatible'});rendered.raise_for_status()
    raw=b'From: demo@localhost\r\nContent-Type: text/plain\r\n\r\nACCEPT\r\n'
    mail=c.post('/v1/email/ingress',content=raw,headers={'Content-Type':'message/rfc822'});mail.raise_for_status()
    source=c.get('/v1/artifacts/'+hashlib.sha256(raw).hexdigest());source.raise_for_status();assert source.content==raw
    print(json.dumps({'projections_synced':len(sync.json()['items']),'rendered_email_bytes':len(rendered.content),'email_state':mail.json()['state'],'business_effect_created':mail.json()['effect_created'],'raw_source_integrity':True},indent=2))
