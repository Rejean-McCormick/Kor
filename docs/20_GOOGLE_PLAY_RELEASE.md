# Google Play and Android Release Contract

**Status:** normative release guide as of 2026-09-30. Re-check policy before every production submission.

## API target

As of 2026-09-30, Google Play requires **new mobile apps and app updates submitted from 2026-08-31 to target Android 16 / API level 36 or higher**. Therefore the release baseline is:

```text
compileSdk 36 or newer compatible SDK
targetSdk  36 or newer
minSdk     26 (product baseline, not a Play requirement)
```

Official reference: https://support.google.com/googleplay/android-developer/answer/11926878

## Publishing format and signing

New Google Play apps use **Android App Bundle (`.aab`)**. Use Play App Signing and a separate protected upload key.

References:

- https://developer.android.com/guide/app-bundle
- https://support.google.com/googleplay/android-developer/answer/9842756

Do not commit keystores or signing secrets. Production upload credentials belong in a protected CI secret store with least privilege.

## Release tracks

Required progression:

```text
local/debug
→ internal testing
→ closed testing
→ production staged rollout
```

Use Play pre-launch reports and real-device testing for camera, notification permission, process death, Doze and location foreground-service behavior.

## App content / policy declarations

Before production, complete and keep current:

- Privacy policy;
- Data Safety;
- App access instructions/test credentials for reviewers when login is required;
- content rating;
- account deletion disclosures when applicable;
- foreground service declaration;
- any sensitive permission declarations introduced later.

Reference: https://support.google.com/googleplay/android-developer/answer/9859455

## Foreground service declaration

The app uses a `location` foreground service when the user explicitly starts task location sharing. A long-running user-visible relay operation may require an appropriate foreground-work design depending on final implementation/API behavior; any additional foreground-service type must be separately justified, declared and demonstrated. Android 14+ requires appropriate manifest service type/permission, and Google Play requires foreground-service declarations in Play Console, including use-case description and demonstration material.

References:

- https://developer.android.com/develop/background-work/services/fgs/service-types
- https://support.google.com/googleplay/android-developer/answer/13392821

Production checklist must include a short review video showing:

1. user opens assigned task;
2. taps Start location sharing;
3. permission is requested contextually;
4. persistent notification appears;
5. user can stop sharing;
6. service ends at task/session end.

## Nearby Wi-Fi / Local Kor Relay

Kor can create an Android Local Only Hotspot for nearby coordination. Apps targeting Android 13+ require `NEARBY_WIFI_DEVICES` for relevant Wi-Fi APIs including `startLocalOnlyHotspot()`. Request it only from an explicit local-relay/nearby-network action and explain that the local network itself has no Internet access.

References:

- https://developer.android.com/develop/connectivity/wifi/localonlyhotspot
- https://developer.android.com/develop/connectivity/wifi/wifi-permissions
- https://developer.android.com/develop/connectivity/wifi/use-nsd

## Background location

Do not declare `ACCESS_BACKGROUND_LOCATION` in the current specification. Google Play restricts background location to core functionality and requires additional justification/review. If requirements cannot be satisfied by a visible foreground location session, a new ADR and Play policy review are mandatory.

Reference: https://support.google.com/googleplay/android-developer/answer/9799150

## Notifications

Android 13+ requires runtime `POST_NOTIFICATIONS` for normal notifications. Request it after explaining the offer/alert value; degrade gracefully when denied.

Reference: https://developer.android.com/develop/ui/compose/notifications/notification-permission

Use separate Android notification channels because users control channel importance on Android 8+.

Reference: https://developer.android.com/develop/ui/compose/notifications/channels

## Full-screen intent

Do not request `USE_FULL_SCREEN_INTENT` in the current specification. Google Play automatically grants/qualifies it only for core alarm/calling use cases and applies special policy/review otherwise. Critical Orgo dispatch uses high-importance notifications and optional server voice calls instead.

Reference: https://support.google.com/googleplay/android-developer/answer/16558241

## Telephony/SMS permissions

Do not request Call Log or SMS permissions for normal product behavior. Voice escalation is server-side. SMS, if enabled, is sent by a server provider. User-initiated outbound calls use the system dialer.

Android permission guidance: https://developer.android.com/training/permissions/usage-notes

## Play Integrity

Play Integrity is optional defense-in-depth for high-value actions. It can signal whether requests originate from a recognized, unmodified app/device environment. It must not be the only authorization control.

Reference: https://developer.android.com/google/play/integrity/overview

## Privacy and deletion

All apps need a privacy policy in Play Console and in-app. If the app enables account creation, Play requires account deletion paths.

References:

- https://support.google.com/googleplay/android-developer/answer/10144311
- https://support.google.com/googleplay/android-developer/answer/13327111

## Store listing position

The listing should accurately describe:

- Kor/Korio coordination and field execution;
- offline-capable Korios, Tasks and local Kor Relay;
- optional location sharing during active tasks;
- QR mandate verification;
- notification/call preferences.

Do not market the app as guaranteed emergency communications. Push, cellular service and provider delivery can fail.

## Build/release checklist

- [ ] target/compile API 36+ verified
- [ ] release `.aab` built reproducibly
- [ ] Play App Signing configured
- [ ] upload key protected
- [ ] package/application ID immutable for production
- [ ] versionCode incremented, semantic app version recorded
- [ ] release R8/ProGuard rules tested
- [ ] no debug logging/secrets
- [ ] dependency/SDK data inventory reviewed
- [ ] Data Safety updated
- [ ] privacy policy live and in-app
- [ ] FGS declaration/video current
- [ ] reviewer account/instructions valid
- [ ] internal/closed track acceptance passed
- [ ] crash-free/offline/QR/location smoke tests passed
- [ ] staged rollout and rollback plan approved
