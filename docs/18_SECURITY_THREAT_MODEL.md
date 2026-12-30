# Security and Threat Model

**Status:** normative target.

## Security objectives

Protect:

1. Orgo authorization and tenant separation;
2. mandate authenticity, scope and non-replay properties;
3. sensitive offline data on lost/stolen devices;
4. user location and vulnerable-person information;
5. integrity of task/evidence synchronization;
6. notification/call channels from spoofing and abuse;
7. audit provenance without creating a surveillance system.

## Trust boundaries

```text
Android app ↔ Android OS/Keystore
Android app ↔ Kor Service
Kor Service ↔ Orgo
Kor Service ↔ EkoH/Konnaxion
Kor Service ↔ SemantiK Architect
Kor Service ↔ push/voice/email providers
Verifier app/web ↔ Kor Service
Kor Service/Orgo ↔ Kristal references
```

Every crossing has authentication, authorization, validation and bounded payload requirements.

## Major threats and controls

### QR forgery

**Threat:** attacker invents or edits a mandate.  
**Controls:** COSE signature; trusted issuer keys; canonical claims; no “valid” UI before crypto verification.

### QR screenshot/copy replay

**Threat:** valid QR copied and reused.  
**Controls:** short expiry; holder binding; single-use online redeem for high-value action; bounded use count; verifier receipts; risk-based online requirement.

### Revoked credential used offline

**Threat:** offline verifier has stale revocation data.  
**Controls:** explicit `VALID_OFFLINE_UNCONFIRMED`; max revocation-snapshot age; high-value scopes require online; short expiry.

### Stolen phone

**Threat:** cached tasks/mandates/evidence exposed.  
**Controls:** device lock expectation; app re-auth/biometric for sensitive surfaces; Keystore-protected encryption; local retention limits; device revocation; short mandate expiry; optional screenshot restriction for restricted screens.

### Cross-tenant cache leak

**Threat:** user switches organizations/accounts and sees another tenant's data.  
**Controls:** hard account+organization partitioning; separate DB/encryption context where feasible; purge/lock on logout; tests for account switching.

### Token theft

**Threat:** auth token extracted from queue/log/backup.  
**Controls:** tokens never embedded in commands; secure credential store; redact logs; Android backup policy reviewed; short-lived access tokens and revocation.

### Push spoofing / sensitive push leakage

**Threat:** fake or lock-screen notification reveals private content.  
**Controls:** push contains opaque event/object IDs; app fetches authorized state; notification preview privacy setting; provider authentication.

### Location abuse

**Threat:** tracking beyond a task or by unauthorized viewers.  
**Controls:** user-started session; visible foreground notification; viewer ACL; short retention; no permanent background-location permission by design; audit reads if required; no advertising/analytics use.

### Malicious email/attachment

**Threat:** HTML/script/malware or parser abuse.  
**Controls:** bounded MIME parsing; no trusted HTML rendering; file size/count limits; untrusted attachment handling; server malware scanning when available; content hashes.

### Offline pending-interaction replay/tamper

**Threat:** a queued IK interaction is altered, duplicated or replayed.  
**Controls:** encrypted queue; stable IK `id`; stable required `idempotency_key`; IK request fingerprint/conformance checks; origin authentication where required; owner authorization/revision checks; IK receipts and reconciliation.

### Compromised/rooted/emulated device

**Threat:** app instrumentation/key misuse.  
**Controls:** Android Keystore; app integrity checks for selected high-value actions; Play Integrity as risk signal; server-side authorization; do not rely on root detection as sole control.

### Malicious verifier

**Threat:** verifier harvests credentials or claims fake scans.  
**Controls:** minimum disclosure; credential expiry; verifier authentication for redeem; device/verifier signatures for higher-grade receipts; rate limits; privacy-preserving receipt fields.

### Server/provider outage

**Threat:** no online authorization/revocation/push.  
**Controls:** bounded offline packages and trust cache; explicit degraded state; alternate channels; no false success.


### Malicious Kor Relay / fake hotspot

**Threat:** an attacker hosts a network that looks like the intended field relay, modifies Korios, harvests credentials or invents assignments.  
**Controls:** join-QR session fingerprint; authenticated local handshake; integrity protection for portable IK records and Korio projections; selective credential disclosure; relay cannot broaden audience; relay host has no implicit business authority; authoritative effects are admitted only under the relevant IK Profile/owner policy.

### Local relay flooding / storage exhaustion

**Threat:** participant floods the relay with large or repeated Korios/blobs.  
**Controls:** authenticated sessions, per-session/per-device rate limits, maximum frame/blob size, bounded cache, quotas, content digest deduplication, coordinator kick/ban where authorized.

### Korio projection spoofing / authority confusion

**Threat:** an attacker fabricates a Korio-looking alert, role assignment or mandate presentation, or a UI mistakenly treats projection integrity as domain authority.  
**Controls:** bind each consequential projection to its IK interaction reference; verify portable IK material under its Profile/authority contract; treat Korio projection signatures only as projection/integrity evidence; authenticate transport as applicable; UI distinguishes self-asserted contributions, pending interactions, admitted instructions and owner-confirmed outcomes.

### Offline authority escalation

**Threat:** a disconnected participant uses network isolation to claim permissions they do not have.  
**Controls:** only authority material recognized by the applicable IK Profile/domain policy may authorize a privileged action; cached delegation/capability material is scope- and time-bounded; local UI labels verification freshness; relay membership never grants authority; unknown, expired or unsupported authority fails closed; later reconciliation never retroactively converts an unauthorized local action into an authorized one.


