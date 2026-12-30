# Security Protocol Profile

## Objectives

Kor protects human projections, device identity, local transport and high-value field actions while preserving IK's distinction between identity, authentication, trust, authority, admission and ownership.

## Canonical authority rule

Kor signatures, TLS sessions, email authentication and relay handshakes establish only the claims they actually prove. Consequential cross-system authority is evaluated by the receiver under the relevant IK Profile/domain policy.

## Algorithms

Use current platform/organization cryptographic policy with explicit algorithm/version identifiers. The default Kor compact-object profile may use canonical CBOR/COSE with ES256 where interoperability/policy approves it; deployments may use stronger/alternate approved suites via versioned capability negotiation.

Algorithms are not inferred from untrusted payload content without an allowlist.

## Device keys

Device private keys are generated/stored using Android Keystore where available. Registration binds public key material to a Kor device/subject security record. Device possession does not automatically grant owner-domain authority.

## Korio projection integrity

A projection MAY be signed/digested to bind:

- `projection_id`;
- referenced IK interaction `id`/Profile;
- human rendering digest;
- audience/context;
- projection version;
- expiry if applicable.

Projection signature verification proves projection integrity/origin according to the signing profile. It does not replace validation of the underlying IK interaction or receiver-local authorization.

## Portable IK records

When email/relay packages carry a canonical IK envelope, it is validated under IK schema/Profile/security policy independently of the surrounding Korio package.

## Local relay handshake

Relay sessions provide authenticated encrypted transport, freshness and replay resistance. Session identity is scoped to relay transport. Participant role/organization authorization requires separate claims/policy.

## Replay defense

Layers are distinct:

- transport replay → session nonce/sequence/delivery dedupe;
- repeated IK command → IK `idempotency_key` + request fingerprint semantics where required;
- QR copy/reuse → owner/domain nonce/redeem/expiry policy;
- signed projection replay → projection expiry/audience + underlying action Profile validation.

## Email

TLS/DKIM/SPF/DMARC/ARC/S-MIME/OpenPGP observations are preserved as transport/source evidence according to the mail boundary. They do not automatically establish operational authority.

## Trust bundles

Offline verification bundles include explicit version, issuer/key material, policy and freshness/revocation metadata. Stale/unknown online state results in reduced assurance such as `VALID_OFFLINE_UNCONFIRMED`, not online-valid language.

## Fail closed

Consequential actions fail closed on required:

- unsupported IK/Profile version;
- invalid schema;
- unknown/untrusted signer or authority kind;
- invalid/expired scope;
- artifact integrity failure;
- idempotency conflict;
- unverifiable holder binding where mandatory;
- mandatory policy unavailable.

A read-only human projection may still display safe information with clear degraded-state labeling when policy permits.
