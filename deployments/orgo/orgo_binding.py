"""Pinned Kor -> Orgo deployment binding for orgo.work.status.submit/1.1.0.

The destination is deployment configuration, never envelope-controlled. The binding
validates canonical IK + the Orgo-owned profile, then delivers to Orgo's fixed IK
endpoint and only trusts canonical IK Receipts returned by that owner.
"""
from __future__ import annotations

import hashlib
import json
import math
import os
from pathlib import Path
from urllib.parse import urlparse

import httpx
from jsonschema import Draft202012Validator, FormatChecker, RefResolver

from kor_service.common import Problem
from kor_service.ik import Observation, ValidatedInteraction

ROOT = Path(__file__).resolve().parent
SEMANTIC_FIELDS = (
    'class', 'profile', 'source', 'target', 'subject', 'operation', 'authority',
    'data_schema', 'data', 'governance', 'artifact_refs', 'evidence',
)
MAX_IJSON_INTEGER = 9007199254740991
PROFILE_KEY = 'orgo.work.status.submit/1.1.0'


def _validate_string(value: str) -> None:
    if any(0xD800 <= ord(ch) <= 0xDFFF for ch in value):
        raise Problem(422, 'ik_invalid_ijson', 'Lone surrogate is not valid I-JSON')


def _string(value: str) -> str:
    _validate_string(value)
    return json.dumps(value, ensure_ascii=False, separators=(',', ':'))


def _number(value: int | float) -> str:
    if isinstance(value, bool):
        raise Problem(422, 'ik_invalid_ijson', 'Boolean is not a JSON number')
    if isinstance(value, int):
        if abs(value) > MAX_IJSON_INTEGER:
            raise Problem(422, 'ik_invalid_ijson', 'Integer is outside the interoperable I-JSON range')
        return str(value)
    if not math.isfinite(value):
        raise Problem(422, 'ik_invalid_ijson', 'Non-finite number is not valid I-JSON')
    if value == 0.0:
        return '0'
    negative = value < 0
    number = -value if negative else value
    raw = repr(number).lower()
    if 'e' in raw:
        mantissa, exponent_text = raw.split('e', 1)
        exponent = int(exponent_text)
    else:
        mantissa, exponent = raw, 0
    if '.' in mantissa:
        before, after = mantissa.split('.', 1)
        digits = before + after
        decimal_pos = len(before) + exponent
    else:
        digits = mantissa
        decimal_pos = len(mantissa) + exponent
    while len(digits) > 1 and digits[0] == '0':
        digits = digits[1:]
        decimal_pos -= 1
    while len(digits) > 1 and digits[-1] == '0':
        digits = digits[:-1]
    scientific_exponent = decimal_pos - 1
    if 1e-6 <= number < 1e21:
        if decimal_pos <= 0:
            rendered = '0.' + ('0' * (-decimal_pos)) + digits
        elif decimal_pos >= len(digits):
            rendered = digits + ('0' * (decimal_pos - len(digits)))
        else:
            rendered = digits[:decimal_pos] + '.' + digits[decimal_pos:]
    else:
        rendered_mantissa = digits if len(digits) == 1 else digits[0] + '.' + digits[1:]
        rendered = f"{rendered_mantissa}e{'+' if scientific_exponent >= 0 else ''}{scientific_exponent}"
    return '-' + rendered if negative else rendered


def _canonicalize(value) -> str:
    if value is None:
        return 'null'
    if value is True:
        return 'true'
    if value is False:
        return 'false'
    if isinstance(value, str):
        return _string(value)
    if isinstance(value, (int, float)) and not isinstance(value, bool):
        return _number(value)
    if isinstance(value, list):
        return '[' + ','.join(_canonicalize(item) for item in value) + ']'
    if isinstance(value, dict):
        if not all(isinstance(key, str) for key in value):
            raise Problem(422, 'ik_invalid_ijson', 'JSON object keys must be strings')
        keys = sorted(value, key=lambda key: key.encode('utf-16-be'))
        return '{' + ','.join(_string(key) + ':' + _canonicalize(value[key]) for key in keys) + '}'
    raise Problem(422, 'ik_invalid_ijson', f'Unsupported JSON value type: {type(value).__name__}')


