# References and Source Baseline

**Accessed:** 2026-09-30 unless otherwise noted.

## Supplied project material

This specification was aligned against the supplied snapshots/documentation including:

- **Interaction Kernel** snapshot (`v1.1-draft-r2`, repository VERSION `1.1.0-dev.2`), including `docs/envelope.md`, `docs/profiles.md`, `docs/reliability.md`, `docs/security-authority.md`, `docs/architecture.md`, normative JSON Schemas and Profile descriptors;
- **kOA Digital Ecosystem** snapshot describing cross-system ownership and explicit IK adoption boundaries;

- Orgo repository snapshot containing `docs/README.md`, `TARGET_ARCHITECTURE.md`, `BOUNDARIES_AND_OWNERSHIP.md`, `CONTRACTS.md`, `ORGO_INTERACTION_MODEL.md`, `IMPLEMENTATION_STATUS.md`, Prisma schema and HTTP controllers;
- Orgo Worlds / UCKK material defining contextual EkoH semantics;
- Kristal PoliceOps package and Source Store material;
- 36-scenario and 120-scenario Koali mosaics, especially patterns for field/offline work, coordination, logistics and multilingual dissemination.

The source repositories remain authoritative for their own implemented behavior.

## Android / Google Play

- Target API requirements: https://support.google.com/googleplay/android-developer/answer/11926878
- Android App Bundles: https://developer.android.com/guide/app-bundle
- Play App Signing: https://support.google.com/googleplay/android-developer/answer/9842756
- Notification runtime permission: https://developer.android.com/develop/ui/compose/notifications/notification-permission
- Notification channels: https://developer.android.com/develop/ui/compose/notifications/channels
- Location permissions: https://developer.android.com/develop/sensors-and-location/location/permissions
- Background location: https://developer.android.com/develop/sensors-and-location/location/background
- Google Play background location policy: https://support.google.com/googleplay/android-developer/answer/9799150
- Foreground service types: https://developer.android.com/develop/background-work/services/fgs/service-types
- Google Play foreground-service declaration requirements: https://support.google.com/googleplay/android-developer/answer/13392821
- Full-screen intent/sensitive APIs policy: https://support.google.com/googleplay/android-developer/answer/16558241
- Permission best practices: https://developer.android.com/training/permissions/usage-notes
- WorkManager: https://developer.android.com/reference/androidx/work/WorkManager
- Play Integrity overview: https://developer.android.com/google/play/integrity/overview

- Local Only Hotspot: https://developer.android.com/develop/connectivity/wifi/localonlyhotspot
- Nearby Wi-Fi permission: https://developer.android.com/develop/connectivity/wifi/wifi-permissions
- Network Service Discovery: https://developer.android.com/develop/connectivity/wifi/use-nsd
- Android wireless connectivity overview: https://developer.android.com/develop/connectivity/wifi
- ML Kit barcode scanning: https://developers.google.com/ml-kit/vision/barcode-scanning/android
- Firebase Cloud Messaging receive behavior: https://firebase.google.com/docs/cloud-messaging/android/receive-messages
- Android Keystore: https://developer.android.com/privacy-and-security/keystore
- Google Play User Data policy: https://support.google.com/googleplay/android-developer/answer/10144311
- Data Safety form: https://support.google.com/googleplay/android-developer/answer/10787469
- Account deletion: https://support.google.com/googleplay/android-developer/answer/13327111
- App review preparation: https://support.google.com/googleplay/android-developer/answer/9859455

## Cryptographic/encoding standards proposed

- CBOR: RFC 8949
- COSE: RFC 9052 / related COSE algorithm registries
- ECDSA / ES256 profile: NIST P-256 + SHA-256 as represented by JOSE/COSE algorithm registries

Standards choices must be validated by deterministic encoding/signature test vectors and cryptographic review before production. Kor transport/projection signing may use versioned canonical CBOR/COSE-compatible objects with ES256 where deployment policy approves it; this choice does not redefine IK Core authority semantics, and alternative algorithms require explicit protocol/security policy review.


## Email / Markdown standards

- Internet Message Format: RFC 5322 — https://www.rfc-editor.org/rfc/rfc5322
- MIME media types / multipart: RFC 2045/2046 — https://www.rfc-editor.org/rfc/rfc2046
- `text/markdown`: RFC 7763 — https://www.rfc-editor.org/rfc/rfc7763
- Markdown variants / CommonMark registration: RFC 7764 and IANA registry — https://www.iana.org/assignments/markdown-variants
- Delivery Status Notifications: RFC 3464 — https://www.rfc-editor.org/rfc/rfc3464
- Message Disposition Notifications: RFC 8098 — https://www.rfc-editor.org/rfc/rfc8098
- DKIM: RFC 6376 — https://www.rfc-editor.org/rfc/rfc6376
- SPF: RFC 7208 — https://www.rfc-editor.org/rfc/rfc7208
- DMARC: RFC 9989 — https://www.rfc-editor.org/rfc/rfc9989
- Authentication-Results: RFC 8601 — https://www.rfc-editor.org/rfc/rfc8601
- S/MIME 4.0: RFC 8551 — https://www.rfc-editor.org/rfc/rfc8551
- iCalendar / VTODO: RFC 5545 — https://www.rfc-editor.org/rfc/rfc5545
- Mail/MIME header registry reference: RFC 4021 — https://www.rfc-editor.org/rfc/rfc4021
- Gmail email markup/actions: https://developers.google.com/workspace/gmail/markup
- Outlook Actionable Messages / Adaptive Cards: https://learn.microsoft.com/outlook/actionable-messages/

## Supplied Ariane / constellation material

The 2026-09-30 supplied Ariane snapshot was used for architectural alignment: hexagonal ports/adapters, anti-corruption layers, canonical Core IR, content-addressed/versioned artifacts, fail-closed safety and release gates; its reference implementation uses Python/FastAPI/Pydantic/Uvicorn and a TypeScript/React/Vite control-plane frontend.

The supplied constellation snapshot was used for semantic navigation invariants: bounded neighborhoods, explicit focus/pivots, deterministic/explainable salience, stable policy semantics and a structured graph-free accessibility path.
