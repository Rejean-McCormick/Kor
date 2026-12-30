import base64
import secrets
import time
from datetime import timedelta
from typing import Annotated
from cryptography.exceptions import InvalidSignature
from cryptography.hazmat.primitives import hashes,serialization
from cryptography.hazmat.primitives.asymmetric import ec
from fastapi import FastAPI,Depends,Request,Response,Header,Query,BackgroundTasks
from fastapi.exceptions import RequestValidationError
from fastapi.responses import JSONResponse
from .auth import Authenticator,Principal
from .common import Problem,now,instant,digest,strict_json,json_bytes
from .config import Settings
from .contracts import Contracts
from .email_transport import inspect_email,render_email,markdown
from .ik import load_binding
from .models import Availability,EmailRender,RelayDelivery,LocationSession,LocationSample,Device,PendingBatch,MandateCheck,MobileOwnerAction,PushToken
from .store import Store,Worker
from .push import PushDispatcher

class BodyLimit:
    def __init__(self,app,maximum,artifact_maximum): self.app,self.maximum,self.artifact_maximum=app,maximum,artifact_maximum
    async def __call__(self,scope,receive,send):
        if scope['type']!='http': return await self.app(scope,receive,send)
        path=(scope.get('path') or '')
        maximum=self.artifact_maximum if path=='/v1/artifacts' else self.maximum
        body=bytearray()
        while True:
            message=await receive()
            if message['type']=='http.disconnect': return
            body.extend(message.get('body',b''))
            if len(body)>maximum:
                response=JSONResponse({'type':'urn:kor:body_limit','title':'body_limit','status':413,'detail':'Request body exceeds configured limit'},status_code=413,media_type='application/problem+json')
                return await response(scope,receive,send)
            if not message.get('more_body',False): break
        delivered=False
        async def bounded():
            nonlocal delivered
            if not delivered:
                delivered=True;return {'type':'http.request','body':bytes(body),'more_body':False}
            return await receive()
        await self.app(scope,bounded,send)

