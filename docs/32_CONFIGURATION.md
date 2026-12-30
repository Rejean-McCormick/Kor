# Configuration and Environments

This document defines the configuration contract for the target implementation. Secrets MUST NOT be committed to the repository.

## Environment classes

| Environment | Purpose | Production data allowed | External delivery |
|---|---|---:|---|
| `local` | developer workstation/emulator | no | fake/sandbox only |
| `dev` | shared integration | synthetic only | sandbox providers |
| `staging` | release candidate validation | minimized test accounts | sandbox or isolated production-like providers |
| `prod` | live service | yes, per policy | production providers |

Production and non-production trust roots, QR signing keys, OAuth clients, push credentials and databases MUST be isolated.

## Android configuration

The Android client SHOULD use build variants or generated runtime configuration for non-secret values such as:

- Kor Service base URL;
- OAuth/OIDC issuer and client ID;
- deep-link/app-link domains;
- privacy-policy and support links;
- feature flags that are safe to expose;
- telemetry environment name;
- QR trust-root identifiers and key-set endpoint;
- maximum local retention windows.

Client binaries MUST NOT contain server private keys, provider secrets, database credentials, reusable service credentials or hidden administrative tokens.

## Kor Service configuration

The Kor Service SHOULD support environment variables or an equivalent secret/configuration provider. Canonical names below are illustrative and become normative only when implementation lands.

```text
KOR_PUBLIC_BASE_URL
ORGO_BASE_URL
ORGO_SERVICE_AUDIENCE
OIDC_ISSUER
OIDC_AUDIENCE
OIDC_JWKS_URI
DATABASE_URL
REDIS_URL                       # optional; queues/cache/rate limiting
FCM_PROJECT_ID
FCM_CREDENTIAL_REF              # reference, never raw credential in git
MANDATE_ACTIVE_KID
MANDATE_SIGNING_KEY_REF         # HSM/KMS/secret-manager reference
MANDATE_JWKS_PUBLIC_URL
VOICE_PROVIDER
VOICE_PROVIDER_CREDENTIAL_REF
LOCATION_DEFAULT_TTL_SECONDS
EVIDENCE_DEFAULT_TTL_SECONDS
MAX_EMAIL_BYTES
KORIO_MAX_INLINE_BYTES
KORIO_MAX_TTL_SECONDS
KORIO_DEFAULT_RETENTION_CLASS
KOR_IK_SPECVERSION=ik/1.1
KOR_IK_PROFILE_CATALOG_REF
KOR_KORIO_PROJECTION_VERSION=korio/2.0
RELAY_MAX_PARTICIPANTS
RELAY_MAX_CACHE_BYTES
RELAY_MAX_SESSION_SECONDS
RELAY_PROTOCOL_MIN_VERSION
SEMANTIK_BASE_URL
EKOH_BASE_URL
KRISTAL_BASE_URL                # only if an explicit integration is enabled
```


## Interaction Kernel binding

Kor configuration MUST pin the IK wire contract and supported Profile versions. Configuration does not redefine IK semantics.

```text
KOR_IK_SPECVERSION=ik/1.1
KOR_IK_PROFILE_CATALOG_REF        # immutable/pinned catalog or lock reference
KOR_IK_PROFILE_COMPATIBILITY     # explicit supported profile/version set
KOR_KORIO_PROJECTION_VERSION=korio/2.0
KOR_RELAY_PROTOCOL=kor-relay/2
```

The runtime MUST fail closed for an unsupported `specversion`, Profile version or authority requirement rather than reinterpret it as a Kor-local equivalent. Profile descriptors in `profiles/` are Kor integration contracts; an established owner Profile with the same purpose takes precedence.

Transport and projection settings MAY tune rendering, retries, cache and delivery. They MUST NOT override IK identity, authority, admission, idempotency or owner-domain policy.

## Feature flags

Security-sensitive flags MUST default to the safer/off state and MUST NOT silently weaken authorization. Suggested flags:

```text
kor.korio.enabled
kor.relay.enabled
kor.dispatch.enabled
kor.email_import.enabled
kor.location_share.enabled
kor.voice_escalation.enabled
kor.qr.offline_verify.enabled
kor.qr.online_redeem.enabled
kor.semantic_packages.enabled
kor.play_integrity.enabled
```

A feature flag may disable a capability. It MUST NOT bypass a Gate, authorization check, signature validation, holder binding or audit requirement.

## Remote configuration

Remote configuration is suitable for presentation and operational tuning such as retry intervals, non-security notification copy, or feature rollout. It MUST NOT be the sole authority for:

- trusted signing keys;
- authorization policy;
- revocation state;
- cryptographic algorithms;
- identity assurance requirements;
- mandatory safety constraints.

## Secret rotation

Every production secret or signing key MUST have an owner, creation date, rotation procedure and revocation procedure. Mandate verification MUST support overlapping public keys by `kid` so active credentials survive a safe signing-key rotation.

## Clock assumptions

Offer deadlines and mandate validity use server-authoritative UTC timestamps. The client MAY display local time but MUST tolerate device-clock skew. Online validation uses server time; offline QR validation reports when local clock confidence is insufficient.

## Configuration validation

Kor Service startup MUST fail closed when required production configuration is missing or contradictory. The Android app MUST surface a clear unavailable/configuration state rather than falling back to an untrusted endpoint.


## Email / semantic configuration

Configuration families should include:

```text
KOR_EMAIL_ENABLED
KOR_EMAIL_DEFAULT_PROFILE           # minimal|compatible|rich
KOR_EMAIL_MAX_MESSAGE_BYTES
KOR_EMAIL_MAX_MIME_DEPTH
KOR_EMAIL_MAX_PARTS
KOR_EMAIL_TRUSTED_AUTHSERV_IDS
KOR_EMAIL_REMOTE_CONTENT_FETCH=false
KOR_MARKDOWN_PROFILE=korio-markdown/2
KOR_SEMANTIC_PACKAGE_MAX_BYTES
KOR_SEMANTIC_NEIGHBOR_BUDGET
KOR_SEMANTIC_PREFETCH_BUDGET
```

Exact environment variable names become normative only in implementation. Secrets/passwords/private keys are never committed to repository configuration.
