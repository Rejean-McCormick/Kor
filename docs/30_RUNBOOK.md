# Operations Runbook

**Status:** target operational procedure.

## 1. Push outage

Symptoms: offer delivery attempts fail or FCM rejects broadly.

Actions:

1. confirm Kor Service/IK adapter/Orgo remain healthy;
2. inspect provider status and credential expiry;
3. stop retries from becoming a storm;
4. use configured email/SMS/voice channels only for users/policies that allow them;
5. preserve offers/deadlines — do not auto-accept or silently extend unless workflow policy does so;
6. communicate degraded push status in app/web surfaces when possible.

## 2. Orgo unavailable

1. Kor Service enters degraded read/cache mode;
2. stop claiming assignment/status commits;
3. retain complete pending IK interactions with stable `id`/required `idempotency_key` where policy permits;
4. keep offline verification available from cached trust material;
5. reconcile all ambiguous operations when Orgo returns.

## 3. QR issuer key compromise

1. disable affected issuer key immediately;
2. publish trust/revocation update;
3. revoke credentials signed by compromised key according to incident policy;
4. require online verification for affected scopes until clients update;
5. rotate signing key in KMS/HSM;
6. preserve old key metadata for forensic verification but not trust;
7. audit mandate issuance/redemption during exposure window.

## 4. Suspected QR replay abuse

1. rate-limit suspect mandate/verifier/device;
2. check the canonical owner state and applicable IK/Profile receipt/outcome;
3. revoke mandate if required;
4. preserve receipts/correlation IDs;
5. do not delete evidence needed for investigation;
6. notify authorized coordinator/security role.

## 5. Location session will not stop

1. client stop control must terminate foreground service locally;
2. Kor Service marks session stopped/revoked even if device callback is delayed;
3. reject new samples after stop boundary except bounded in-flight samples according to policy;
4. alert operator if a session exceeds maximum duration;
5. investigate app version/device-specific behavior.

## 6. Lost device

1. revoke DeviceRegistration;
2. revoke/rotate affected session credentials;
3. revoke active holder-bound mandates when warranted;
4. invalidate push token;
5. next-online wipe/lock is best effort only;
6. review sensitive local package expiry/retention exposure.

## 7. EkoH unavailable

Follow qualification policy:

- mandatory EkoH-dependent gate: fail closed or authorized human override;
- advisory EkoH signal: continue with explicit degraded/human decision;
- never substitute stale unrelated-domain signals.

## 8. SemantiK Architect unavailable

Serve last approved rendered text if still valid, or canonical non-semantic instructions. Mark stale packages. Do not block basic Task execution solely because semantic enrichment is unavailable.

## 9. Suspected tenant leak

Treat as security incident:

1. disable affected endpoint/session path;
2. preserve audit logs;
3. identify organization/account/device boundaries;
4. rotate tokens/keys as necessary;
5. follow legal/privacy breach process;
6. add regression test before re-enable.

## 10. Play production rollback

Use staged rollout controls, halt rollout, and publish a fixed build rather than attempting to downgrade user data schema unsafely. Mobile DB migrations must support forward repair. Server must maintain API compatibility with the prior supported app version during rollback window.


## 11. Local Kor Relay abuse or impersonation

1. preserve session ID/fingerprint and relevant signed/digested Korio projections, IK records and receipts;
2. block/revoke malicious device/session credentials where online authority exists;
3. invalidate compromised join material;
4. inform affected participants to stop the local session and rejoin only through a trusted QR/fingerprint;
5. do not discard participant-origin evidence solely because the relay was malicious—revalidate origin signatures individually;
6. review whether any Profile/domain-recognized offline delegation or capability was exercised and reconcile/revoke under the owning policy; relay membership itself is never authority.

## 12. Korio routing leak / wrong audience

1. disable affected routing rule/endpoint;
2. identify IK interaction IDs, projection IDs, intended and actual audiences;
3. revoke retrievable content links and rotate keys where applicable;
4. preserve audit/receipt evidence;
5. follow privacy/security incident process;
6. add audience-isolation regression tests before re-enable.

## 13. Relay reconciliation backlog

1. prioritize small IK headers/receipts and Korio projection metadata before large artifacts/blobs;
2. enforce per-session quotas and fair scheduling;
3. use content digest deduplication;
4. surface backlog to users instead of claiming sync;
5. avoid retry storms with exponential backoff and jitter;
6. do not expire authoritative deadlines merely because upload is slow—server policy determines outcome.


## Email incident runbook

### Mail delivery degradation

1. confirm Kor app/direct delivery remains healthy;
2. inspect SMTP provider acceptance/failure metrics;
3. do not resend consequential offers blindly if duplicate delivery could confuse recipients;
4. preserve stable IK `id`, required `idempotency_key` and Kor `projection_id` across retry;
5. surface channel degradation in operator status;
6. use alternate channels according to user/policy preferences.

### Email parser/quarantine spike

1. stop semantic extraction for affected messages if parser safety is uncertain;
2. retain raw source/digest under quarantine policy;
3. inspect MIME depth/attachment patterns without executing active content;
4. deploy parser fix through release gate;
5. replay only idempotently and with original provenance.

### Authentication-result anomaly

If trusted-boundary `authserv-id` configuration changes unexpectedly, fail closed for decisions that depended on email authentication until boundary/configuration is revalidated.

## 14. IK/Profile conformance incident

Symptoms include unsupported `specversion`, Profile-schema mismatch, authority requirement mismatch, repeated fingerprint conflict, or a service interpreting a delivery receipt as business success.

1. stop the affected interaction path from producing new consequential effects;
2. preserve canonical IK `id`, Profile/version, request fingerprint, receipts and owner outcome evidence;
3. do not rewrite the record into a Kor-local command/envelope to bypass validation;
4. compare against the pinned IK contract/TCK and Profile descriptor;
5. isolate whether the fault is projection, adapter, receiver admission or owner-domain processing;
6. replay only when IK idempotency/reconciliation rules permit it;
7. add a cross-transport and status-taxonomy regression test before re-enable.
