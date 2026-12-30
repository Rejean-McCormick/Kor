import html
import re
from email import policy
from email.message import EmailMessage
from email.parser import BytesParser
from email.utils import format_datetime
from .common import Problem,digest,instant,now,json_bytes

def markdown(projection):
    def esc(s): return re.sub(r'([\\`*_{}\[\]()#+.!<>])',r'\\\1',s)
    p=projection['presentation'];lines=['# '+esc(p['title']),'',esc(p['summary'])]
    if p.get('body'): lines+=['',esc(p['body'])]
    for key,label in [('respond_by','Répondre avant'),('execute_by','Exécuter avant'),('valid_until','Valide jusqu’au')]:
        value=(projection.get('timing') or {}).get(key)
        if value: lines+=['',f'{label} : {value}']
    for key in ['authority_explanation','provenance_explanation']:
        if p.get(key): lines+=['',esc(p[key])]
    lines+=['','Interaction : '+esc(projection['interaction_ref']['id']),'','La livraison ne confirme ni l’acceptation ni la réussite de l’action.']
    if projection.get('actions'):
        lines+=['','Actions après authentification et confirmation :']+['- '+esc(a['label']) for a in projection['actions']]
    return '\n'.join(lines)+'\n'

def render_email(projection,mode,sender='kor@localhost',recipient='recipient@localhost'):
    if mode not in {'minimal','compatible','portable_rich'}: raise Problem(422,'email_profile','Unsupported rendering profile')
    msg=EmailMessage(policy=policy.SMTP);msg['From']=sender;msg['To']=recipient
    msg['Subject']=' '.join(projection['presentation']['title'].splitlines())
    msg['Date']=format_datetime(instant(projection['created_at']))
    ident=digest((projection['projection_id']+mode).encode())[:40]
    msg['Message-ID']=f'<{ident}@kor.local>';msg['X-Kor-Interaction-ID']=projection['interaction_ref']['id'];msg['X-Kor-Projection-ID']=projection['projection_id']
    p=projection['interaction_ref']['profile'];msg['X-Kor-Profile']=p['id']+'/'+p['version']
    text=markdown(projection)
    if mode=='minimal': msg.set_content(text,subtype='markdown',charset='utf-8')
    else:
        msg.set_content(text,charset='utf-8');msg.add_alternative(text,subtype='markdown',charset='utf-8')
        msg.add_alternative("<!doctype html><html lang='fr'><body><pre>"+html.escape(text)+'</pre></body></html>',subtype='html',charset='utf-8')
        msg.set_boundary('kor-alt-'+ident)
        if mode=='portable_rich':
            msg.add_attachment(json_bytes(projection),maintype='application',subtype='korio+json',filename='projection.json');msg.set_boundary('kor-mixed-'+ident)
    return msg.as_bytes()

def inspect_email(raw,max_bytes=1_048_576,max_parts=100,max_depth=12):
    if len(raw)>max_bytes: raise Problem(413,'email_too_large','Email exceeds ingress limit')
    try: message=BytesParser(policy=policy.default).parsebytes(raw)
    except (ValueError,RecursionError) as exc: raise Problem(422,'malformed_mime','Malformed MIME source') from exc
    parts=[];texts=[]
    def walk(part,depth):
        if depth>max_depth or len(parts)>=max_parts: raise Problem(413,'mime_complexity','MIME nesting or part limit exceeded')
        if part.defects: raise Problem(422,'malformed_mime','Malformed MIME source')
        content=part.get_payload(decode=True) or b''
        parts.append({'part_id':str(len(parts)+1),'media_type':part.get_content_type(),'digest_sha256':digest(content),'size_bytes':len(content)})
        if part.is_multipart():
            for sub in part.iter_parts(): walk(sub,depth+1)
        elif part.get_content_type()=='text/plain' and part.get_content_disposition()!='attachment':
            try: texts.append(content.decode(part.get_content_charset() or 'utf-8'))
            except (UnicodeError,LookupError): pass
    walk(message,0)
    artifact={'artifact_id':'email-'+digest(raw),'raw_digest_sha256':digest(raw),'received_at':now(),'mime_parts':parts,'message_id':str(message['Message-ID']) if message['Message-ID'] else None,'subject':str(message['Subject'] or '')[:4096],'trusted_auth_results':[]}
    # Exact token is a candidate only. From/DKIM text and quoted history grant no authority.
    candidate={'ACCEPT':'accept','DECLINE':'decline'}.get(texts[0].strip() if len(texts)==1 else '')
    return artifact,candidate
