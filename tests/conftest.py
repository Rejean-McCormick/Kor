import hashlib,json
import pytest
from cryptography.fernet import Fernet
from fastapi.testclient import TestClient
from kor_service.app import create_app
from kor_service.config import Settings
from kor_service.cli import SCOPES
from kor_service.ik import ValidatedInteraction
from kor_service.common import Problem,json_bytes,digest
class SimulatedOwner:
    """Invented test fixture format; deliberately NOT an IK implementation."""
    ready=True
    def __init__(self):self.effects={};self.fail=False;self.result=None
    def validate(self,e,p):
        if set(e)!={'test_id','test_key','test_subject','test_data'} or e['test_subject']!=p.subject:raise Problem(422,'test_envelope','Invalid simulation fixture')
        return ValidatedInteraction(e['test_id'],'test.owner.respond','0.0.0','test-owner',e['test_key'],digest(json_bytes(e['test_data'])))
    def deliver(self,e,p):
        if self.fail:raise TimeoutError()
        self.effects.setdefault(e['test_key'],e['test_data']);return self.result
    def reconcile(self,e,p):return self.result
    def build_owner_action(self,surface,action_ref,input_value,p):
        if action_ref!='owner:continue': raise Problem(422,'test_action','Unknown simulated owner action')
        return {'test_id':'test-owner-action-1','test_key':'owner-action:'+surface['surface_id'],'test_subject':p.subject,'test_data':{'surface_id':surface['surface_id'],'action_ref':action_ref,'input':input_value}}
@pytest.fixture
def harness(tmp_path):
    tokens={'alice':('tenant-a','alice',SCOPES),'bob':('tenant-a','bob',SCOPES),'other':('tenant-b','alice',SCOPES),'reader':('tenant-a','alice',['projections:read'])}
    auth=tmp_path/'auth.json';auth.write_text(json.dumps({'mode':'local','tokens':[{'sha256':hashlib.sha256(k.encode()).hexdigest(),'tenant':v[0],'subject':v[1],'scopes':v[2]} for k,v in tokens.items()]}))
    key=tmp_path/'key';key.write_bytes(Fernet.generate_key());settings=Settings(database=tmp_path/'test.db',auth_file=auth,encryption_key_file=key)
    owner=SimulatedOwner();app=create_app(settings,binding=owner)
    with TestClient(app) as c:yield c,app,owner,settings

def headers(token='alice',**extra):return {'Authorization':'Bearer '+token,**extra}
def projection(identifier='projection-0001'):
    return {'projection_specversion':'korio/2.0','projection_id':identifier,'interaction_ref':{'id':'interaction-0001','specversion':'ik/1.1','class':'event','profile':{'id':'orgo.task.offer.published','version':'1.0.0'}},'audience':{'subject_ref':'alice'},'presentation':{'kind':'task_offer','title':'Mission terrain','summary':'Vérifier la livraison.','body':'<script>alert(1)</script>'},'created_at':'2026-01-01T00:00:00Z'}
def envelope(identifier='test-interaction-1',key='test-key-1',data=None):return {'test_id':identifier,'test_key':key,'test_subject':'alice','test_data':data or {'decision':'accept'}}
def mobile_surface(identifier='surface-home-0001', subject='alice', world='world-demo', order=0, primary=True):
    return {
        'surface_specversion':'kor.surface/1.1',
        'surface_id':identifier,
        'owner':{'system':'konnaxion','surface_ref':'konnaxion:world:demo/home','deep_link':'https://example.test/w/demo'},
        'audience':{'subject_ref':subject,'locale':'fr-CA'},
        'world':{'world_ref':world,'title':'Mon World'},
        'navigation':{'destination_ref':'nav:home','stable_key':'home','label':'Accueil','icon':'home','group':'Principal','order':order,'primary':primary,'primary_candidate':primary,'parent_surface_ref':None},
        'presentation':{'title':'Bonjour Alice','announcement':'Deux éléments demandent votre attention.','body':None},
        'attention':{'kind':'required','priority_band':4,'required':True,'unread':False,'changed':False,'due_at':'2030-01-01T12:00:00Z','badge':'2','reason':'Deux actions requises'},
        'promotion':{'eligible':True,'placements':['home_primary','home_attention'],'owner_weight':10,'reason':'À faire maintenant','starts_at':None,'expires_at':None},
        'continuation':{'resumable':True,'progress':0.5,'resume_surface_ref':'surface-work-0002','label':'Continuer'},
        'primary_action':{'label':'Continuer mon travail','kind':'navigate','target_surface_ref':'surface-work-0002','requires_confirmation':False},
        'secondary_actions':[{'label':'Confirmer','kind':'owner_action','owner_action_ref':'owner:continue','requires_confirmation':True}],
        'stats':[{'label':'à traiter','value':'2'},{'label':'actifs','value':'12'}],
        'items':[{'item_ref':'item:1','title':'Nouvelle consigne','summary':'Consultez la mise à jour.','meta':'Aujourd’hui','target_surface_ref':'surface-work-0002','deep_link':None,'attention':{'kind':'changed','priority_band':2,'required':False,'unread':False,'changed':True,'due_at':None,'badge':None,'reason':'Mis à jour'},'promotion':{'eligible':True,'placements':['home_attention'],'owner_weight':5,'reason':'Nouveau','starts_at':None,'expires_at':None}}],
        'created_at':'2030-01-01T00:00:00Z',
        'expires_at':None,
    }



