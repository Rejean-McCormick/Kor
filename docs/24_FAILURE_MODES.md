# Failure Modes and Degraded Behavior

## Rule

Degraded behavior preserves ownership and meaning. Kor may become less capable; it must not become more authoritative because a dependency failed.

| Failure | Required behavior |
|---|---|
| No Internet | cached authorized projections remain readable; complete IK interactions queue locally; no fake acceptance |
| IK/Profile version unsupported | read-only safe fallback where possible; consequential action disabled/fails closed |
| Target owner unavailable | queue/retry only when Profile/policy allows; show owner unavailable |
| IK interaction accepted but terminal outcome missing | show accepted/processing; reconcile; do not show succeeded |
| Idempotency conflict | stop automatic retry; show conflict/operator/user resolution path |
| Orgo revision/assignment conflict | refresh authoritative state; no last-write-wins in Kor |
| Artifact upload unavailable | keep local immutable draft/digest; do not claim owner received evidence |
| Local hotspot cannot start | explain OS/device limitation; keep offline queue/email alternatives |
| NSD fails | QR/manual local endpoint fallback with authenticated fingerprint |
| Relay host disappears | clients keep their own records; reconnect/retry without ID rewrite |
| Malicious relay modifies signed/digested package | integrity failure; reject/quarantine |
| Email machine part stripped | human Markdown remains complete; canonical interaction can resolve by ID when authorized |
| SMTP accepted, delivery unknown | remain transport-accepted; do not infer read/action |
| Malformed MIME | preserve/quarantine source; do not fabricate structure |
| Push unavailable/permission denied | app still works through sync/email/local channels |
| EkoH unavailable | follow policy: human decision/degraded qualification if allowed; never fabricate score |
| SemantiK unavailable | use approved cached/structured text; no critical meaning depends only on generated semantics |
| Trust/revocation service offline | use explicit offline assurance policy; never call stale state online-valid |
| QR redeem response lost | retry same logical IK command/idempotency; reconcile owner state |
| Location provider fails | stop/mark stale; do not fabricate coordinates; allow policy fallback if available |
| Voice provider fails | alternate opted channels; no inferred decline |
| Owner revision newer than locally seen/dismissed revision | invalidate change suppression; show the new revision according to attention policy |
| Critical/required item receives local dismiss attempt | refuse or offer only owner-allowed snooze; do not remove mandatory attention |
| Cross-World critical pointer cannot disclose safely | show privacy-safe generic attention or notification count; require World switch/auth before detail |
| Cached operational surface becomes stale | show stale age/state; restrict sensitive action according to owner freshness policy; do not imply currentness |
| Required adaptive block unsupported by client | use declared safe fallback; otherwise disable consequential action/fail closed with explanation |
| Camera/microphone/location capability unavailable or denied | use owner-declared fallback when allowed; otherwise explain blocked path without fabricating capture |
| Translation revision trails source revision | mark translation stale; follow owner policy for display/action; never silently call it current |
| Notification storm / many same-incident updates | coalesce by owner grouping/revision while preserving the highest attention class and acknowledgement requirement |

## Fail-open vs fail-closed

Fail closed for authority, security-critical schema/Profile compatibility, holder binding, mandatory artifact integrity and prohibited disclosure.

Fail safely/degrade for optional presentation enhancements, optional provider channels, semantic layout and advisory qualification inputs when policy allows.

For the adaptive-surface model, **missing renderer/capability is a presentation failure, not permission to reinterpret the task**. Critical content must retain a safe textual/detail fallback or the consequential action remains unavailable.
