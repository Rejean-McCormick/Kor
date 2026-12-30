"""COSE integrity does not authorize owner effects."""
import io
import struct
import time
import cbor2
from cryptography.exceptions import InvalidSignature
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.asymmetric import ec
from cryptography.hazmat.primitives.asymmetric.utils import decode_dss_signature, encode_dss_signature
from .common import Problem, digest
MAX_FRAME=1_048_576
TYPES={'ik_interaction','ik_protocol_record','korio_projection','artifact_ref','artifact_chunk','semantic_package','trust_bundle','kor_delivery_receipt'}
def decode_canonical(data):
    if not data or len(data)>MAX_FRAME: raise Problem(413,'frame_size','Portable object exceeds size policy')
    try:
        stream=io.BytesIO(data);value=cbor2.CBORDecoder(stream).decode()
        if stream.read(1) or cbor2.dumps(value,canonical=True)!=data: raise ValueError()
        return value
    except (ValueError,TypeError,RecursionError,cbor2.CBORDecodeError) as exc: raise Problem(422,'invalid_cbor','Invalid deterministic CBOR') from exc

def sign_package(payload,key,kid,audience,expires):
    if not isinstance(key.curve,ec.SECP256R1) or not kid or not audience: raise ValueError('P-256 key, kid and audience required')
    protected=cbor2.dumps({1:-7,4:kid,3:'application/kor-portable+cbor'},canonical=True)
    body=cbor2.dumps({'version':'kor-portable/2.1','audience':audience,'expires':expires,'payload':payload},canonical=True)
    structure=cbor2.dumps(['Signature1',protected,b'',body],canonical=True)
    r,s=decode_dss_signature(key.sign(structure,ec.ECDSA(hashes.SHA256())))
    result=cbor2.dumps(cbor2.CBORTag(18,[protected,{},body,r.to_bytes(32,'big')+s.to_bytes(32,'big')]),canonical=True)
    if len(result)>MAX_FRAME: raise Problem(413,'frame_size','Portable object exceeds size policy')
    return result

def verify_package(data,keys,audience,clock=None):
    try:
        tag=decode_canonical(data)
        if not isinstance(tag,cbor2.CBORTag) or tag.tag!=18 or len(tag.value)!=4: raise ValueError()
        protected,unprotected,body,signature=tag.value;header=decode_canonical(protected)
        if set(header)!={1,3,4} or header[1]!=-7 or header[3]!='application/kor-portable+cbor' or unprotected!={} or len(signature)!=64: raise ValueError()
        key=keys[header[4]]
        if not isinstance(key.curve,ec.SECP256R1): raise ValueError()
        structure=cbor2.dumps(['Signature1',protected,b'',body],canonical=True)
        key.verify(encode_dss_signature(int.from_bytes(signature[:32],'big'),int.from_bytes(signature[32:],'big')),structure,ec.ECDSA(hashes.SHA256()))
        content=decode_canonical(body)
        if set(content)!={'version','audience','expires','payload'} or content['version']!='kor-portable/2.1' or content['audience']!=audience or type(content['expires']) is not int or content['expires']<=(int(time.time()) if clock is None else clock) or not isinstance(content['payload'],bytes): raise ValueError()
        return content['payload']
    except (KeyError,ValueError,TypeError,AttributeError,OverflowError,InvalidSignature) as exc: raise Problem(422,'invalid_portable_proof','Integrity, signer, audience or expiry failed') from exc

def encode_frame(session,sequence,delivery_id,kind,payload):
    if kind not in TYPES or type(sequence) is not int or sequence<0 or not session or not delivery_id: raise ValueError('Invalid frame metadata')
    body=cbor2.dumps({'v':2,'session':session,'seq':sequence,'delivery_id':delivery_id,'type':kind,'digest':digest(payload),'payload':payload},canonical=True)
    if len(body)>MAX_FRAME: raise Problem(413,'frame_size','Frame exceeds 1 MiB')
    return struct.pack('!I',len(body))+body

def decode_frame(data,session,last_sequence):
    if len(data)<4 or struct.unpack('!I',data[:4])[0]!=len(data)-4: raise Problem(422,'invalid_frame_length','Incorrect frame length')
    v=decode_canonical(data[4:])
    if not isinstance(v,dict) or set(v)!={'v','session','seq','delivery_id','type','digest','payload'}: raise Problem(422,'invalid_frame','Invalid frame shape')
    if v['v']!=2 or v['session']!=session or type(v['seq']) is not int or v['seq']<=last_sequence: raise Problem(409,'relay_replay','Wrong session or replayed sequence')
    if not isinstance(v['type'],str) or v['type'] not in TYPES or not isinstance(v['payload'],bytes) or v['digest']!=digest(v['payload']) or not isinstance(v['delivery_id'],str) or not v['delivery_id']: raise Problem(422,'relay_integrity','Invalid relay payload or digest')
    return v
