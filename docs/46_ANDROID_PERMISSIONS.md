# Android Permissions

Kor follows least privilege and requests permissions in context.

## Expected permissions

| Permission/capability | Why | Request timing |
|---|---|---|
| `INTERNET` | cloud API and local sockets | install-time normal permission |
| `POST_NOTIFICATIONS` | Korio notifications on Android 13+ | when user enables/needs notifications |
| `CAMERA` | custom QR/mandate scanning | first scan; avoid if a permissionless scanner mode is selected |
| `RECORD_AUDIO` (only if/when audio capture ships) | explicit user-initiated knowledge/evidence audio capture | first audio capture; never requested for normal browsing/action flows |
| `NEARBY_WIFI_DEVICES` | Local Only Hotspot / Wi-Fi local features on Android 13+ | when starting/joining supported local network operations |
| coarse/fine location | only for explicit location-sharing/task features and older Wi-Fi API compatibility as required | in feature context |
| `FOREGROUND_SERVICE` | visible active service where needed | manifest |
| `FOREGROUND_SERVICE_LOCATION` | user-started location-sharing service | manifest + runtime location prerequisite |

For Android versions before 13, some Wi-Fi APIs require location permission; scope declarations by SDK version where possible.

## Not requested by default

- call log;
- SMS read/write;
- contacts;
- microphone **unless an explicit user-initiated audio-capture capability is enabled; it remains absent from ordinary/navigation flows**;
- background location;
- exact alarms;
- accessibility service;
- device admin;
- all-files storage.

Any future addition requires an ADR, Play policy review and updated Data Safety disclosure.

## Location

Kor does not request `ACCESS_BACKGROUND_LOCATION`. The user opens Kor and starts a visible location-sharing session. Android foreground service restrictions and while-in-use prerequisites apply.

## Notifications

Android 13+ uses runtime `POST_NOTIFICATIONS`. If denied, Kor remains usable through manual inbox/sync. The app explains that time-sensitive Korios may not surface promptly.

## Hotspot

Android 13+ requires `NEARBY_WIFI_DEVICES` for `startLocalOnlyHotspot()`. If Kor does not derive physical location from Wi-Fi APIs, manifest uses the appropriate `neverForLocation` assertion as allowed by Android documentation.


## Adaptive capability policy — 0.7 runtime

A `kor.surface/1.2` block/action may declare a capability as `required`, `preferred` or `optional`; this declaration does **not** itself grant Android permission. Kor still requests permission contextually when the user enters the capability.

- `required`: if unavailable/denied, fail the specific path closed and show owner-provided alternative if any;
- `preferred`: offer fallback capture/input when owner policy allows;
- `optional`: omit/de-emphasize without blocking the task.

Permission denial is never converted into fake evidence or a silent task completion.
