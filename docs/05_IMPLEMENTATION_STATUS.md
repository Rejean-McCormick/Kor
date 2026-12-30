# Implementation Status — 0.7.0

The full target scope remains binding. See [../IMPLEMENTATION.fr.md](../IMPLEMENTATION.fr.md) and [../VALIDATION.md](../VALIDATION.md) for the evidence available in this snapshot.

`kor.surface/1.2` is now an **executable backward-compatible contract**, not a docs-only target. Android and the service implement the 0.7 adaptive-surface/attention/freshness runtime described in docs 58–61. Deployment owner publishers/bindings remain external trusted integrations and are intentionally not simulated in production code.

| Area | State |
|---|---|
| Python service, encrypted persistence, identity, queue and sync | SOURCE_PRESENT / TARGETED TESTS PASS |
| Mobile owner surfaces | `kor.surface/1.0`, `1.1`, `1.2` accepted; revision/freshness/action checks enforced |
| Adaptive Android composition | SOURCE_PRESENT: all registered 1.2 block kinds rendered with safe fallback |
| Attention/interruption | SOURCE_PRESENT: A0–A7 class precedence, bounded slots, revision-bound seen/dismiss/snooze, cross-World policy rail, owner acknowledgement boundary |
| Field capture | SOURCE_PRESENT: photo/audio/file/QR/foreground location, encrypted drafts/artifacts, digest/upload/retry/delete and owner-action attachment references |
| Authentication/device | SOURCE_PRESENT: OIDC Authorization Code + PKCE, Android Keystore device identity, encrypted token/cache state, biometric gate |
| Push/background recovery | SOURCE_PRESENT: FCM HTTP v1 + Android FCM client when configured; WorkManager pull sync remains recovery path |
| Connectivity context | SOURCE_PRESENT: validated online/degraded/offline Android network state with explicit cached/offline UX |
| Localization/accessibility | SOURCE_PRESENT: FR/EN app chrome, owner-content locale/revision separate, map/list and relationship/list alternatives, media transcript rendering |
| Canonical Konnaxion/Orgo publishers + IK/owner binding | DEPLOYMENT DEPENDENCY; endpoints fail closed if unavailable |
| Play/privacy/security/real-device release evidence | RELEASE GATE; not claimed by source presence |
| Complete-system release | NOT DECLARED BY THIS SNAPSHOT |

The simulated owner exists only in tests and does not implement canonical IK. No local mark, upload, transport receipt or admission state implies owner-domain success.