### Canonical-ID confusion

**Threat:** a transport `Message-ID`, relay delivery ID or Korio `projection_id` is mistaken for the canonical interaction identity.  
**Controls:** IK `id` is the sole canonical cross-system interaction identifier; transport/projection IDs remain namespaced local identities; logs, deep links and receipts carry both only with explicit field names.

### Receipt/status confusion

**Threat:** transport delivery, IK acceptance or a Kor-local render state is displayed as final business success.  
**Controls:** status taxonomy separates delivery, IK admission/acceptance, final IK receipt and owner-domain outcome; UI copy never maps `delivered`, `accepted` or `rendered` to an Orgo assignment or completed work unless the owner-confirmed result says so.

### Unsupported or downgraded Profile

**Threat:** a peer substitutes a weaker/older Profile contract, omits required authority/idempotency, or coerces Kor into a legacy interpretation.  
**Controls:** pin supported Profile IDs/versions; validate descriptor and payload schema; fail closed on unsupported authority requirements; legacy 0.3 objects enter only through explicit migration adapters and never silently become current interactions.

### Attention-class escalation/spoofing

**Threat:** untrusted presentation text, a local heuristic or a low-trust publisher marks optional content as critical/required to force interruption.  
**Controls:** attention class/interruption eligibility come only from the authorized owner projection/policy; Kor never infers criticality from words/color/clicks; publisher authorization and tenant/subject scope are validated; local signals can only order within safe classes.

### Dismissal bypass of required work

**Threat:** a local “hide” state suppresses a required/critical obligation.  
**Controls:** explicit owner dismissal policy; non-dismissible classes ignore/reject local dismiss; snooze is bounded/policy-driven; acknowledgement is a consequential owner/IK action; newer revisions invalidate prior dismissal unless policy explicitly preserves it.

### Stale-data action

**Threat:** cached instructions/maps/status are used after their operational validity window.  
**Controls:** owner revision/freshness policy, visible stale/expired state, action gating/revalidation for sensitive operations, clock-skew handling, no equation of cache presence with currentness.

### Adaptive-block downgrade

**Threat:** a client ignores an unsupported critical block and still enables the action.  
**Controls:** explicit safe fallback, supported-block negotiation where needed, fail closed for consequential paths when required meaning cannot be rendered.

### Capability/permission confusion

**Threat:** denied/unavailable camera, microphone or location capability is mistaken for completed evidence or silently replaced with lower assurance.  
**Controls:** required/preferred/optional capability policy; owner-defined fallback only; local capture/upload/admission/owner attachment states remain distinct.

### Cross-World disclosure

**Threat:** global attention reveals sensitive detail from another World/tenant.  
**Controls:** cross-World interruption is explicitly owner-policy-gated, minimal, privacy-safe and subject-scoped; tapping switches World and revalidates authorization before detail/action.

## Cryptographic requirements

- TLS 1.3 is preferred for Kor cloud/local secure channels; approved TLS 1.2 compatibility may be retained where required by platform/server policy.
- Do not invent ciphers/protocols.
- Private device keys are generated non-exportable in Android Keystore.
- Issuer signing keys live in server-side KMS/HSM-capable infrastructure, not application source or mobile app.
- Key IDs and validity intervals are versioned.
- Rotation keeps old verification keys until all valid credentials signed by them expire/revoke.
- Signed payloads use deterministic/canonical representation covered by test vectors.
- Hashes use SHA-256 or stronger approved equivalent.

## Play Integrity

Play Integrity may be requested at high-value online boundaries and bound to the request/action digest. It can help detect tampered app binaries or risky environments, but it is supplemental and must degrade according to policy if unavailable.

## Logging rules

Never log:

- access/refresh tokens;
- full QR credential payload by default;
- exact live location at info level;
- full email bodies/attachments;
- EkoH protected source details;
- vulnerable-person details.

Use stable opaque IDs and IK correlation IDs.

## Abuse controls

- rate limit verification/redeem endpoints;
- per-device and per-subject anomaly detection for rapid repeated redeems;
- provider-webhook signature verification;
- idempotency keys on all external side effects;
- lockout/throttling that avoids turning emergency access into an easy denial-of-service vector;
- admin tooling for issuer/device/mandate revocation.

## Security review gates

Production release requires:

- mobile static/dependency scan;
- API authz/tenant tests;
- QR crypto test vectors and independent review;
- lost-device/local-storage review;
- provider webhook verification tests;
- location privacy review;
- Data Safety SDK inventory;
- penetration test for public verifier/redeem endpoints before high-value use.

## Email-specific threats

| Threat | Required control |
| --- | --- |
| spoofed From/display name | trusted boundary SPF/DKIM/DMARC evidence + explicit identity policy; never trust display name alone |
| forged `Authentication-Results` | allowlist trusted `authserv-id` / ingress boundary |
| malicious MIME nesting/zip bomb | depth/size/decompression limits |
| tracking pixel / external resource | no automatic remote fetch during ingestion/rendering |
| HTML/script abuse | sanitize or prefer Markdown/plain; no active content execution |
| URL scanner triggers action | GET/deep link is navigation only; explicit authenticated mutation required |
| quoted text parsed as new ACCEPT | reply parser isolates new content and thread; ambiguous commands require confirmation |
| priority header abuse | treat as presentation hint only; canonical priority comes from policy/authority |
| attachment/source confusion | per-part digest/provenance and explicit content identity |
