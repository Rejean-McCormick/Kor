import base64
import json
import threading
import time
import urllib.error
import urllib.parse
import urllib.request
from cryptography.hazmat.primitives import hashes, serialization
from cryptography.hazmat.primitives.asymmetric import padding


def _b64url(raw: bytes) -> str:
    return base64.urlsafe_b64encode(raw).rstrip(b'=').decode()


class PushDispatcher:
    """FCM HTTP v1 sender. Optional at deployment, functional when a service account is configured.

    Push is only a wake-up/attention transport. The authoritative surface is always
    fetched/synchronized through the normal Kor projection API.
    """
    def __init__(self, store, service_account_file=None):
        self.store = store
        self._conf = None
        self._token = None
        self._token_expiry = 0
        self._lock = threading.Lock()
        if service_account_file is not None and service_account_file.exists():
            value = json.loads(service_account_file.read_text())
            required = {'client_email', 'private_key', 'project_id', 'token_uri'}
            if required <= set(value):
                self._conf = value

    @property
    def ready(self):
        return self._conf is not None

    def _access_token(self):
        with self._lock:
            if self._token and self._token_expiry > time.time() + 60:
                return self._token
            if not self._conf:
                return None
            now = int(time.time())
            header = _b64url(json.dumps({'alg': 'RS256', 'typ': 'JWT'}, separators=(',', ':')).encode())
            claims = _b64url(json.dumps({
                'iss': self._conf['client_email'],
                'scope': 'https://www.googleapis.com/auth/firebase.messaging',
                'aud': self._conf['token_uri'],
                'iat': now,
                'exp': now + 3600,
            }, separators=(',', ':')).encode())
            signing_input = f'{header}.{claims}'.encode()
            key = serialization.load_pem_private_key(self._conf['private_key'].encode(), password=None)
            signature = key.sign(signing_input, padding.PKCS1v15(), hashes.SHA256())
            assertion = f'{header}.{claims}.{_b64url(signature)}'
            body = urllib.parse.urlencode({
                'grant_type': 'urn:ietf:params:oauth:grant-type:jwt-bearer',
                'assertion': assertion,
            }).encode()
            req = urllib.request.Request(self._conf['token_uri'], data=body, headers={'Content-Type': 'application/x-www-form-urlencoded'})
            with urllib.request.urlopen(req, timeout=8) as response:
                payload = json.loads(response.read(1_048_576))
            self._token = payload['access_token']
            self._token_expiry = time.time() + int(payload.get('expires_in', 3600))
            return self._token

    def notify_surface(self, principal, surface):
        interruption = surface.get('interruption') or {}
        level = interruption.get('level', 'none')
        if level not in {'notify', 'priority_notify', 'interruptive'} or not self.ready:
            return 0
        access = self._access_token()
        if not access:
            return 0
        tokens = [value for value, _ in self.store.list(principal, 'push_token') if value.get('provider') == 'fcm']
        if not tokens:
            return 0
        title = (interruption.get('disclosure_title') or 'Kor')[:120]
        body = (interruption.get('disclosure_body') or 'Une mise à jour demande votre attention.')[:300]
        data = {
            'surface_id': str(surface['surface_id']),
            'revision': str(surface.get('revision', 0)),
            'interruption': str(level),
            'title': title,
            'body': body,
        }
        endpoint = f"https://fcm.googleapis.com/v1/projects/{urllib.parse.quote(self._conf['project_id'], safe='')}/messages:send"
        sent = 0
        for row in tokens:
            payload = json.dumps({'message': {'token': row['token'], 'data': data, 'android': {'priority': 'high' if level in {'priority_notify', 'interruptive'} else 'normal'}}}, separators=(',', ':')).encode()
            req = urllib.request.Request(endpoint, data=payload, headers={'Authorization': f'Bearer {access}', 'Content-Type': 'application/json; charset=utf-8'})
            try:
                with urllib.request.urlopen(req, timeout=8) as response:
                    response.read(1_048_576)
                sent += 1
            except (urllib.error.HTTPError, urllib.error.URLError, TimeoutError):
                # Periodic/pull sync remains the recovery path. Push failure never mutates owner state.
                continue
        return sent
