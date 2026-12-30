import base64,json,time
from concurrent.futures import ThreadPoolExecutor
from datetime import timedelta
import pytest
from fastapi.testclient import TestClient
from kor_service.app import create_app
from kor_service.auth import Principal
from kor_service.common import now,instant,digest
from kor_service.ik import Observation
from conftest import headers,projection,envelope,mobile_surface

def test_auth_scope_and_isolation(harness):
    c,_,_,_=harness
    assert c.get('/v1/sync/projections').status_code==401
    assert c.post('/v1/projections',json=projection(),headers=headers('reader')).status_code==403
    assert c.post('/v1/projections',json=projection(),headers=headers()).status_code==201
    for token in ['bob','other']:
        assert c.get('/v1/korios/projection-0001',headers=headers(token)).status_code==404
        assert c.get('/v1/sync/projections',headers=headers(token)).json()['items']==[]
    assert c.get('/v1/korios/projection-0001',headers=headers()).json()['presentation']['title']=='Mission terrain'

def test_sync_immutability_and_tombstones(harness):
    c,_,_,_=harness
    for i in range(3):assert c.post('/v1/projections',json=projection(f'projection-{i:04}'),headers=headers()).status_code==201
    page=c.get('/v1/sync/projections?limit=2',headers=headers()).json();assert len(page['items'])==2 and page['has_more']
    second=c.get('/v1/sync/projections?cursor='+page['next_cursor'],headers=headers()).json();assert len(second['items'])==1
    changed=projection('projection-0000');changed['presentation']['title']='Modified'
    assert c.post('/v1/projections',json=changed,headers=headers()).status_code==409
    assert c.delete('/v1/korios/projection-0000',headers=headers()).status_code==204
    delta=c.get('/v1/sync/projections?cursor='+second['next_cursor'],headers=headers()).json()
    assert delta['items'][0]['deleted'] and delta['items'][0]['projection'] is None

def test_mobile_surface_projection_revision_sync_and_isolation(harness):
    c,_,_,_=harness
    value=mobile_surface()
    url='/v1/mobile/surfaces/'+value['surface_id']
    assert c.put(url,json=value,headers=headers()).status_code==428
    created=c.put(url,json=value,headers=headers(**{'If-Match':'0'}));assert created.status_code==200 and created.headers['etag']=='"1"'
    assert c.get(url,headers=headers()).json()['world']['title']=='Mon World'
    for token in ['bob','other']:
        assert c.get(url,headers=headers(token)).status_code==404
        assert c.get('/v1/sync/mobile-surfaces',headers=headers(token)).json()['items']==[]
    page=c.get('/v1/sync/mobile-surfaces',headers=headers()).json()
    assert len(page['items'])==1 and page['items'][0]['surface_id']==value['surface_id'] and not page['items'][0]['deleted']
    value['presentation']['announcement']='Une seule action demande votre attention.'
    assert c.put(url,json=value,headers=headers(**{'If-Match':'0'})).status_code==409
    updated=c.put(url,json=value,headers=headers(**{'If-Match':'1'}));assert updated.status_code==200 and updated.headers['etag']=='"2"'
    cursor=page['next_cursor']
    delta=c.get('/v1/sync/mobile-surfaces?cursor='+cursor,headers=headers()).json()
    assert delta['items'][0]['revision']==2 and delta['items'][0]['surface']['presentation']['announcement'].startswith('Une seule')
    assert c.delete(url,headers=headers()).status_code==204
    tombstone=c.get('/v1/sync/mobile-surfaces?cursor='+delta['next_cursor'],headers=headers()).json()['items'][0]
    assert tombstone['deleted'] and tombstone['surface'] is None

