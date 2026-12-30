import json

def enrich(schema,root):
    schemas=schema['components']['schemas']
    for filename,name in [('korio.schema.json','KorioProjection'),('relay-session.schema.json','RelaySession'),('mandate-presentation.schema.json','MandatePresentation'),('semantic-package.schema.json','SemanticPackage')]:
        value=json.loads((root/'schemas'/filename).read_text());value.pop('$schema',None);value.pop('$id',None);schemas[name]=value
    for path,name in [('/v1/projections','KorioProjection'),('/v1/relay/sessions','RelaySession'),('/v1/mandate/presentations','MandatePresentation'),('/v1/semantic/packages','SemanticPackage')]:
        schema['paths'][path]['post']['requestBody']={'required':True,'content':{'application/json':{'schema':{'$ref':'#/components/schemas/'+name}}}}
    for path,ctype in [('/v1/artifacts','application/octet-stream'),('/v1/email/ingress','message/rfc822')]:
        schema['paths'][path]['post']['requestBody']={'required':True,'content':{ctype:{'schema':{'type':'string','format':'binary'}}}}
    schema['paths']['/v1/interactions']['post']['requestBody']={'required':True,'description':'Exact canonical IK envelope; schema, authority and fingerprint validation require the externally pinned deployment binding. Missing binding returns 503.','content':{'application/json':{'schema':{'type':'object','x-canonical-dependency':'https://interaction-kernel.dev/schemas/1.1/envelope.schema.json'}}}}
    schemas['InteractionStatus']={'type':'object','additionalProperties':False,'required':['interaction_id','transport_state','admission_state','outcome_state','attempt_count','ik_receipt','owner_state_ref','last_error_code'],'properties':{
        'interaction_id':{'type':'string'},'transport_state':{'enum':['queued','sending','transported','retry_wait','failed']},'admission_state':{'enum':['unknown','accepted','rejected','blocked']},'outcome_state':{'enum':['unknown','succeeded','failed']},'attempt_count':{'type':'integer','minimum':0},'ik_receipt':{'type':['object','null'],'description':'Canonical receipt authenticated/validated by deployment binding, never accepted from raw client status'},'owner_state_ref':{'type':['string','null']},'last_error_code':{'type':['string','null']}}}
    for path,method,status in [('/v1/interactions','post','202'),('/v1/interactions/{interaction_id}/status','get','200'),('/v1/interactions/{interaction_id}/reconcile','post','200')]:
        schema['paths'][path][method]['responses'][status]['content']={'application/json':{'schema':{'$ref':'#/components/schemas/InteractionStatus'}}}
    schema['paths']['/v1/korios/{projection_id}']['get']['responses']['200']['content']={'application/json':{'schema':{'$ref':'#/components/schemas/KorioProjection'}}}
    for path,methods in schema['paths'].items():
        if path.startswith('/v1/'):
            for operation in methods.values():
                for code,description in [('401','Authentication required'),('403','Insufficient scope'),('409','Revision/idempotency conflict'),('413','Size or quota exceeded'),('503','Canonical owner binding/verifier unavailable')]: operation['responses'].setdefault(code,{'description':description})
    return schema