def _fingerprint(envelope: dict) -> str:
    semantic = {key: envelope[key] for key in SEMANTIC_FIELDS if key in envelope}
    return 'sha256:' + hashlib.sha256(_canonicalize(semantic).encode('utf-8')).hexdigest()


class OrgoBinding:
    ready = True

    def __init__(self, conf: dict):
        self.conf = conf
        base = os.getenv('ORGO_BASE_URL', '').strip().rstrip('/')
        token = os.getenv('ORGO_KOR_TOKEN', '').strip()
        organization = os.getenv('ORGO_ORGANIZATION_ID', '').strip()
        if not base or not token or not organization:
            raise ValueError('ORGO_BASE_URL, ORGO_KOR_TOKEN and ORGO_ORGANIZATION_ID are required')
        parsed = urlparse(base)
        local = parsed.hostname in {'127.0.0.1', 'localhost', 'host.docker.internal'}
        allow_http = os.getenv('KOR_ALLOW_INSECURE_LOCAL_ORGO', '').lower() == 'true'
        if parsed.scheme != 'https' and not (parsed.scheme == 'http' and local and allow_http):
            raise ValueError('Orgo binding requires HTTPS except explicit local qualification')
        self.base_url = base
        self.interactions_url = base + '/api/v3/ik/interactions'
        self.token = token
        self.organization = organization
        self.timeout = float(os.getenv('ORGO_KOR_TIMEOUT_SECONDS', '10'))
        self._schemas = self._load_schemas(conf)
        self._profile, self._payload_validator = self._load_profile(conf)

    def _load_schemas(self, conf: dict):
        store = {}
        for relative in conf.get('files', {}):
            if not relative.endswith('.schema.json'):
                continue
            path = (ROOT / relative).resolve()
            schema = json.loads(path.read_text(encoding='utf-8'))
            store[path.as_uri()] = schema
            store[path.name] = schema
            if isinstance(schema.get('$id'), str):
                store[schema['$id']] = schema
        result = {}
        for name, relative in conf['canonical_schemas'].items():
            path = (ROOT / relative).resolve()
            schema = json.loads(path.read_text(encoding='utf-8'))
            resolver = RefResolver(base_uri=path.as_uri(), referrer=schema, store=store)
            result[name] = Draft202012Validator(schema, resolver=resolver, format_checker=FormatChecker())
        return result

    def _load_profile(self, conf: dict):
        contract = (conf.get('profile_contracts') or {}).get(PROFILE_KEY)
        if not contract:
            raise ValueError(f'Missing pinned owner profile: {PROFILE_KEY}')
        descriptor = json.loads((ROOT / contract['descriptor']).read_text(encoding='utf-8'))
        payload = json.loads((ROOT / contract['payload']).read_text(encoding='utf-8'))
        self._schema_errors(self._schemas['profile'], descriptor, 'ik_profile_descriptor_invalid')
        return descriptor, Draft202012Validator(payload, format_checker=FormatChecker())

    @staticmethod
    def _schema_errors(validator, value, code='ik_schema_validation_failed'):
        errors = sorted(validator.iter_errors(value), key=lambda e: list(e.absolute_path))
        if errors:
            first = errors[0]
            path = '.'.join(str(p) for p in first.absolute_path) or '$'
            raise Problem(422, code, f'{path}: {first.message}')

    def validate(self, envelope: dict, principal) -> ValidatedInteraction:
        self._schema_errors(self._schemas['envelope'], envelope)
        profile = envelope.get('profile') or {}
        if profile.get('id') != self._profile['id'] or profile.get('version') != self._profile['version']:
            raise Problem(422, 'ik_unknown_profile', f'{PROFILE_KEY} required')
        if envelope.get('class') != self._profile['class']:
            raise Problem(422, 'ik_invalid_envelope', 'Class does not match owner profile')
        if envelope.get('source', {}).get('system') != 'kor':
            raise Problem(403, 'ik_unauthorized', 'Kor source required')
        target = envelope.get('target') or {}
        if target.get('system') != 'orgo' or target.get('organization') != self.organization:
            raise Problem(404, 'ik_target_not_found', 'Configured Orgo organization target required')
        if envelope.get('subject', {}).get('type') != 'task':
            raise Problem(422, 'ik_invalid_envelope', 'Task subject required')
        key = envelope.get('idempotency_key')
        if not isinstance(key, str) or not key:
            raise Problem(422, 'ik_invalid_envelope', 'idempotency_key is required')
        authority = envelope.get('authority') or {}
        if authority.get('kind') != 'kor-user-action':
            raise Problem(403, 'ik_unauthorized', 'kor-user-action authority required')
        context = authority.get('context') or {}
        if context.get('subject_ref') != principal.subject:
            raise Problem(403, 'ik_unauthorized', 'Authority subject must match authenticated Kor subject')
        data = envelope.get('data', {})
        self._schema_errors(self._payload_validator, data, 'ik_profile_payload_invalid')
        if data.get('work_ref') != envelope['subject']['id']:
            raise Problem(422, 'ik_invalid_envelope', 'data.work_ref must equal subject.id')
        scope = f"orgo:{self.organization}:task:{envelope['subject']['id']}:{PROFILE_KEY}"
        return ValidatedInteraction(
            envelope['id'], self._profile['id'], self._profile['version'], scope, key, _fingerprint(envelope)
        )

    def _headers(self, envelope: dict):
        headers = {
            'Authorization': 'Bearer ' + self.token,
            'Content-Type': 'application/json',
            'Idempotency-Key': envelope['idempotency_key'],
        }
        if envelope.get('correlation_id'):
            headers['X-Correlation-ID'] = envelope['correlation_id']
        return headers

    def deliver(self, envelope: dict, principal) -> Observation:
        self.validate(envelope, principal)
        try:
            response = httpx.post(
                self.interactions_url,
                headers=self._headers(envelope),
                json=envelope,
                timeout=self.timeout,
            )
        except httpx.HTTPError as exc:
            raise Problem(503, 'orgo_unavailable', 'Orgo interaction endpoint unavailable') from exc
        try:
            body = response.json()
        except ValueError as exc:
            raise Problem(502, 'orgo_invalid_response', 'Orgo returned non-JSON response') from exc
        if response.status_code >= 400 or not isinstance(body, dict) or body.get('ok') is not True:
            error = body.get('error') if isinstance(body, dict) else None
            remote_code = error.get('code') if isinstance(error, dict) else None
            detail = error.get('message') if isinstance(error, dict) else None
            status = response.status_code if 400 <= response.status_code < 500 else 503
            raise Problem(status, str(remote_code or 'orgo_delivery_failed').lower(), detail or 'Orgo rejected the interaction')
        receipt = body.get('data')
        self._schema_errors(self._schemas['receipt'], receipt, 'ik_receipt_invalid')
        if receipt.get('interaction_id') != envelope['id']:
            raise Problem(502, 'ik_receipt_invalid', 'Receipt interaction_id mismatch')
        status = receipt.get('status')
        admission = 'accepted' if status in {'accepted', 'succeeded', 'failed'} else status if status in {'rejected', 'blocked'} else 'unknown'
        outcome = status if status in {'succeeded', 'failed'} else 'unknown'
        data = receipt.get('data') if isinstance(receipt.get('data'), dict) else {}
        revision = data.get('task_revision', 0)
        if not isinstance(revision, int) or revision < 0:
            revision = 0
        return Observation(
            interaction_id=envelope['id'],
            admission=admission,
            outcome=outcome,
            receipt=receipt,
            owner_state_ref=receipt.get('external_reference'),
            owner_revision=revision,
        )

    def reconcile(self, envelope: dict, principal):
        # This admitted profile completes synchronously in Orgo. No separate owner
        # status endpoint is assumed or invented by the binding.
        self.validate(envelope, principal)
        return None

    def build_owner_action(self, *args):
        raise Problem(503, 'owner_action_binding_unavailable', 'This deployment binding accepts canonical work-status interactions only')

    def verify_mandate(self, *args):
        raise Problem(503, 'owner_verifier_unavailable', 'No mandate verifier is supplied by this deployment binding')


def create_binding(conf: dict):
    return OrgoBinding(conf)
