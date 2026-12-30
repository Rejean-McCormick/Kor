import json,struct
from pathlib import Path
from email import policy
from email.parser import BytesParser
from email.message import EmailMessage
import cbor2,pytest
from cryptography.hazmat.primitives.asymmetric import ec
from cryptography.hazmat.primitives import serialization
from kor_service.common import Problem
from kor_service.portable import sign_package,verify_package,encode_frame,decode_frame,decode_canonical
from kor_service.email_transport import render_email,inspect_email
from kor_service.semantic import neighborhood
from conftest import projection

def test_cose_integrity_audience_expiry():
    key=ec.generate_private_key(ec.SECP256R1());data=sign_package(b'protected',key,b'key-1','alice',200)
    assert verify_package(data,{b'key-1':key.public_key()},'alice',100)==b'protected'
    for candidate,audience,clock in [(data,'bob',100),(data,'alice',201),(data[:-1]+bytes([data[-1]^1]),'alice',100)]:
        with pytest.raises(Problem):verify_package(candidate,{b'key-1':key.public_key()},audience,clock)
    with pytest.raises(Problem):verify_package(data,{},'alice',100)

def test_noncanonical_duplicate_trailing_cbor():
    for data in [bytes.fromhex('a2616101616102'),cbor2.dumps({'a':1})+b'\x00']:
        with pytest.raises(Problem):decode_canonical(data)

def test_frames_replay_session_length_and_budget():
    frame=encode_frame('session-1',1,'delivery-1','ik_interaction',b'original');assert decode_frame(frame,'session-1',0)['payload']==b'original'
    for session,seq in [('session-1',1),('session-2',0)]:
        with pytest.raises(Problem):decode_frame(frame,session,seq)
    with pytest.raises(Problem):decode_frame(frame[:-1],'session-1',0)
    with pytest.raises(Problem):encode_frame('s',1,'d','ik_interaction',b'x'*1_048_576)

@pytest.mark.parametrize('body,candidate',[(b'ACCEPT','accept'),(b'DECLINE','decline'),(b'> ACCEPT',None),(b'On Tuesday Alice wrote:\nACCEPT',None),(b'ACCEPT\nDECLINE',None),(b'accept',None)])
def test_reply_grammar(body,candidate):assert inspect_email(b'Content-Type: text/plain\r\n\r\n'+body)[1]==candidate

@pytest.mark.parametrize('mode',['minimal','compatible','portable_rich'])
def test_email_determinism_and_escape(mode):
    p=projection();raw=render_email(p,mode);assert raw==render_email(p,mode);msg=BytesParser(policy=policy.default).parsebytes(raw)
    assert msg['X-Kor-Interaction-ID']=='interaction-0001'
    for part in msg.walk():
        if part.get_content_type()=='text/html':assert '<script>' not in part.get_content()
        if part.get_content_type() in ['text/plain','text/markdown']:assert 'Mission terrain' in part.get_content()

@pytest.mark.parametrize('value',[None,[],{},1,{'v':2,'session':'s','seq':1,'delivery_id':'d','type':[],'digest':'x','payload':b'a'}])
def test_malformed_frame_errors(value):
    body=cbor2.dumps(value,canonical=True)
    with pytest.raises(Problem):decode_frame(struct.pack('!I',len(body))+body,'s',0)

def test_mime_limit_and_no_html_reply():
    msg=EmailMessage();msg.set_content('<b>ACCEPT</b>',subtype='html');assert inspect_email(msg.as_bytes())[1] is None
    raw=b'Content-Type: multipart/mixed; boundary=x\r\n\r\n'+b'--x\r\nContent-Type: text/plain\r\n\r\na\r\n'*101+b'--x--\r\n'
    with pytest.raises(Problem):inspect_email(raw,max_parts=100)

def test_graph_cycles_and_budget():
    p={'nodes':[{'id':i,'label':i} for i in 'abcd'],'edges':[{'source':a,'target':b,'label':'related'} for a,b in [('a','c'),('a','b'),('c','a'),('b','d')]]}
    result=neighborhood(p,'a',3);assert [n['id'] for n in result['nodes']]==['a','b','c'];assert result['truncated'] and result['authority']=='context_projection_only'
    p['edges'].append({'source':'d','target':'x','label':'bad'})
    with pytest.raises(Problem):neighborhood(p,'a')

def test_published_portable_vector():
    v=json.loads((Path(__file__).parent/'fixtures/portable-vector.json').read_text());key=serialization.load_pem_public_key(v['public_key_pem'].encode());payload=bytes.fromhex(v['payload_hex'])
    assert verify_package(bytes.fromhex(v['cose_sign1_hex']),{bytes.fromhex(v['kid_hex']):key},v['audience'],v['verification_clock'])==payload
    assert encode_frame('test-session',1,'test-delivery','korio_projection',payload).hex()==v['relay_frame_hex']