def create_app(settings=None,*,binding=None):
    settings=settings or Settings.from_env()
    if settings.auth_file is None or settings.encryption_key_file is None: raise RuntimeError('Set KOR_AUTH_FILE and KOR_ENCRYPTION_KEY_FILE; use kor init-local for development')
    auth=Authenticator(settings.auth_file);store=Store(settings.database,settings.encryption_key_file.read_bytes().strip());contracts=Contracts(settings.contracts)
    binding=binding if binding is not None else load_binding(settings.ik_lock)
    app=FastAPI(title='Kor Service',version='0.7.0',description='Human boundary. Transport does not imply admission or business success.')
    app.add_middleware(BodyLimit,maximum=settings.max_body_bytes,artifact_maximum=settings.max_artifact_body_bytes)
    app.state.store,app.state.binding,app.state.worker=store,binding,Worker(store,binding)
    app.state.push=PushDispatcher(store,settings.fcm_service_account_file)
    P=Annotated[Principal,Depends(auth)]
    @app.exception_handler(Problem)
    async def problem(request,exc):
        return JSONResponse({'type':'urn:kor:'+exc.code,'title':exc.code,'status':exc.status,'detail':exc.detail,'code':exc.code},status_code=exc.status,headers={'WWW-Authenticate':'Bearer'} if exc.status==401 else {},media_type='application/problem+json')
    @app.exception_handler(RequestValidationError)
    async def invalid(request,exc):
        return JSONResponse({'type':'urn:kor:invalid_request','title':'invalid_request','status':422,'detail':'Request does not conform to contract','errors':[{'loc':list(e['loc']),'type':e['type']} for e in exc.errors()]},status_code=422,media_type='application/problem+json')
    @app.middleware('http')
    async def headers(request,call_next):
        response=await call_next(request);response.headers['Cache-Control']='no-store';response.headers['X-Content-Type-Options']='nosniff'
        if not request.url.path.startswith(('/docs','/redoc')): response.headers['Content-Security-Policy']="default-src 'none'; frame-ancestors 'none'"
        return response
    def own(p,subject):
        if p.subject!=subject: raise Problem(403,'subject_mismatch','Subject does not match authenticated identity')
    def expected(header):
        if header is None: raise Problem(428,'precondition_required','If-Match revision required; use 0 for creation')
        try:
            v=int(header.strip('"'))
            if v<0: raise ValueError()
            return v
        except ValueError: raise Problem(400,'invalid_revision','Invalid If-Match revision')
    async def body_json(request):
        value=strict_json(await request.body())
        if not isinstance(value,dict): raise Problem(422,'object_required','JSON object required')
        return value
    def live_projection(p,identifier):
        value,rev=store.get(p,'projection',identifier)
        if value.get('expires_at') and instant(value['expires_at'])<=instant(now()): raise Problem(410,'projection_expired','Synchronize current context')
        return value,rev

    @app.get('/health/live',tags=['Operations'])
    def live(): return {'status':'ok'}
    @app.get('/health/ready',tags=['Operations'])
    def ready():
        with store.connection() as db: db.execute('SELECT 1')
        return {'status':'ready','ik_ready':getattr(binding,'ready',True),'push_ready':app.state.push.ready}
    @app.get('/v1/me',tags=['Identity'])
    def me(p:P): return {'tenant':p.tenant,'subject':p.subject,'scopes':sorted(p.scopes)}
    @app.post('/v1/projections',status_code=201,tags=['Projections'])
    async def publish(request:Request,p:P):
        p.require('projections:write');data=await body_json(request)
        if len(json_bytes(data))>262144: raise Problem(413,'projection_size','Projection exceeds 256 KiB')
        contracts.validate('korio.schema.json',data);own(p,data['audience']['subject_ref'])
        rev=store.put(p,'projection',data['projection_id'],data,immutable=True)
        return {'projection_id':data['projection_id'],'revision':rev}
    @app.get('/v1/korios/{projection_id}',tags=['Projections'])
    def projection(projection_id:str,p:P,response:Response):
        p.require('projections:read');data,rev=live_projection(p,projection_id);response.headers['ETag']=f'"{rev}"';return data
    @app.delete('/v1/korios/{projection_id}',status_code=204,tags=['Projections'])
    def remove(projection_id:str,p:P):
        p.require('projections:write');store.delete(p,'projection',projection_id)
    @app.get('/v1/interactions/{interaction_id}/projections',tags=['Projections'])
    def projections(interaction_id:str,p:P):
        p.require('projections:read')
        return [v for v,_ in store.list(p,'projection') if v['interaction_ref']['id']==interaction_id and (not v.get('expires_at') or instant(v['expires_at'])>instant(now()))]
    @app.get('/v1/sync/projections',tags=['Synchronization'])
    def sync(p:P,cursor:Annotated[int,Query(ge=0)]=0,limit:Annotated[int,Query(ge=1,le=200)]=100):
        p.require('projections:read');return store.sync(p,cursor,limit)

    @app.put('/v1/mobile/surfaces/{surface_id}',tags=['Mobile projection'])
    async def put_mobile_surface(surface_id:str,request:Request,p:P,response:Response,background_tasks:BackgroundTasks,if_match:Annotated[str|None,Header()]=None):
        p.require('projections:write');data=await body_json(request)
        if len(json_bytes(data))>262144: raise Problem(413,'surface_size','Mobile surface exceeds 256 KiB')
        contracts.validate('owner-surface.schema.json',data)
        if data['surface_id']!=surface_id: raise Problem(422,'surface_id_mismatch','Path and payload surface identifiers differ')
        own(p,data['audience']['subject_ref'])
        rev=store.put(p,'mobile_surface',surface_id,data,expected=expected(if_match))
        response.headers['ETag']=f'"{rev}"'
        background_tasks.add_task(app.state.push.notify_surface,p,data)
        return {'surface_id':surface_id,'revision':rev}

    @app.get('/v1/mobile/surfaces/{surface_id}',tags=['Mobile projection'])
    def mobile_surface(surface_id:str,p:P,response:Response):
        p.require('projections:read');data,rev=store.get(p,'mobile_surface',surface_id)
        if data.get('expires_at') and instant(data['expires_at'])<=instant(now()): raise Problem(410,'surface_expired','Synchronize current mobile context')
        response.headers['ETag']=f'"{rev}"'
        return data

    @app.delete('/v1/mobile/surfaces/{surface_id}',status_code=204,tags=['Mobile projection'])
    def remove_mobile_surface(surface_id:str,p:P):
        p.require('projections:write');store.delete(p,'mobile_surface',surface_id)

    @app.get('/v1/sync/mobile-surfaces',tags=['Synchronization'])
    def sync_mobile_surfaces(p:P,cursor:Annotated[int,Query(ge=0)]=0,limit:Annotated[int,Query(ge=1,le=200)]=100):
        p.require('projections:read');return store.sync_mobile_surfaces(p,cursor,limit)

    @app.post('/v1/mobile/surfaces/{surface_id}/actions',status_code=202,tags=['Mobile projection'])
    def mobile_owner_action(surface_id:str,value:MobileOwnerAction,p:P):
        p.require('interactions:submit')
        surface,_=store.get(p,'mobile_surface',surface_id)
        if surface.get('expires_at') and instant(surface['expires_at'])<=instant(now()):
            raise Problem(410,'surface_expired','Synchronize current mobile context')
        freshness=surface.get('freshness') or {}
        if freshness.get('expires_at') and instant(freshness['expires_at'])<=instant(now()):
            raise Problem(410,'surface_expired','Owner freshness policy requires a newer projection')
        if freshness.get('policy')=='safety_sensitive' and freshness.get('stale_after') and instant(freshness['stale_after'])<=instant(now()):
            raise Problem(409,'surface_stale','Safety-sensitive owner data is stale; synchronize before acting')
        owner_revision=surface.get('revision',0)
        if surface.get('surface_specversion')=='kor.surface/1.2' and value.surface_revision!=owner_revision:
            raise Problem(409,'surface_revision_changed','Synchronize current surface revision before acting')
        if value.input is not None and len(json_bytes(value.input))>131072:
            raise Problem(413,'owner_action_input_size','Owner action input exceeds 128 KiB')
        if value.input is not None:
            # Adaptive captures may reference only blobs already owned by this authenticated subject.
            # Local artifact identifiers are never meaningful to the owner binding.
            if 'artifact_ids' in value.input:
                raise Problem(422,'unresolved_artifact','Upload local captures before submitting the owner action')
            artifacts=value.input.get('artifacts',[])
            if artifacts is not None:
                if not isinstance(artifacts,list) or len(artifacts)>20:
                    raise Problem(422,'invalid_artifacts','Adaptive action artifacts must be a bounded list')
                for artifact in artifacts:
                    if not isinstance(artifact,dict): raise Problem(422,'invalid_artifact','Artifact reference must be an object')
                    ref=artifact.get('source_ref'); sha=artifact.get('digest_sha256')
                    if not isinstance(ref,str) or not ref.startswith('kor-source:sha256:') or not isinstance(sha,str) or ref!='kor-source:sha256:'+sha:
                        raise Problem(422,'invalid_artifact','Artifact reference and digest do not match')
                    raw,media=store.get_blob(p,sha)
                    if digest(raw)!=sha: raise Problem(500,'integrity_failure','Stored adaptive source failed integrity verification')
                    declared_media=artifact.get('media_type')
                    if declared_media is not None and declared_media!=media:
                        raise Problem(422,'artifact_media_mismatch','Artifact media type does not match uploaded source')
        declared=[]
        def collect(node):
            if isinstance(node,dict):
                if node.get('kind')=='owner_action' and isinstance(node.get('owner_action_ref'),str): declared.append(node)
                for child in node.values(): collect(child)
            elif isinstance(node,list):
                for child in node: collect(child)
        collect(surface.get('primary_action')); collect(surface.get('secondary_actions',[])); collect(surface.get('blocks',[]))
        interruption=surface.get('interruption') or {}
        ack_ref=interruption.get('acknowledgement_action_ref')
        if interruption.get('requires_acknowledgement') and isinstance(ack_ref,str) and ack_ref:
            declared.append({'kind':'owner_action','owner_action_ref':ack_ref})
        action=next((a for a in declared if a.get('owner_action_ref')==value.owner_action_ref),None)
        if action is None:
            raise Problem(422,'owner_action_not_declared','Action is not declared by the current owner surface')
        builder=getattr(binding,'build_owner_action',None)
        if not callable(builder):
            raise Problem(503,'owner_action_binding_unavailable','Deployment owner binding cannot build this canonical action')
        import inspect
        parameters=inspect.signature(builder).parameters
        if len(parameters)>=4:
            envelope=builder(surface,value.owner_action_ref,value.input,p)
        else:
            if value.input:
                raise Problem(503,'owner_action_binding_input_unavailable','Deployment owner binding cannot consume adaptive action input')
            envelope=builder(surface,value.owner_action_ref,p)
        if not isinstance(envelope,dict):
            raise Problem(502,'invalid_owner_action','Owner binding returned an invalid canonical interaction')
        return store.submit(p,envelope,binding.validate(envelope,p))
    @app.get('/v1/korios/{projection_id}/markdown',tags=['Projections'])
    def render_markdown(projection_id:str,p:P):
        p.require('projections:read');data,_=live_projection(p,projection_id);return Response(markdown(data),media_type='text/markdown; charset=utf-8')
    def submit(p,envelope):
        p.require('interactions:submit');return store.submit(p,envelope,binding.validate(envelope,p))
    @app.post('/v1/interactions',status_code=202,tags=['IK boundary'])
    async def interaction(request:Request,p:P): return submit(p,await body_json(request))
    @app.post('/v1/sync/pending',tags=['IK boundary'])
    def pending(batch:PendingBatch,p:P):
        p.require('interactions:submit');results=[]
        for envelope in batch.envelopes:
            try: results.append({'status':202,'result':submit(p,envelope)})
            except Problem as exc: results.append({'status':exc.status,'error':exc.code})
        return {'results':results}
    @app.get('/v1/interactions/{interaction_id}/status',tags=['IK boundary'])
    def status(interaction_id:str,p:P):
        p.require('interactions:read');return store.status(p,interaction_id)
    @app.post('/v1/interactions/{interaction_id}/reconcile',tags=['IK boundary'])
    def reconcile(interaction_id:str,p:P):
        p.require('interactions:read');return store.reconcile(p,interaction_id,binding)
    @app.put('/v1/availability',tags=['Availability'])
    def put_availability(value:Availability,p:P,response:Response,if_match:Annotated[str|None,Header()]=None):
        p.require('availability:write');own(p,value.subject_ref)
        rev=store.put(p,'availability','current',value.model_dump(),expected=expected(if_match),emit=True);response.headers['ETag']=f'"{rev}"'
        return {**value.model_dump(),'version':rev,'publication_state':'awaiting_binding'}
    @app.get('/v1/availability',tags=['Availability'])
    def availability(p:P,response:Response):
        p.require('availability:read');data,rev=store.get(p,'availability','current');response.headers['ETag']=f'"{rev}"';return {**data,'version':rev}
    @app.post('/v1/artifacts',status_code=201,tags=['Sources'])
    async def upload(request:Request,p:P,x_content_sha256:Annotated[str,Header()]):
        p.require('artifacts:write');raw=await request.body()
        if not raw or digest(raw)!=x_content_sha256: raise Problem(422,'artifact_digest','Digest does not match source bytes')
        return {**store.put_blob(p,raw,request.headers.get('content-type','application/octet-stream'),settings.storage_quota),'state':'quarantined'}
    @app.get('/v1/artifacts/{sha}',tags=['Sources'])
    def artifact(sha:str,p:P):
        p.require('artifacts:read');raw,media=store.get_blob(p,sha)
        return Response(raw,media_type=media,headers={'Content-Disposition':'attachment; filename="source.bin"','Digest':'sha-256='+base64.b64encode(bytes.fromhex(sha)).decode()})
    @app.delete('/v1/artifacts/{sha}',status_code=204,tags=['Sources'])
    def delete_artifact(sha:str,p:P):
        p.require('artifacts:write')
        if len(sha)!=64 or any(c not in '0123456789abcdef' for c in sha): raise Problem(422,'artifact_digest','Invalid artifact digest')
        store.delete_blob(p,sha)
    @app.post('/v1/email/ingress',status_code=202,tags=['Email'])
    async def ingress(request:Request,p:P):
        p.require('email:ingress')
        if request.headers.get('content-type','').split(';')[0]!='message/rfc822': raise Problem(415,'email_content_type','Send raw RFC 822 bytes as message/rfc822')
        raw=await request.body();data,candidate=inspect_email(raw);meta=store.put_blob(p,raw,'message/rfc822',settings.storage_quota);data['raw_source_ref']=meta['source_ref']
        contracts.validate('korio-email-artifact.schema.json',data)
        try: data,_=store.get(p,'email',data['artifact_id'])
        except Problem as exc:
            if exc.status!=404: raise
            store.put(p,'email',data['artifact_id'],data,immutable=True)
        return {'artifact_id':data['artifact_id'],'state':'needs_review','candidate_decision':candidate,'effect_created':False}
    @app.post('/v1/email/render',tags=['Email'])
    def render(value:EmailRender,p:P):
        p.require('projections:read');data,_=live_projection(p,value.projection_id);return Response(render_email(data,value.profile),media_type='message/rfc822')
    @app.post('/v1/relay/sessions',status_code=201,tags=['Relay'])
    async def relay_session(request:Request,p:P):
        p.require('relay:write');data=await body_json(request);contracts.validate('relay-session.schema.json',data)
        if not data.get('expires_at') or not instant(now())<instant(data['expires_at'])<=instant(now())+timedelta(hours=4): raise Problem(422,'relay_expiry','Expiry must be within four hours')
        if data['state']!='active': raise Problem(422,'relay_state','New session must be active')
        store.put(p,'relay',data['session_id'],data,immutable=True);return data
    @app.post('/v1/relay/sessions/{session_id}/deliveries',status_code=202,tags=['Relay'])
    def relay_delivery(session_id:str,value:RelayDelivery,p:P):
        p.require('relay:write');session,_=store.get(p,'relay',session_id)
        if session['state']!='active' or instant(session['expires_at'])<=instant(now()): raise Problem(410,'relay_expired','Session is not active')
        try: raw=base64.b64decode(value.payload_base64,validate=True)
        except ValueError: raise Problem(422,'invalid_base64','Invalid relay bytes')
        if digest(raw)!=value.payload_digest: raise Problem(422,'relay_digest','Digest mismatch')
        key=session_id+':'+value.delivery_id;record={'digest':value.payload_digest,'type':value.payload_type}
        try:
            previous,_=store.get(p,'relay_delivery',key)
            if previous['payload']!=record: raise Problem(409,'delivery_conflict','Identifier reused with different bytes')
            return previous['receipt']
        except Problem as exc:
            if exc.status!=404: raise
        store.put_blob(p,raw,'application/octet-stream',settings.storage_quota)
        receipt={'delivery_id':value.delivery_id,'channel':'relay','status':'accepted','at':now(),'payload_digest':value.payload_digest}
        store.put(p,'relay_delivery',key,{'payload':record,'receipt':receipt},immutable=True);return receipt
    @app.post('/v1/location/sessions',status_code=201,tags=['Location'])
    def start_location(value:LocationSession,p:P):
        p.require('location:write')
        if not instant(now())<instant(value.expires_at)<=instant(now())+timedelta(hours=4): raise Problem(422,'location_expiry','Expiry must be within four hours')
        data={**value.model_dump(),'subject_ref':p.subject,'started_at':now(),'state':'active'};store.put(p,'location',value.session_id,data,immutable=True,emit=True);return data
    @app.post('/v1/location/sessions/{session_id}/samples',status_code=201,tags=['Location'])
    def sample(session_id:str,value:LocationSample,p:P):
        p.require('location:write');session,rev=store.get(p,'location',session_id)
        if session['state']!='active' or instant(session['expires_at'])<=instant(now()): raise Problem(410,'location_stopped','Session is not active')
        observed=instant(value.observed_at)
        if not instant(session['started_at'])<=observed<=instant(now())+timedelta(seconds=30): raise Problem(422,'sample_time','Timestamp outside session bounds')
        if session['offline_upload']=='none' and observed<instant(now())-timedelta(seconds=60): raise Problem(422,'offline_upload_disabled','Only live samples permitted')
        data=value.model_dump()
        if session['precision']=='coarse': data.update(latitude=round(value.latitude,2),longitude=round(value.longitude,2),accuracy_m=max(value.accuracy_m,1500.0))
        session['latest_sample']=data;store.put(p,'location',session_id,session,expected=rev)
        return {'stored':True,'precision':session['precision']}
    @app.post('/v1/location/sessions/{session_id}/stop',tags=['Location'])
    def stop_location(session_id:str,p:P):
        p.require('location:write');data,rev=store.get(p,'location',session_id);data.update(state='stopped',stopped_at=now());data.pop('latest_sample',None)
        store.put(p,'location',session_id,data,expected=rev,emit=True);return data
    @app.get('/v1/location/sessions/{session_id}',tags=['Location'])
    def get_location(session_id:str,p:P):
        p.require('location:read');data,_=store.get(p,'location',session_id)
        if instant(data['expires_at'])<=instant(now()): data.pop('latest_sample',None);data['state']='expired'
        return data
    @app.post('/v1/devices/challenge',status_code=201,tags=['Devices'])
    def challenge(p:P):
        p.require('devices:write');identifier=secrets.token_urlsafe(24)
        data={'challenge_id':identifier,'nonce':secrets.token_urlsafe(32),'expires_at':time.time()+120,'tenant':p.tenant,'subject':p.subject};store.put(p,'device_challenge',identifier,data,immutable=True);return data
    @app.post('/v1/devices/register',status_code=201,tags=['Devices'])
    def register(value:Device,p:P):
        p.require('devices:write');own(p,value.subject_ref);c,rev=store.get(p,'device_challenge',value.challenge_id)
        if c['expires_at']<=time.time() or c.get('used'): raise Problem(409,'challenge_expired','Challenge expired or already used')
        try:
            key=serialization.load_pem_public_key(value.public_key_pem.encode())
            if not isinstance(key,ec.EllipticCurvePublicKey) or not isinstance(key.curve,ec.SECP256R1): raise ValueError()
            message=('kor-device/1\n'+p.tenant+'\n'+p.subject+'\n'+value.device_id+'\n'+c['nonce']).encode()
            key.verify(base64.b64decode(value.proof_base64,validate=True),message,ec.ECDSA(hashes.SHA256()))
        except (ValueError,TypeError,InvalidSignature): raise Problem(422,'device_proof','Device proof failed')
        c['used']=True;store.put(p,'device_challenge',value.challenge_id,c,expected=rev)
        device_data={'device_id':value.device_id,'public_key_pem':value.public_key_pem,'state':'registered'}
        try:
            existing,existing_rev=store.get(p,'device',value.device_id)
            if existing.get('public_key_pem')!=value.public_key_pem: raise Problem(409,'device_identity_conflict','Device identifier already belongs to a different key')
            if existing.get('state')!='registered': store.put(p,'device',value.device_id,device_data,expected=existing_rev)
        except Problem as exc:
            if exc.status!=404: raise
            store.put(p,'device',value.device_id,device_data,immutable=True)
        return {'device_id':value.device_id,'state':'registered'}
    @app.delete('/v1/devices/{device_id}',status_code=204,tags=['Devices'])
    def revoke(device_id:str,p:P):
        p.require('devices:write');data,rev=store.get(p,'device',device_id);data['state']='revoked';store.put(p,'device',device_id,data,expected=rev)
        try: store.delete(p,'push_token',device_id)
        except Problem as exc:
            if exc.status!=404: raise
    @app.post('/v1/devices/{device_id}/push-token',tags=['Devices'])
    def push_token(device_id:str,value:PushToken,p:P):
        p.require('devices:write');device,_=store.get(p,'device',device_id)
        if device.get('state')!='registered': raise Problem(409,'device_revoked','Device is not registered')
        store.put(p,'push_token',device_id,{'device_id':device_id,'provider':value.provider,'token':value.token,'updated_at':now()})
        return {'device_id':device_id,'provider':value.provider,'state':'registered'}
    @app.post('/v1/mandate/presentations',status_code=201,tags=['Mandates'])
    async def presentation(request:Request,p:P):
        p.require('mandates:write');data=await body_json(request);contracts.validate('mandate-presentation.schema.json',data)
        if data.get('subject_ref'): own(p,data['subject_ref'])
        store.put(p,'mandate',data['presentation_id'],data,immutable=True);return {'presentation_id':data['presentation_id'],'verification':'unverified'}
    @app.post('/v1/mandate/verify',tags=['Mandates'])
    def verify(value:MandateCheck,p:P):
        p.require('mandates:read');presentation,_=store.get(p,'mandate',value.presentation_id)
        verifier=getattr(binding,'verify_mandate',None)
        if not callable(verifier): raise Problem(503,'owner_verifier_unavailable','Pinned deployment binding does not provide mandate verification')
        result=verifier(presentation,value.model_dump(),p)
        if not isinstance(result,dict) or result.get('verification') not in {'verified','rejected','expired','revoked','unknown'}:
            raise Problem(502,'invalid_owner_verification','Owner verifier returned an invalid mandate result')
        return result
    @app.post('/v1/semantic/packages',status_code=201,tags=['Semantic context'])
    async def semantic_package(request:Request,p:P):
        from .semantic import neighborhood
        p.require('projections:write');data=await body_json(request);contracts.validate('semantic-package.schema.json',data);neighborhood(data,data['nodes'][0]['id'])
        store.put(p,'semantic',data['package_id'],data,immutable=True);return {'package_id':data['package_id'],'state':'context_projection_only'}
    @app.get('/v1/semantic/packages/{package_id}',tags=['Semantic context'])
    def semantic_context(package_id:str,focus:str,p:P,budget:Annotated[int,Query(ge=1,le=100)]=30):
        from .semantic import neighborhood
        p.require('projections:read');data,_=store.get(p,'semantic',package_id);return neighborhood(data,focus,budget)
    original=app.openapi
    def enriched():
        if app.openapi_schema is None:
            from .openapi import enrich
            app.openapi_schema=enrich(original(),settings.contracts)
        return app.openapi_schema
    app.openapi=enriched
    return app
