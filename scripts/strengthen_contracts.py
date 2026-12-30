"""One-time migration of proposals; does not register any owner profile."""
import json,shutil
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
if not list((ROOT/'profiles').glob('*-1.0.0.profile.json')):
    print('Already migrated; no changes');raise SystemExit(0)
archive=ROOT/'profiles/legacy/0.4';archive.mkdir(parents=True,exist_ok=True)
shutil.copytree(ROOT/'profiles/payloads',archive/'payloads',dirs_exist_ok=True)
for file in (ROOT/'profiles').glob('*.json'):shutil.copy2(file,archive/file.name)
def string(n=500):return {'type':'string','minLength':1,'maxLength':n}
def date():return {'type':'string','format':'date-time'}
def revision():return {'type':'integer','minimum':1}
fields={
'assignment-changed':{'assignment_ref':string(),'task_ref':string(),'subject_ref':string(),'state':{'enum':['assigned','unassigned','revoked']},'owner_revision':revision(),'changed_at':date()},
'human-read':{'interaction_id':string(200),'subject_ref':string(),'observed_at':date(),'consent_policy_ref':string()},
'human-response-submit':{'context_ref':string(),'response_schema_ref':string(),'response':{'type':'object','minProperties':1}},
'location-session-changed':{'session_id':string(200),'task_ref':string(),'subject_ref':string(),'state':{'enum':['active','stopped','expired','revoked']},'changed_at':date(),'expires_at':date(),'purpose':string(),'version':revision()},
'role-proposal-published':{'proposal_ref':string(),'role_ref':string(),'subject_ref':string(),'respond_by':date(),'owner_revision':revision()},
'work-acknowledge':{'instruction_ref':string(),'work_ref':string(),'instruction_revision':revision(),'acknowledged_at':date()},
'work-instruction-published':{'instruction_ref':string(),'work_ref':string(),'owner_revision':revision(),'summary':string(4000),'published_at':date()},
'work-status-submit':{'work_ref':string(),'checkpoint_ref':string(),'reported_at':date(),'report':string(4000)},
'availability-changed':{'version':revision()},
'contribution-submit':{'context_ref':string(),'text':string(20000)},
'evidence-submit':{'evidence_kind':string(120),'artifact_ref_ids':{'type':'array','minItems':1,'maxItems':100,'uniqueItems':True,'items':string()}},
 'task-offer-published':{'owner_revision':revision(),'allowed_responses':{'type':'array','minItems':1,'maxItems':2,'uniqueItems':True,'items':{'enum':['accept','decline']}}},
 'task-offer-respond':{},'role-proposal-respond':{}}
index={'status':'target-proposals-not-owner-registered','version':'1.1.0','profiles':[]}
def save(path,data):path.write_text(json.dumps(data,indent=2,ensure_ascii=False)+'\n')
for old in sorted((ROOT/'profiles').glob('*-1.0.0.profile.json')):
    name=old.name.removesuffix('-1.0.0.profile.json');descriptor=json.loads(old.read_text());old_schema=ROOT/'profiles/payloads'/f'{name}-1.0.0.schema.json';schema=json.loads(old_schema.read_text())
    schema['$id']=schema['$id'].replace('1.0.0','1.1.0');schema['properties']['schema_version']['const']='1.1.0';schema['additionalProperties']=False
    schema['properties']['extensions']={'type':'object','maxProperties':30};schema['properties'].update(fields[name]);schema['required']=list(dict.fromkeys(schema['required']+list(fields[name])))
    for key in schema['required']:
        prop=schema['properties'][key]
        if isinstance(prop.get('type'),list):prop['type']=[k for k in prop['type'] if k!='null']
        if prop.get('type') in ('string',['string']):prop.setdefault('minLength',1)
    descriptor['version']='1.1.0';descriptor['payload_schema']=schema['$id']
    save(ROOT/'profiles'/f'{name}-1.1.0.profile.json',descriptor);save(ROOT/'profiles/payloads'/f'{name}-1.1.0.schema.json',schema)
    old.unlink();old_schema.unlink();index['profiles'].append({'id':descriptor['id'],'version':'1.1.0','descriptor':f'{name}-1.1.0.profile.json','admitted':False})
save(ROOT/'profiles/index.json',index)
p=ROOT/'schemas/pending-interaction.schema.json';s=json.loads(p.read_text());s['$id']=s['$id'].replace('/1.0/','/2.0/')
s['properties']['transport_state']['enum']=['queued','sending','transported','retry_wait','failed'];s['properties']['admission_state']={'enum':['unknown','accepted','rejected','blocked']};s['properties']['outcome_state']={'enum':['unknown','succeeded','failed']};s['required']+=['admission_state','outcome_state'];s['$comment']='Canonical receipt validation belongs to the pinned owner binding. No client status is authoritative.';save(p,s)