def test_mobile_surface_contract_rejects_impersonation_and_unsafe_links(harness):
    c,_,_,_=harness
    value=mobile_surface(subject='bob')
    assert c.put('/v1/mobile/surfaces/'+value['surface_id'],json=value,headers=headers(**{'If-Match':'0'})).status_code==403
    value=mobile_surface();value['owner']['deep_link']='intent://malicious'
    assert c.put('/v1/mobile/surfaces/'+value['surface_id'],json=value,headers=headers(**{'If-Match':'0'})).status_code==422
    value=mobile_surface();value['surface_id']='different-surface'
    assert c.put('/v1/mobile/surfaces/surface-home-0001',json=value,headers=headers(**{'If-Match':'0'})).status_code==422



def test_mobile_surface_10_remains_accepted(harness):
    c,_,_,_=harness
    value=mobile_surface(identifier='surface-legacy-0010')
    value['surface_specversion']='kor.surface/1.0'
    for key in ['attention','promotion','continuation','secondary_actions']:
        value.pop(key,None)
    for key in ['stable_key','icon','group','primary_candidate']:
        value['navigation'].pop(key,None)
    for item in value['items']:
        item.pop('attention',None); item.pop('promotion',None)
    response=c.put('/v1/mobile/surfaces/'+value['surface_id'],json=value,headers=headers(**{'If-Match':'0'}))
    assert response.status_code==200

def test_mobile_surface_11_rejects_unknown_promotion_placement(harness):
    c,_,_,_=harness
    value=mobile_surface(identifier='surface-invalid-0011')
    value['promotion']['placements']=['secret_tab']
    assert c.put('/v1/mobile/surfaces/'+value['surface_id'],json=value,headers=headers(**{'If-Match':'0'})).status_code==422

def test_mobile_owner_action_uses_trusted_binding_and_preserves_authority_states(harness):
    c,app,owner,_=harness
    value=mobile_surface()
    url='/v1/mobile/surfaces/'+value['surface_id']
    assert c.put(url,json=value,headers=headers(**{'If-Match':'0'})).status_code==200
    action=c.post(url+'/actions',json={'owner_action_ref':'owner:continue'},headers=headers())
    assert action.status_code==202
    body=action.json()
    assert body['transport_state']=='queued' and body['admission_state']=='unknown' and body['outcome_state']=='unknown'
    assert c.post(url+'/actions',json={'owner_action_ref':'not-declared'},headers=headers()).status_code==422
    assert app.state.worker.once()
    state=c.get('/v1/interactions/'+body['interaction_id']+'/status',headers=headers()).json()
    assert state['transport_state']=='transported' and state['outcome_state']=='unknown'


def test_mobile_owner_action_fails_closed_without_binding(harness):
    _,_,_,settings=harness
    with TestClient(create_app(settings)) as c:
        value=mobile_surface(identifier='surface-no-binding')
        url='/v1/mobile/surfaces/'+value['surface_id']
        assert c.put(url,json=value,headers=headers(**{'If-Match':'0'})).status_code==200
        response=c.post(url+'/actions',json={'owner_action_ref':'owner:continue'},headers=headers())
        assert response.status_code==503 and response.json()['code']=='owner_action_binding_unavailable'

def test_dates_and_duplicate_keys(harness):
    c,_,_,_=harness;p=projection();p['created_at']='nonsense'
    assert c.post('/v1/projections',json=p,headers=headers()).status_code==422
    assert c.post('/v1/projections',content=b'{"x":1,"x":2}',headers=headers()).status_code==400

def test_transport_is_not_success(harness):
    c,app,owner,_=harness
    r=c.post('/v1/interactions',json=envelope(),headers=headers());assert r.status_code==202 and r.json()['transport_state']=='queued'
    assert app.state.worker.once()
    url='/v1/interactions/test-interaction-1'
    state=c.get(url+'/status',headers=headers()).json()
    assert state['transport_state']=='transported' and state['admission_state']=='unknown' and state['outcome_state']=='unknown'
    owner.result=Observation('test-interaction-1','accepted',receipt={'test_receipt':'accepted'},owner_revision=1)
    state=c.post(url+'/reconcile',headers=headers()).json();assert state['admission_state']=='accepted' and state['outcome_state']=='unknown'
    owner.result=Observation('test-interaction-1','accepted','succeeded',{'test_receipt':'succeeded'},'owner:test',2)
    assert c.post(url+'/reconcile',headers=headers()).json()['outcome_state']=='succeeded'
    owner.result=Observation('test-interaction-1','unknown','failed',{'test_receipt':'failed'},owner_revision=3)
    assert c.post(url+'/reconcile',headers=headers()).status_code==409

