from __future__ import annotations

import argparse
import hashlib
import json
import os
import secrets
import threading
import time
from pathlib import Path
from urllib.parse import urlsplit

import httpx
from cryptography.fernet import Fernet
from fastapi.responses import JSONResponse


def _atomic_write(path: Path, data: bytes) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    temp = path.with_name(path.name + f'.tmp-{os.getpid()}')
    with open(temp, 'xb') as handle:
        handle.write(data)
    try:
        os.chmod(temp, 0o600)
    except OSError:
        pass
    os.replace(temp, path)


def ensure_local_credentials(runtime_dir: Path) -> None:
    runtime_dir.mkdir(parents=True, exist_ok=True)
    auth = runtime_dir / 'auth.json'
    key = runtime_dir / 'data.key'
    token = runtime_dir / 'token.txt'
    if auth.exists() and key.exists() and token.exists():
        return
    if any(path.exists() for path in (auth, key, token)):
        raise RuntimeError(f'Kor runtime credentials are incomplete in {runtime_dir}; remove the partial set and restart Koali')
    from kor_service.cli import SCOPES
    raw_token = secrets.token_urlsafe(40)
    auth_payload = {
        'mode': 'local',
        'tokens': [{
            'sha256': hashlib.sha256(raw_token.encode()).hexdigest(),
            'tenant': 'local',
            'subject': 'koali-local',
            'scopes': SCOPES,
        }],
    }
    _atomic_write(auth, (json.dumps(auth_payload, indent=2) + '\n').encode())
    _atomic_write(key, Fernet.generate_key() + b'\n')
    _atomic_write(token, raw_token.encode() + b'\n')



def _local_orgo_origin(value: str) -> str:
    """Allow only a literal local HTTP origin, never a path or userinfo trick."""
    try:
        parsed = urlsplit(value)
        port = parsed.port
    except ValueError as exc:
        raise RuntimeError('Orgo local binding requires a valid loopback HTTP origin') from exc
    if (parsed.scheme != 'http' or parsed.hostname not in {'127.0.0.1', 'localhost', '::1'}
            or parsed.username is not None or parsed.password is not None
            or not port or parsed.path not in {'', '/'} or parsed.query or parsed.fragment):
        raise RuntimeError('Orgo local binding requires an exact loopback HTTP origin')
    # Rebuild only from validated components to avoid forwarding untrusted URL text.
    hostname = f'[{parsed.hostname}]' if ':' in parsed.hostname else parsed.hostname
    return f'http://{hostname}:{port}'


def _require_local_listener(host: str) -> None:
    """Koali service uses locally generated bearer tokens and must never be exposed."""
    if host not in {'127.0.0.1', '::1', 'localhost'}:
        raise RuntimeError('Kor Koali local service must bind to a loopback host only')


def bind_local_orgo(timeout_seconds: float = 120.0) -> None:
    if os.environ.get('KOALI_KOR_AUTO_BIND_ORGO', '').lower() not in {'1', 'true', 'yes', 'on'}:
        return
    if os.environ.get('ORGO_KOR_TOKEN') and os.environ.get('ORGO_ORGANIZATION_ID'):
        return
    base = _local_orgo_origin(os.environ.get('ORGO_BASE_URL', 'http://127.0.0.1:4303'))
    deadline = time.monotonic() + max(1.0, timeout_seconds)
    last_error = 'Orgo not ready'
    with httpx.Client(timeout=2.0, follow_redirects=False, trust_env=False) as client:
        while time.monotonic() < deadline:
            try:
                response = client.post(base + '/api/v3/auth/local-auto-login')
                if 200 <= response.status_code < 300:
                    body = response.json()
                    data = body.get('data') if isinstance(body, dict) else None
                    context = data.get('context') if isinstance(data, dict) else None
                    token = response.cookies.get('orgo_session') or client.cookies.get('orgo_session')
                    organization = context.get('organizationId') if isinstance(context, dict) else None
                    if token and organization:
                        os.environ['ORGO_KOR_TOKEN'] = token
                        os.environ['ORGO_ORGANIZATION_ID'] = str(organization)
                        return
                    last_error = 'Orgo local login did not return session identity'
                else:
                    last_error = f'Orgo local login HTTP {response.status_code}'
            except Exception as exc:
                last_error = str(exc)
            time.sleep(1.0)
    raise RuntimeError(f'Unable to bind Kor to local Orgo: {last_error}')


def _orgo_identity_ready(binding) -> bool:
    token = getattr(binding, 'token', None)
    organization = getattr(binding, 'organization', None)
    base_url = getattr(binding, 'base_url', None)
    if not getattr(binding, 'ready', False) or not all(
        isinstance(value, str) and value for value in (base_url, token, organization)
    ):
        return False
    try:
        origin = _local_orgo_origin(base_url)
        response = httpx.get(
            origin + '/api/v3/auth/me',
            headers={'Authorization': f'Bearer {token}', 'X-Organization-ID': organization},
            timeout=2.0,
            follow_redirects=False,
            trust_env=False,
        )
        if response.status_code != 200:
            return False
        body = response.json()
    except (RuntimeError, ValueError, httpx.HTTPError):
        return False
    context = body.get('data') if isinstance(body, dict) and body.get('ok') is True else None
    return isinstance(context, dict) and context.get('organizationId') == organization


def add_local_orgo_health(app) -> None:
    @app.get('/health/orgo', tags=['Operations'], include_in_schema=False)
    def orgo_health():
        ready = _orgo_identity_ready(app.state.binding)
        return JSONResponse(
            {'status': 'ready' if ready else 'unavailable', 'orgo_ready': ready},
            status_code=200 if ready else 503,
        )


def configure(runtime_dir: Path) -> None:
    ensure_local_credentials(runtime_dir)
    os.environ.setdefault('KOR_AUTH_FILE', str((runtime_dir / 'auth.json').resolve()))
    os.environ.setdefault('KOR_ENCRYPTION_KEY_FILE', str((runtime_dir / 'data.key').resolve()))
    os.environ.setdefault('KOR_DATABASE', str((runtime_dir / 'kor.sqlite3').resolve()))


def worker_loop(app) -> None:
    while True:
        try:
            did_work = app.state.worker.once()
        except Exception:
            time.sleep(1.0)
            continue
        if not did_work:
            time.sleep(0.5)


def main() -> int:
    parser = argparse.ArgumentParser(prog='kor-koali-service')
    parser.add_argument('--runtime-dir', default='.koali-runtime')
    parser.add_argument('--host', default='127.0.0.1')
    parser.add_argument('--port', type=int, default=8305)
    args = parser.parse_args()
    _require_local_listener(args.host)
    runtime_dir = Path(args.runtime_dir).resolve()
    configure(runtime_dir)
    lock = os.environ.get('KOR_IK_LOCK')
    if lock and not Path(lock).is_absolute():
        os.environ['KOR_IK_LOCK'] = str(Path(lock).resolve())
    bind_local_orgo(float(os.environ.get('KOALI_KOR_ORGO_BIND_TIMEOUT', '120')))
    from kor_service.app import create_app
    app = create_app()
    add_local_orgo_health(app)
    threading.Thread(target=worker_loop, args=(app,), name='kor-koali-worker', daemon=True).start()
    import uvicorn
    uvicorn.run(app, host=args.host, port=args.port, access_log=False)
    return 0


if __name__ == '__main__':
    raise SystemExit(main())
