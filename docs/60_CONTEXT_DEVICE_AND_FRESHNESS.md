# Context, Device Capability and Freshness — Kor 0.7 Runtime

**Status:** normative and implemented in Kor 0.7. The runtime enforces revision/freshness on owner actions, resolves Android capabilities, persists encrypted local drafts/artifacts and renders translation freshness separately from app locale.

## Purpose

A useful mobile projection depends not only on **who the user is**, but also on the operational context of the device:

- online, degraded, offline or relay-only;
- camera/microphone/location capability;
- granted/denied permissions;
- cached content availability;
- owner data freshness;
- language and accessibility settings;
- battery/storage/platform constraints;
- whether the current task is passive review or active field execution.

Kor may adapt the presentation and available capture paths to these facts. It must not adapt the underlying authority or silently fabricate a capability.

## Context vector

Conceptually Kor evaluates a local context vector:

```text
identity + account
World + owner surface
role + permissions
owner attention policy
surface revision + freshness
connectivity mode
available device capabilities
runtime permissions
cached artifacts/maps/media
locale + accessibility preferences
local continuation state
```

Only explicit owner/domain inputs may define obligations, permission or authoritative state. Device/local inputs affect **how** Kor presents or captures, not **what the owner means**.

## Freshness model

`created_at` is insufficient for long-lived surfaces. Kor 0.7 uses explicit revision and freshness metadata.

Owner fields:

```text
revision                 # monotonic or otherwise comparable within owner surface
updated_at
freshness.observed_at?   # when source state was observed
freshness.stale_after?   # after this, caution is required
freshness.expires_at?    # after this, content/action cannot be treated as valid
freshness.policy         # informational | operational | safety_sensitive
```

Kor derives a presentation state such as:

```text
fresh
aging
stale
expired
unknown
```

The derived label is not a replacement for owner state; it is a device-side presentation of supplied freshness policy.

### Operational meaning

- `fresh`: within the owner-declared freshness window;
- `aging`: approaching staleness where the user should know time matters;
- `stale`: still readable but potentially unsafe/incomplete for decisions or execution;
- `expired`: must not be used for a consequential action unless an explicit offline delegation/policy permits it;
- `unknown`: current freshness cannot be established.

## Revision and seen/change semantics

Kor tracks `seen_revision`, not only last-seen time.

```text
owner revision 42
local seen revision 41
→ Updated since your last visit
```

This works even if the surface was originally created months ago.

For blocks/items with independent updates, the owner may provide block/item revision tokens so Kor can highlight a changed subsection without marking the entire surface as unread.

## Connectivity modes

Kor SHOULD expose a simple connectivity state derived from actual transport capability:

```text
ONLINE
DEGRADED
LOCAL_RELAY
OFFLINE
```

### ONLINE

Owner/service reachable; normal synchronization available.

### DEGRADED

Some dependencies/providers unavailable or latency/error rate indicates partial service. Kor keeps cached data and names the affected capability rather than showing a generic failure.

### LOCAL_RELAY

Local authenticated Kor relay available, Internet/upstream absent or unavailable. Kor can exchange allowed packages locally but cannot imply owner admission.

### OFFLINE

No usable network path. Cached authorized content and offline-safe capture/actions remain available according to policy.

## Capability declaration

Adaptive blocks/actions SHOULD declare capability requirements rather than assuming the device can perform them.

Conceptual policy:

```text
capability_requirements[]
  capability = camera | microphone | location | qr_scan | nearby | biometric | file_pick | share
  importance = required | preferred | optional
  purpose
  fallback
```

Kor resolves each requirement against:

1. hardware/API availability;
2. Android OS version;
3. runtime permission state;
4. user preference;
5. owner policy;
6. current connectivity/offline policy.

## Required vs preferred capabilities

### Required

If unavailable, Kor cannot safely complete that path. It MUST explain the reason and offer the owner-defined alternate path where one exists.

Example: identity/mandate verification that truly requires scanning a physical code.

### Preferred

Kor offers a lower-fidelity path when unavailable.

Example: photo evidence preferred, structured text observation accepted as fallback.

### Optional

Kor simply omits or de-emphasizes the affordance if unavailable.

Example: attach current location to a non-location-critical observation.

## Permission UX

Permissions are requested **at the moment of a clear user action**, with purpose copy before the system dialog when useful.

Rules:

- denial does not grant a degraded implicit permission;
- repeated denial is respected; do not nag on every surface open;
- “open system settings” appears only when the user initiates a feature that genuinely needs it;
- optional capture flows continue without the permission;
- owner-required capability failure is explicit and does not masquerade as task failure/completion.

## Field capture and drafts

Capture is local-first when policy allows:

```text
capture → local encrypted draft → digest/metadata → queue/upload → owner reference → owner result
```

The user can distinguish:

- captured on device;
- queued;
- uploaded;
- received/admitted;
- attached to owner object;
- verified/accepted by owner domain if such a state exists.

A photo/audio/file existing locally is not proof that the owner received or accepted it.

## Maps and location freshness

A map block MUST distinguish:

- static owner geometry/site location;
- cached location sample;
- live/current location;
- estimated/approximate location.

Every live/cached sample used operationally has timestamp + precision when authorized.

Kor does not request background location by default. Explicit foreground sessions remain the baseline unless a future legally/policy-approved capability is introduced through an ADR and platform review.

## Media adaptation

Kor MAY adapt media quality to connectivity and cache state:

- cached transcript before video;
- low-bandwidth image derivative;
- audio-only alternative;
- download-for-offline when policy allows.

It MUST preserve content/version/provenance references and MUST NOT silently present a stale translation or superseded instruction as current.

## Language and translation freshness

App chrome locale and owner content locale are separate.

A translated owner block SHOULD carry:

```text
content_locale
source_revision
translation_revision
translation_status = current | stale | unavailable
```

If the source changes and the translation has not caught up, Kor shows that state explicitly and follows owner policy for whether the stale translation may still be displayed/read.

## Accessibility adaptation

Adaptive composition MAY choose a safer equivalent renderer:

- relationship graph → structured list/tree;
- map → ordered locations/list;
- audio/video → transcript/captions;
- drag/reorder → explicit move controls;
- color status → icon + text;
- dense comparison → vertically grouped criterion cards.

The alternative must preserve meaning and available actions, not merely provide a decorative fallback.

## Resource constraints

On low battery/storage/memory, Kor may:

- defer optional media prefetch;
- reduce cache size according to retention policy;
- avoid expensive animations/layouts;
- show the user why an offline asset is unavailable.

It MUST NOT drop pending consequential actions/evidence silently.

## Cross-context safety

When the context changes materially — World switch, identity switch, owner revision, task reassignment, permission revocation, stale/expired trust material — Kor invalidates affected local presentation state before allowing sensitive actions.

A restored screen is not automatically still actionable merely because it was actionable before process death.

## Adaptation priority order

When multiple adaptation constraints conflict, Kor follows this priority:

1. security / authority / privacy;
2. owner requirement and safety/freshness policy;
3. accessibility and comprehensibility;
4. user-declared preferences;
5. task continuity;
6. convenience / visual optimization.

This prevents “smooth UX” from overriding the meaning or safety of the work.
