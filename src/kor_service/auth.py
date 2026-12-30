import hashlib
import hmac
import json
import threading
import time
from dataclasses import dataclass
from urllib.parse import urlparse

import httpx
import jwt
from fastapi import Depends
from fastapi.security import HTTPAuthorizationCredentials, HTTPBearer

from .common import Problem


@dataclass(frozen=True)
class Principal:
    tenant: str
    subject: str
    scopes: frozenset[str]

    def require(self, scope):
        if scope not in self.scopes:
            raise Problem(403, 'insufficient_scope', 'Required scope: ' + scope)


bearer = HTTPBearer(auto_error=False)


class Authenticator:
    """Authenticate local development tokens, pinned JWT keys, or trusted OIDC JWKS.

    OIDC never follows key locations embedded in a token. `jwks_uri` is deployment
    configuration and must be HTTPS. Keys are cached briefly and refreshed once on
    an unknown `kid`, allowing normal identity-provider rotation without accepting
    attacker-controlled key URLs.
    """

    def __init__(self, path):
        self.path = path
        self._jwks_lock = threading.Lock()
        self._jwks_cache: dict[str, tuple[float, dict[str, dict]]] = {}
        self.config()

    def config(self):
        value = json.loads(self.path.read_text())
        if value.get('mode') not in {'local', 'jwt', 'oidc'}:
            raise ValueError('Select local, jwt or oidc authentication')
        if value.get('mode') == 'oidc':
            for field in ('issuer', 'audience', 'jwks_uri'):
                if not isinstance(value.get(field), str) or not value[field]:
                    raise ValueError('OIDC authentication requires issuer, audience and jwks_uri')
            parsed = urlparse(value['jwks_uri'])
            if parsed.scheme != 'https' or not parsed.hostname or parsed.username or parsed.password:
                raise ValueError('OIDC jwks_uri must be an absolute HTTPS URL without userinfo')
        return value

    def _fetch_jwks(self, conf: dict) -> dict[str, dict]:
        uri = conf['jwks_uri']
        ttl = int(conf.get('jwks_cache_seconds', 300))
        ttl = max(30, min(ttl, 3600))
        now = time.time()
        cached = self._jwks_cache.get(uri)
        if cached and cached[0] > now:
            return cached[1]
        with self._jwks_lock:
            cached = self._jwks_cache.get(uri)
            if cached and cached[0] > time.time():
                return cached[1]
            try:
                with httpx.Client(timeout=5.0, follow_redirects=False) as client:
                    response = client.get(uri, headers={'Accept': 'application/json'})
                if response.status_code != 200 or len(response.content) > 1_048_576:
                    raise ValueError()
                payload = response.json()
                keys = payload.get('keys')
                if not isinstance(keys, list):
                    raise ValueError()
                result = {}
                for key in keys:
                    if not isinstance(key, dict):
                        continue
                    kid = key.get('kid')
                    alg = key.get('alg')
                    if isinstance(kid, str) and kid and alg in {'RS256', 'ES256'} and key.get('use', 'sig') == 'sig':
                        result[kid] = key
                if not result:
                    raise ValueError()
            except (httpx.HTTPError, ValueError, TypeError, json.JSONDecodeError) as exc:
                raise Problem(503, 'identity_keys_unavailable', 'Trusted identity verification keys are unavailable') from exc
            self._jwks_cache[uri] = (time.time() + ttl, result)
            return result

    def _oidc_principal(self, token: str, conf: dict) -> Principal | None:
        try:
            header = jwt.get_unverified_header(token)
            kid = header.get('kid')
            alg = header.get('alg')
            if not isinstance(kid, str) or alg not in {'RS256', 'ES256'}:
                raise ValueError()
            keys = self._fetch_jwks(conf)
            if kid not in keys:
                with self._jwks_lock:
                    self._jwks_cache.pop(conf['jwks_uri'], None)
                keys = self._fetch_jwks(conf)
            jwk = keys[kid]
            if jwk.get('alg') and jwk['alg'] != alg:
                raise ValueError()
            public_key = jwt.PyJWK.from_dict(jwk, algorithm=alg).key
            claims = jwt.decode(
                token,
                public_key,
                algorithms=[alg],
                issuer=conf['issuer'],
                audience=conf['audience'],
                leeway=int(conf.get('leeway_seconds', 30)),
                options={'require': ['exp', 'iat', 'sub', 'iss', 'aud']},
            )
            subject_claim = conf.get('subject_claim', 'sub')
            tenant_claim = conf.get('tenant_claim', 'tenant_id')
            scope_claim = conf.get('scope_claim', 'scope')
            subject = claims.get(subject_claim)
            tenant = claims.get(tenant_claim)
            raw_scopes = claims.get(scope_claim, '')
            if not isinstance(subject, str) or not subject or not isinstance(tenant, str) or not tenant:
                raise ValueError()
            if isinstance(raw_scopes, str):
                scopes = frozenset(raw_scopes.split())
            elif isinstance(raw_scopes, list) and all(isinstance(x, str) for x in raw_scopes):
                scopes = frozenset(raw_scopes)
            else:
                raise ValueError()
            required_claims = conf.get('required_claims', {})
            if not isinstance(required_claims, dict) or any(claims.get(k) != v for k, v in required_claims.items()):
                raise ValueError()
            return Principal(tenant, subject, scopes)
        except Problem:
            raise
        except (jwt.PyJWTError, ValueError, KeyError, TypeError):
            return None

    def __call__(self, credentials: HTTPAuthorizationCredentials | None = Depends(bearer)) -> Principal:
        if not credentials or credentials.scheme.lower() != 'bearer':
            raise Problem(401, 'authentication_required', 'Bearer authentication required')
        token = credentials.credentials
        if len(token) > 16384:
            raise Problem(401, 'invalid_token', 'Invalid credentials')
        conf = self.config()
        if conf['mode'] == 'local':
            fingerprint = hashlib.sha256(token.encode()).hexdigest()
            for entry in conf.get('tokens', []):
                if hmac.compare_digest(fingerprint, entry['sha256']):
                    return Principal(entry['tenant'], entry['subject'], frozenset(entry['scopes']))
        elif conf['mode'] == 'jwt':
            try:
                header = jwt.get_unverified_header(token)
                key = next(k for k in conf['keys'] if k['kid'] == header.get('kid'))
                if header.get('alg') != key['alg'] or key['alg'] not in {'RS256', 'ES256'}:
                    raise ValueError()
                claims = jwt.decode(
                    token,
                    key['pem'],
                    algorithms=[key['alg']],
                    issuer=conf['issuer'],
                    audience=conf['audience'],
                    leeway=15,
                    options={'require': ['exp', 'iat', 'sub', 'iss', 'aud', 'tenant_id', 'jti']},
                )
                if claims['jti'] in conf.get('revoked_jti', []):
                    raise ValueError()
                if not all(isinstance(claims[k], str) and claims[k] for k in ['sub', 'tenant_id']):
                    raise ValueError()
                if not isinstance(claims.get('scope', ''), str):
                    raise ValueError()
                return Principal(claims['tenant_id'], claims['sub'], frozenset(claims.get('scope', '').split()))
            except (jwt.PyJWTError, ValueError, KeyError, TypeError, StopIteration):
                pass
        else:
            principal = self._oidc_principal(token, conf)
            if principal is not None:
                return principal
        raise Problem(401, 'invalid_token', 'Invalid or expired credentials')
