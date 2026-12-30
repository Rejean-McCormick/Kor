# Privacy and Google Play Data Safety

**Status:** target policy/engineering guide. Actual Play declarations must match the shipped app and SDKs.

## Privacy principles

- collect only what is necessary for coordination;
- make optional sensitive collection explicit;
- keep location task-scoped and short-lived;
- separate operational necessity from analytics;
- never use EkoH to create a hidden universal behavioral/moral profile;
- minimize sensitive data in QR, push payloads and logs;
- make sharing settings inspectable;
- support deletion/retention obligations.

## Expected data categories

Depending on deployment/features, the Play Data Safety form may need to disclose:

| Data class | Examples | Typical purpose |
|---|---|---|
| Personal info | name, email, organization/role | account, authorization, coordination |
| Precise/approx. location | active task location session | dispatch/execution coordination |
| Messages | imported email text, comments | work intake/communication |
| Photos/files | task evidence, documents | completion/evidence |
| Audio recordings (if enabled) | explicit field knowledge/evidence notes | capture/learning/evidence; only when user initiates the feature |
| App activity | offer accept/decline, scans, sync events | product function, security/audit |
| Device/app identifiers | app instance, device registration ID, FCM token | security, push delivery |
| Crash/diagnostic data | redacted logs/crash reports if enabled | reliability/security |

The final form is generated from real data flows and every third-party SDK. A library collecting data counts as the app's behavior.

## Location disclosure

Before starting a location session, show a prominent in-app explanation of:

- purpose;
- viewers;
- precision;
- expected duration;
- stop control;
- offline retention/upload behavior.

Do not use task location for advertising or unrelated analytics.

## Privacy policy

Google Play requires a comprehensive privacy policy linked in Play Console and accessible in the app. It must match actual collection, use, sharing and retention, not only the Data Safety questionnaire.

The app Settings screen must expose:

```text
Privacy policy
Data and sharing
Active location sharing
Notification/call preferences
Local offline storage
Account/deletion path
```

## Account deletion

If the public app allows account creation, Google Play requires an in-app path to request deletion and a web-accessible deletion mechanism as applicable. Even if organization enrollment is invitation/SSO-based, design a clear “delete/request deletion” path for user-owned data and explain organization/legal retention that cannot be immediately erased.

Deletion must not be implemented as merely disabling login when policy requires actual data deletion.

## Data sharing

Third parties may include:

- organization/tenant collaborators under authorization;
- push provider;
- telephony/SMS/email provider if enabled;
- crash/monitoring provider if enabled;
- hosting/security processors.

Do not classify a transfer as “not shared” unless it fits Google's current definitions. Review Play policy at each release.

## Local retention

Local cache policy should be visible and configurable by sensitivity. On logout:

- destroy active auth credentials;
- lock or purge organization cache according to policy;
- never silently transfer queued evidence to a different login;
- offer a safe recovery path for unsynced user-created evidence when organization policy permits.

## Analytics

Default target: no advertising SDKs. Product analytics, if introduced, must be privacy-reviewed, disabled for restricted content, and avoid full IDs, QR payloads, precise location and Case text.

## Backups

Review Android Auto Backup/data extraction rules. Secrets, encrypted key material and sensitive offline caches should be excluded where restoration would violate device/account binding. Test backup/restore behavior explicitly.


## Nearby/local network privacy

Starting or joining a Kor Relay can expose network-level presence to nearby devices. Kor therefore:

- uses random/ephemeral discovery instance names;
- does not broadcast person names, project titles or credential details through NSD;
- requests nearby-Wi-Fi permission only when the user enters a local-relay/nearby-network action;
- shows who can see local contributions according to context policy;
- does not use nearby-device discovery for advertising or unrelated location profiling;
- keeps relay membership and logs only as long as operational/security policy requires.

Credential disclosure over a local network remains selective and authenticated; joining a hotspot does not make a credential portfolio public to the host.

## Email privacy

Email may contain unrelated quoted history, broad recipient lists, signatures and attachments. Kor minimizes replicated projections, preserves raw source in a protected retention-controlled store when needed, never expands Bcc recipients from reconstructed headers, and does not fetch remote images solely to render/analyze mail. Email open/read tracking is opt-in/policy controlled; MDN is not silently relabeled as human reading.


## Adaptive-surface privacy — 0.7 runtime

Adaptive presentation must not increase disclosure merely because a block is visually convenient.

- cross-World attention exposes only the minimum policy-authorized summary needed to signal attention;
- lock-screen notification content remains independently privacy-controlled;
- map/location blocks do not reveal live/current position unless explicitly authorized and fresh;
- capture blocks explain who receives the artifact, purpose and offline retention when material;
- microphone/audio is requested only from a user-initiated audio-capture path and must be reflected in Data Safety/privacy policy if shipped;
- local seen/pin/dismiss/snooze state is device UX data and should not become a behavioral scoring profile;
- engagement frequency is not exported as a universal ranking signal across Worlds by default;
- translation/media prefetch respects content sensitivity and local-retention policy.
