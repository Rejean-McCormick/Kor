# Security Policy

See [`docs/18_SECURITY_THREAT_MODEL.md`](../../../docs/18_SECURITY_THREAT_MODEL.md) for the security architecture.

## Reporting

Production repository maintainers must publish a monitored private security contact before public release. Do not file public issues containing credentials, mandate payloads, live location, personal data or exploit details.

## High-risk areas

Changes to any of the following require security review:

- authentication/tenant context;
- Android secure storage/device keys;
- IK envelope/Profile binding, Korio projection integrity, audience/redaction and action mapping;
- Kor Relay discovery, join fingerprint, local protocol, quotas and reconciliation;
- QR mandate-presentation encoding/integrity and the underlying owner/IK authority verification or exercise path;
- location collection/retention;
- EkoH suitability policy;
- provider webhook authentication;
- offline synchronization/idempotency;
- privacy/Data Safety SDK inventory.


## Implementation 0.7.0

JWT keys and issuer/audience are pinned in trusted deployment configuration; no payload-controlled key URLs are fetched. Local opaque tokens are development-only. Production requires TLS termination, external rate limits, retention/backup policy and review.

The trusted IK binding must revalidate current principal eligibility at delivery time; stored scopes alone are insufficient. The receiver independently authorizes and admits. Sources remain quarantined and are not claimed malware-scanned or epistemically validated. Mandate authority is unavailable without the actual owner verifier. See IMPLEMENTATION.fr.md for limitations.


## Tandem / Koali local runtime safeguards (2026-10-19)

The `scripts/koali_service.py` launcher issues **local development** credentials.
It only listens on loopback and only accepts an exact local HTTP origin when
`KOALI_KOR_AUTO_BIND_ORGO` is enabled. It must not be used as an internet-facing
service or as the VPS identity provider. Production uses the ordinary Kor service
with verified JWT/OIDC credentials, and retains local Orgo authorization.

`.koali-runtime/` may contain a usable local bearer token and encryption key.
`.pytest_tmp/` may contain test credentials. Both are excluded from Git and
Docker build contexts. **Git ignore does not untrack previously committed files**,
and existing snapshot archives may contain copies. Audit distribution before
sharing any archive; rotate local tokens/keys if an untrusted party received one.
Do not remove live credentials automatically during a code-only update.