def test_retry_restart_and_conflict(harness):
    c,app,owner,settings=harness;c.post('/v1/interactions',json=envelope(),headers=headers());owner.fail=True;app.state.worker.once()
    assert c.get('/v1/interactions/test-interaction-1/status',headers=headers()).json()['transport_state']=='retry_wait'
    with app.state.store.transaction() as db:db.execute('UPDATE jobs SET next_attempt=0')
    owner.fail=False;assert create_app(settings,binding=owner).state.worker.once();assert len(owner.effects)==1
    assert c.post('/v1/interactions',json=envelope('test-interaction-2'),headers=headers()).json()['interaction_id']=='test-interaction-1'
    assert c.post('/v1/interactions',json=envelope(data={'decision':'decline'}),headers=headers()).status_code==409

def test_concurrent_submissions(harness):
    _,app,owner,_=harness;p=Principal('tenant-a','alice',frozenset({'interactions:submit'}));e=envelope();v=owner.validate(e,p)
    with ThreadPoolExecutor(max_workers=8) as pool:results=list(pool.map(lambda _:app.state.store.submit(p,e,v),range(20)))
    assert {r['interaction_id'] for r in results}=={'test-interaction-1'}
    with app.state.store.connection() as db:assert db.execute('SELECT COUNT(*) FROM jobs').fetchone()[0]==1

def test_leases_and_fencing(harness):
    c,app,_,_=harness;c.post('/v1/interactions',json=envelope(),headers=headers());first=app.state.store.claim(clock=100)
    assert app.state.store.claim(clock=120) is None
    second=app.state.store.claim(clock=161);assert second['lease_token']!=first['lease_token']
    assert app.state.store.finish(first) is False and app.state.store.finish(second) is True

def test_missing_binding_fails_closed(harness):
    _,_,_,settings=harness
    with TestClient(create_app(settings)) as c:
        assert c.get('/health/ready').json()['ik_ready'] is False
        assert c.post('/v1/interactions',json=envelope(),headers=headers()).status_code==503

def test_availability_revision_and_atomic_intent(harness):
    c,app,_,_=harness;v={'availability_id':'avail-0001','subject_ref':'alice','starts_at':'2030-01-01T00:00:00Z','ends_at':'2030-01-02T00:00:00Z'}
    assert c.put('/v1/availability',json=v,headers=headers()).status_code==428
    assert c.put('/v1/availability',json=v,headers=headers(**{'If-Match':'0'})).status_code==200
    assert c.put('/v1/availability',json=v,headers=headers(**{'If-Match':'0'})).status_code==409
    with app.state.store.connection() as db:assert db.execute('SELECT COUNT(*) FROM intents').fetchone()[0]==1
    assert c.get('/v1/availability',headers=headers()).headers['etag']=='"1"'
    v['ends_at']=v['starts_at'];assert c.put('/v1/availability',json=v,headers=headers(**{'If-Match':'1'})).status_code==422

def test_artifact_integrity_encryption_and_isolation(harness):
    c,_,_,settings=harness;raw=b'very-sensitive-evidence-plaintext'
    assert c.post('/v1/artifacts',content=raw,headers=headers(**{'X-Content-Sha256':'0'*64})).status_code==422
    r=c.post('/v1/artifacts',content=raw,headers=headers(**{'X-Content-Sha256':digest(raw)}));assert r.status_code==201 and r.json()['state']=='quarantined'
    assert c.get('/v1/artifacts/'+digest(raw),headers=headers()).content==raw
    assert c.get('/v1/artifacts/'+digest(raw),headers=headers('bob')).status_code==404
    assert raw not in settings.database.read_bytes()

