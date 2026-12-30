import hashlib
import json
from datetime import datetime, timezone

class Problem(Exception):
    def __init__(self, status, code, detail):
        self.status, self.code, self.detail = status, code, detail
        super().__init__(detail)

def now():
    return datetime.now(timezone.utc).isoformat().replace('+00:00', 'Z')

def instant(value):
    try:
        result = datetime.fromisoformat(value.replace('Z', '+00:00'))
        if result.tzinfo is None: raise ValueError()
        return result
    except (ValueError, TypeError, AttributeError) as exc:
        raise Problem(422, 'invalid_timestamp', 'A timezone-qualified timestamp is required') from exc

def json_bytes(value):
    # Storage representation only, NOT the canonical IK fingerprint algorithm.
    return json.dumps(value, sort_keys=True, ensure_ascii=False, separators=(',', ':'), allow_nan=False).encode()

def digest(value):
    return hashlib.sha256(value).hexdigest()

def strict_json(raw):
    def pairs(items):
        result = {}
        for key, value in items:
            if key in result: raise ValueError('Duplicate key')
            result[key] = value
        return result
    def invalid(_): raise ValueError('Non-finite number')
    try:
        return json.loads(raw, object_pairs_hook=pairs, parse_constant=invalid)
    except (ValueError, UnicodeError, RecursionError) as exc:
        raise Problem(400, 'invalid_json', 'Malformed, duplicate-key or non-finite JSON') from exc
