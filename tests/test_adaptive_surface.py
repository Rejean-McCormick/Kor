import copy
from datetime import timedelta
from pathlib import Path
import pytest
from kor_service.common import Problem, now, instant
from kor_service.contracts import Contracts
from conftest import headers, mobile_surface_v12

ROOT=Path(__file__).resolve().parents[1]

def test_surface_12_validates_full_adaptive_composition():
    Contracts(ROOT).validate('owner-surface.schema.json', mobile_surface_v12())

def test_surface_12_requires_revision_freshness_and_blocks():
    contracts=Contracts(ROOT)
    for field in ('revision','updated_at','freshness','blocks'):
        value=mobile_surface_v12(); value.pop(field)
        with pytest.raises(Problem): contracts.validate('owner-surface.schema.json', value)

def test_surface_12_rejects_undeclared_action_and_stale_safety(harness):
    client,_,_,_=harness
    value=mobile_surface_v12()
    # Use a freshness window around current test time so insertion succeeds and action is stale.
    current=instant(now())
    value['created_at']=(current-timedelta(hours=1)).isoformat()
    value['updated_at']=(current-timedelta(minutes=30)).isoformat()
    value['freshness']={'observed_at':(current-timedelta(hours=1)).isoformat(),'stale_after':(current-timedelta(minutes=1)).isoformat(),'expires_at':(current+timedelta(hours=1)).isoformat(),'policy':'safety_sensitive'}
    value['attention']['due_at']=(current+timedelta(hours=1)).isoformat()
    value['interruption']['expires_at']=(current+timedelta(hours=1)).isoformat()
    r=client.put('/v1/mobile/surfaces/'+value['surface_id'],json=value,headers=headers(**{'If-Match':'0'}))
    assert r.status_code==200, r.text
    action={'surface_revision':7,'owner_action_ref':'owner:continue','input':{'values':{'note':'ok'}}}
    r=client.post('/v1/mobile/surfaces/'+value['surface_id']+'/actions',json=action,headers=headers())
    assert r.status_code==409 and r.json()['code']=='surface_stale'

def test_surface_12_owner_action_requires_current_owner_revision(harness):
    client,_,_,_=harness
    value=mobile_surface_v12()
    current=instant(now())
    value['created_at']=(current-timedelta(minutes=1)).isoformat()
    value['updated_at']=current.isoformat()
    value['freshness']={'observed_at':current.isoformat(),'stale_after':(current+timedelta(hours=1)).isoformat(),'expires_at':(current+timedelta(hours=2)).isoformat(),'policy':'operational'}
    value['attention']['due_at']=(current+timedelta(hours=1)).isoformat()
    value['interruption']['expires_at']=(current+timedelta(hours=2)).isoformat()
    r=client.put('/v1/mobile/surfaces/'+value['surface_id'],json=value,headers=headers(**{'If-Match':'0'}))
    assert r.status_code==200, r.text
    r=client.post('/v1/mobile/surfaces/'+value['surface_id']+'/actions',json={'surface_revision':6,'owner_action_ref':'owner:continue'},headers=headers())
    assert r.status_code==409 and r.json()['code']=='surface_revision_changed'
    r=client.post('/v1/mobile/surfaces/'+value['surface_id']+'/actions',json={'surface_revision':7,'owner_action_ref':'owner:continue','input':{'block_id':'form','values':{'note':'ok'}}},headers=headers())
    assert r.status_code==202, r.text

def test_translation_policy_and_capability_contract_are_strict():
    contracts=Contracts(ROOT)
    value=mobile_surface_v12()
    value['blocks'][8]['translation_status']='stale'
    value['blocks'][8]['translation_policy']='block_action'
    contracts.validate('owner-surface.schema.json',value)
    bad=copy.deepcopy(value); bad['blocks'][3]['capability_requirements'][0]['importance']='magic'
    with pytest.raises(Problem): contracts.validate('owner-surface.schema.json',bad)


def test_surface_12_form_conditional_visibility_contract():
    contracts=Contracts(ROOT)
    value=mobile_surface_v12()
    form=next(block for block in value['blocks'] if block['kind']=='form')
    form['data']['fields'].append({
        'field_id':'details',
        'label':'Details',
        'type':'long_text',
        'required':True,
        'visible_when':{'field_id':'note','truthy':True},
    })
    contracts.validate('owner-surface.schema.json',value)
    bad=copy.deepcopy(value)
    bad_form=next(block for block in bad['blocks'] if block['kind']=='form')
    bad_form['data']['fields'][-1]['visible_when']={'field_id':'note'}
    with pytest.raises(Problem): contracts.validate('owner-surface.schema.json',bad)
