from typing import Literal
from pydantic import BaseModel,ConfigDict,Field,model_validator
from .common import instant
class Model(BaseModel): model_config=ConfigDict(extra='forbid',strict=True)
class Availability(Model):
    availability_id:str=Field(min_length=8,max_length=200)
    subject_ref:str=Field(min_length=1,max_length=500)
    starts_at:str
    ends_at:str
    categories:list[str]=Field(default_factory=list,max_length=50)
    constraints:dict|None=None
    @model_validator(mode='after')
    def interval(self):
        if instant(self.starts_at)>=instant(self.ends_at): raise ValueError('End must follow start')
        return self
class EmailRender(Model):
    projection_id:str
    profile:Literal['minimal','compatible','portable_rich']='compatible'
class RelayDelivery(Model):
    delivery_id:str=Field(min_length=8,max_length=200)
    payload_type:Literal['ik_interaction','ik_protocol_record','korio_projection','artifact_ref','artifact_chunk','semantic_package','trust_bundle']
    payload_base64:str=Field(max_length=1_400_000)
    payload_digest:str=Field(pattern='^[a-f0-9]{64}$')
class LocationSession(Model):
    session_id:str=Field(min_length=8,max_length=200)
    task_ref:str=Field(min_length=1,max_length=500)
    purpose:str=Field(min_length=1,max_length=500)
    expires_at:str
    precision:Literal['coarse','precise']='coarse'
    consent:Literal[True]
    offline_upload:Literal['none','checkpoints']='none'
class LocationSample(Model):
    latitude:float=Field(ge=-90,le=90)
    longitude:float=Field(ge=-180,le=180)
    accuracy_m:float=Field(gt=0,le=100000)
    observed_at:str
class Device(Model):
    device_id:str=Field(min_length=8,max_length=200)
    subject_ref:str=Field(min_length=1,max_length=500)
    public_key_pem:str=Field(max_length=8192)
    proof_base64:str=Field(max_length=1024)
    challenge_id:str=Field(min_length=8,max_length=200)
class PendingBatch(Model): envelopes:list[dict]=Field(min_length=1,max_length=100)

class MobileOwnerAction(Model):
    owner_action_ref:str=Field(min_length=1,max_length=1000)
    surface_revision:int=Field(default=0,ge=0)
    input:dict|None=None
class PushToken(Model):
    token:str=Field(min_length=16,max_length=4096)
    provider:Literal['fcm']='fcm' 
class MandateCheck(Model):
    presentation_id:str
    requested_scope:dict|None=None
