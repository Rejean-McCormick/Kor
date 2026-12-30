import base64,json,time
import jwt,pytest
from fastapi.testclient import TestClient
from cryptography.hazmat.primitives import hashes,serialization
from cryptography.hazmat.primitives.asymmetric import ec,rsa
from kor_service.app import create_app
from kor_service.ik import Observation,load_binding
from kor_service.common import now
from conftest import headers,envelope

def test_jwt_issuer_audience_algorithm_expiry_and_revocation(harness):
    _,_,_,settings=harness;key=rsa.generate_private_key(public_exponent=65537,key_size=2048)
    config={'mode':'jwt','issuer':'https://issuer.example','audience':'kor','keys':[{'kid':'key-1','alg':'RS256','pem':key.public_key().public_bytes(serialization.Encoding.PEM,serialization.PublicFormat.SubjectPublicKeyInfo).decode()}],'revoked_jti':[]};settings.auth_file.write_text(json.dumps(config))
    claims={'sub':'alice','tenant_id':'tenant-a','iss':config['issuer'],'aud':'kor','jti':'jti-1','iat':int(time.time()),'exp':int(time.time())+60,'scope':'projections:read'}
    def token(v):return jwt.encode(v,key,algorithm='RS256',headers={'kid':'key-1'})
    with TestClient(create_app(settings)) as c:
        assert c.get('/v1/me',headers=headers(token(claims))).status_code==200
        for field,value in [('aud','wrong'),('iss','https://evil.example'),('exp',int(time.time())-60)]:assert c.get('/v1/me',headers=headers(token({**claims,field:value}))).status_code==401
        config['revoked_jti']=['jti-1'];settings.auth_file.write_text(json.dumps(config));assert c.get('/v1/me',headers=headers(token(claims))).status_code==401
        forged=jwt.encode(claims,'attacker-secret-for-test-only-000000000000',algorithm='HS256',headers={'kid':'key-1'});assert c.get('/v1/me',headers=headers(forged)).status_code==401

def test_device_key_proof_is_bound_and_one_time(harness):
    c,_,_,_=harness;challenge=c.post('/v1/devices/challenge',headers=headers()).json();key=ec.generate_private_key(ec.SECP256R1())
    content=('kor-device/1\ntenant-a\nalice\ndevice-0001\n'+challenge['nonce']).encode()
    request={'device_id':'device-0001','subject_ref':'alice','challenge_id':challenge['challenge_id'],'public_key_pem':key.public_key().public_bytes(serialization.Encoding.PEM,serialization.PublicFormat.SubjectPublicKeyInfo).decode(),'proof_base64':base64.b64encode(key.sign(content,ec.ECDSA(hashes.SHA256()))).decode()}
    assert c.post('/v1/devices/register',json={**request,'device_id':'different-device'},headers=headers()).status_code==422
    assert c.post('/v1/devices/register',json=request,headers=headers()).status_code==201
    assert c.post('/v1/devices/register',json=request,headers=headers()).status_code==409
    assert c.delete('/v1/devices/device-0001',headers=headers()).status_code==204

def test_missing_and_stale_evidence(harness):
    c,_,owner,_=harness;c.post('/v1/interactions',json=envelope(),headers=headers());url='/v1/interactions/test-interaction-1'
    owner.result=Observation('test-interaction-1','accepted');assert c.post(url+'/reconcile',headers=headers()).status_code==502
    assert c.get(url+'/status',headers=headers()).json()['admission_state']=='unknown'
    owner.result=Observation('test-interaction-1','accepted',receipt={'test':'accepted'},owner_revision=5);assert c.post(url+'/reconcile',headers=headers()).status_code==200
    owner.result=Observation('test-interaction-1','blocked',receipt={'test':'old'},owner_revision=2);assert c.post(url+'/reconcile',headers=headers()).json()['admission_state']=='accepted'

def test_forged_client_status_and_batch(harness):
    c,_,_,_=harness;forged={**envelope(),'outcome_state':'succeeded'}
    assert c.post('/v1/interactions',json=forged,headers=headers()).status_code==422
    r=c.post('/v1/sync/pending',json={'envelopes':[envelope(),forged]},headers=headers());assert [x['status'] for x in r.json()['results']]==[202,422]

def test_pinned_dependency_tampering(tmp_path):
    source=tmp_path/'binding.py';source.write_text('raise RuntimeError("must not execute")');lock=tmp_path/'ik.lock.json'
    lock.write_text(json.dumps({'specversion':'ik/1.1','files':{'binding.py':'0'*64},'adapter':'binding.py','owner_profiles':['orgo.test']}))
    with pytest.raises(ValueError,match='integrity mismatch'):load_binding(lock)

def test_no_fake_mandate_validity(harness):
    c,_,_,_=harness;value={'presentation_id':'mandate-0001','authority_context':{'claim':'admin'},'proof_material':{'signed':True},'human_display':{'title':'Admin'},'created_at':now()}
    assert c.post('/v1/mandate/presentations',json=value,headers=headers()).json()['verification']=='unverified'
    assert c.post('/v1/mandate/verify',json={'presentation_id':'mandate-0001'},headers=headers()).status_code==503
