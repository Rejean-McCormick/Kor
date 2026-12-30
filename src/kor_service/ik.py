import importlib.util
import json
from dataclasses import dataclass
from typing import Protocol
from .auth import Principal
from .common import Problem, digest

@dataclass(frozen=True)
class ValidatedInteraction:
    id: str
    profile_id: str
    profile_version: str
    idempotency_scope: str
    idempotency_key: str
    fingerprint: str

@dataclass(frozen=True)
class Observation:
    interaction_id: str
    admission: str = 'unknown'
    outcome: str = 'unknown'
    receipt: dict | None = None
    owner_state_ref: str | None = None
    owner_revision: int = 0

class IKBinding(Protocol):
    """Trusted adapter against supplied canonical IK/owner SDKs.

    validate checks full schema/Profile, current principal eligibility, source and
    authority syntax, artifact refs and permitted routing. Fingerprint/scope/key
    come from canonical IK. Receiver independently admits locally. deliver and
    reconcile accept only authenticated canonical owner observations; never use
    an endpoint chosen from an untrusted envelope. build_owner_action, when
    supported, resolves an action already declared by a current owner surface into
    a complete canonical interaction. No raw client status is trusted.
    """
    def validate(self, envelope: dict, principal: Principal) -> ValidatedInteraction: ...
    def deliver(self, envelope: dict, principal: Principal) -> Observation | None: ...
    def reconcile(self, envelope: dict, principal: Principal) -> Observation | None: ...
    def build_owner_action(self, surface: dict, action_ref: str, input_value: dict | None, principal: Principal) -> dict: ...
    def verify_mandate(self, presentation: dict, check: dict, principal: Principal) -> dict: ...

class UnavailableBinding:
    ready = False
    def validate(self, *args): raise Problem(503, 'ik_binding_unavailable', 'Canonical IK schemas, registered owner profiles and adapter were not supplied')
    deliver = validate
    reconcile = validate

def load_binding(lock):
    if lock is None: return UnavailableBinding()
    conf = json.loads(lock.read_text()); root = lock.parent.resolve()
    if conf.get('specversion') != 'ik/1.1' or not conf.get('files') or not conf.get('owner_profiles'):
        raise ValueError('Immutable IK/owner lock required')
    for name, checksum in conf['files'].items():
        path = (root/name).resolve()
        if not path.is_relative_to(root) or digest(path.read_bytes()) != checksum: raise ValueError('IK dependency integrity mismatch: ' + name)
    canonical = conf.get('canonical_schemas', {})
    if set(canonical) != {'envelope','profile','receipt'} or any(name not in conf['files'] for name in canonical.values()): raise ValueError('Pinned canonical schemas required')
    if conf['adapter'] not in conf['files']: raise ValueError('Adapter must be pinned')
    spec = importlib.util.spec_from_file_location('kor_deployment_ik', root/conf['adapter'])
    if spec is None or spec.loader is None: raise ValueError('Invalid adapter')
    module = importlib.util.module_from_spec(spec); spec.loader.exec_module(module)
    binding = module.create_binding(conf)
    if not all(callable(getattr(binding, method, None)) for method in ['validate','deliver','reconcile']): raise ValueError('Incomplete binding')
    return binding