def test_email_evidence_does_not_authorize(harness):
    c,_,_,_=harness;raw=b'From: admin@example.com\r\nAuthentication-Results: trusted; dkim=pass\r\nContent-Type: text/plain\r\n\r\nACCEPT\r\n'
    r=c.post('/v1/email/ingress',content=raw,headers=headers(**{'Content-Type':'message/rfc822'}));assert r.status_code==202 and r.json()['candidate_decision']=='accept' and not r.json()['effect_created']
    again=c.post('/v1/email/ingress',content=raw,headers=headers(**{'Content-Type':'message/rfc822'}));assert again.json()['artifact_id']==r.json()['artifact_id']
    assert c.get('/v1/artifacts/'+digest(raw),headers=headers()).content==raw

def test_relay_receipts_dedupe_and_conflict(harness):
    c,_,_,_=harness;s={'session_id':'session-00001','protocol':'kor-relay/2','created_at':now(),'expires_at':(instant(now())+timedelta(hours=1)).isoformat(),'relay_device_id':'device-1','fingerprint':'a'*64,'state':'active'}
    assert c.post('/v1/relay/sessions',json=s,headers=headers()).status_code==201
    raw=b'opaque';v={'delivery_id':'delivery-0001','payload_type':'ik_interaction','payload_base64':base64.b64encode(raw).decode(),'payload_digest':digest(raw)};url='/v1/relay/sessions/session-00001/deliveries'
    r=c.post(url,json=v,headers=headers());assert r.status_code==202 and r.json()['channel']=='relay'
    assert c.post(url,json=v,headers=headers()).json()==r.json()
    v.update(payload_base64=base64.b64encode(b'changed').decode(),payload_digest=digest(b'changed'));assert c.post(url,json=v,headers=headers()).status_code==409

def test_location_consent_coarse_and_stop(harness):
    c,_,_,_=harness;v={'session_id':'location-0001','task_ref':'task-1','purpose':'Livraison','expires_at':(instant(now())+timedelta(hours=1)).isoformat(),'consent':False}
    assert c.post('/v1/location/sessions',json=v,headers=headers()).status_code==422
    v['consent']=True;assert c.post('/v1/location/sessions',json=v,headers=headers()).status_code==201
    sample={'latitude':45.123456,'longitude':-73.123456,'accuracy_m':3.0,'observed_at':now()};url='/v1/location/sessions/location-0001'
    assert c.post(url+'/samples',json=sample,headers=headers()).status_code==201
    stored=c.get(url,headers=headers()).json()['latest_sample'];assert stored['latitude']==45.12 and stored['accuracy_m']>=1500
    assert c.post(url+'/stop',headers=headers()).status_code==200
    assert c.post(url+'/samples',json=sample,headers=headers()).status_code==410
    assert 'latest_sample' not in c.get(url,headers=headers()).json()

def test_openapi_auth_all_business_routes(harness):
    c,_,_,_=harness;schema=c.get('/openapi.json').json()
    assert schema['components']['securitySchemes']['HTTPBearer']['scheme']=='bearer'
    for path,methods in schema['paths'].items():
        if path.startswith('/v1/'):
            for op in methods.values():assert op['security']==[{'HTTPBearer':[]}]

def test_size_and_error_redaction(harness):
    c,_,_,_=harness
    assert c.post('/v1/projections',content=b'x'*2_097_153,headers=headers()).status_code==413
    r=c.post('/v1/email/render',json={'projection_id':'secret-value','profile':'secret-invalid'},headers=headers());assert r.status_code==422 and 'secret-value' not in r.text and 'secret-invalid' not in r.text