def mobile_surface_v12(identifier='surface-adaptive-0001', subject='alice', world='world-demo'):
    value=mobile_surface(identifier, subject, world)
    value['surface_specversion']='kor.surface/1.2'
    value['revision']=7
    value['updated_at']='2030-01-01T01:00:00Z'
    value['intent']='act'
    value['freshness']={'observed_at':'2030-01-01T00:59:00Z','stale_after':'2030-01-01T02:00:00Z','expires_at':'2030-01-01T04:00:00Z','policy':'safety_sensitive'}
    value['attention'].update({'class':'A1','dismissible':False,'snooze_allowed':False,'max_snooze_minutes':None})
    value['interruption']={'level':'priority_notify','allowed_cross_world':True,'requires_acknowledgement':True,'acknowledgement_action_ref':'owner:continue','expires_at':'2030-01-01T04:00:00Z','reason':'Instruction importante','disclosure_title':'Attention requise','disclosure_body':'Une instruction de sécurité doit être confirmée.'}
    value['blocks']=[
      {'block_id':'announce','kind':'announcement','title':'Situation','data':{'text':'La collecte est active.','tone':'warning'}},
      {'block_id':'steps','kind':'checklist','title':'Étapes','data':{'items':[{'item_id':'step-1','label':'Inspecter','required':True,'state':'open'}],'submit_action':{'label':'Soumettre','kind':'owner_action','owner_action_ref':'owner:continue','requires_confirmation':True}}},
      {'block_id':'form','kind':'form','title':'Observation','data':{'fields':[{'field_id':'note','label':'Note','type':'long_text','required':True,'min_length':3}],'submit_action':{'label':'Envoyer','kind':'owner_action','owner_action_ref':'owner:continue','requires_confirmation':False}}},
      {'block_id':'capture','kind':'capture','title':'Preuves','data':{'modes':['photo','audio','file','qr','location'],'max_items':10,'submit_action':{'label':'Joindre','kind':'owner_action','owner_action_ref':'owner:continue','requires_confirmation':False}},'capability_requirements':[{'capability':'camera','importance':'preferred','purpose':'Prendre une photo','fallback':'Ajouter un fichier'}]},
      {'block_id':'timeline','kind':'timeline','title':'Chronologie','data':{'events':[{'event_id':'e1','title':'Signal reçu','observed_at':'2030-01-01T00:10:00Z','recorded_at':'2030-01-01T00:11:00Z','synced_at':'2030-01-01T00:12:00Z'}]}},
      {'block_id':'map','kind':'map','title':'Lieux','data':{'points':[{'point_id':'p1','label':'Site A','latitude':45.5,'longitude':-72.0,'observed_at':'2030-01-01T00:15:00Z','precision_m':12.0}],'show_route':False}},
      {'block_id':'compare','kind':'compare','title':'Options','data':{'criteria':[{'criterion_id':'c1','label':'Délai'}],'options':[{'option_id':'o1','label':'Option A','values':{'c1':'10 min'}},{'option_id':'o2','label':'Option B','values':{'c1':'20 min'}}]}},
      {'block_id':'discussion','kind':'discussion','title':'Échanges','data':{'messages':[{'message_id':'m1','body':'Reçu.','created_at':'2030-01-01T00:20:00Z','author':'Équipe'}],'submit_action':{'label':'Répondre','kind':'owner_action','owner_action_ref':'owner:continue','requires_confirmation':False}}},
      {'block_id':'media','kind':'media','title':'Consigne','content_locale':'fr-CA','source_revision':7,'translation_revision':7,'translation_status':'current','translation_policy':'display_with_warning','data':{'items':[{'media_id':'md1','kind':'text','title':'Instruction','text':'Rester dans la zone autorisée.','locale':'fr-CA','source_ref':'owner:doc:1'}]}},
      {'block_id':'relationship','kind':'relationship','title':'Relations','data':{'nodes':[{'node_id':'n1','label':'Incident'},{'node_id':'n2','label':'Site','target_surface_ref':identifier}],'edges':[{'from':'n1','to':'n2','label':'concerne'}]}},
      {'block_id':'status','kind':'status','title':'État','data':{'items':[{'label':'Synchronisation','state':'current','detail':'À jour','updated_at':'2030-01-01T01:00:00Z'}]}},
    ]
    value['blocks'].extend([
      {'block_id':'actions','kind':'action','title':'Actions','data':{'actions':[{'label':'Continuer','kind':'owner_action','owner_action_ref':'owner:continue','requires_confirmation':False}]}},
      {'block_id':'block-stats','kind':'stats','title':'Repères','data':{'values':[{'label':'Actifs','value':'12','detail':'éléments'}]}},
      {'block_id':'block-list','kind':'list','title':'À voir','data':{'items':[{'item_ref':'list:1','title':'Document','summary':'Information liée','meta':'Nouveau','target_surface_ref':identifier,'deep_link':None}],'empty_text':'Aucun élément'}},
      {'block_id':'evidence','kind':'evidence','title':'Preuves','data':{'items':[{'artifact_ref':'owner:artifact:1','title':'Photo source','media_type':'image/jpeg','source':'Terrain','captured_at':'2030-01-01T00:30:00Z','digest_sha256':'aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa','verification_status':'owner_supplied','sync_status':'current','deep_link':'https://example.test/artifacts/1'}]}},
    ])
    return value
