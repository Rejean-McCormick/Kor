# Android Application Specification

**Status:** target specification.

## Platform

```text
language       Kotlin
UI             Jetpack Compose + Material primitives + owner-surface projection; contextual semantic constellation
minSdk         26 target baseline
targetSdk      36+
compileSdk     36+
artifact       Android App Bundle (.aab)
distribution   Google Play
```

Kor must remain useful for synchronized/offline work even when Google Play Services are unavailable at runtime. FCM and Play services may improve online delivery/scanning options but cannot be the sole path to open cached work or verify cached signatures.

## App responsibilities

- project authorized Konnaxion/Orgo World navigation and domain surfaces into a phone-friendly UI;
- render minimal main pages with context, short state, one dominant action, a few metrics and relevant items;
- preserve deep navigation to owner-domain detail instead of flattening everything into Kor-specific modules;
- rank explicit owner attention signals without dynamically reordering primary navigation;
- persist encrypted local seen/open/pin/dismiss state for continuity;
- restore owner hierarchy/back stack and resolve navigation-only internal surface deep links;
- provide contextual semantic constellation exploration where useful;
- Korio inbox/outbox/thread projection and email handoff;
- Task Offers and accepted work projections;
- availability and participation settings;
- credential references/disclosure controls;
- contribution capture;
- QR mandate presentation/scanning;
- evidence drafts;
- local relay/hotspot mode;
- pending IK interaction queue/sync;
- user-started location sessions;
- cached semantic packages/local navigation runtime;
- settings/privacy/email-channel/status.


## IK bindings

The app uses generated/validated bindings for the pinned IK baseline and Kor-supported Profiles. UI code does not invent protocol fields. Profile-specific action builders produce complete IK envelopes that are validated before entering the pending queue.

## Module layout

See [`37_TECHNOLOGY_STACK.md`](37_TECHNOLOGY_STACK.md). Feature modules should align with user capabilities rather than backend services.

## Local persistence

Room stores structured projections/queues. DataStore stores non-secret preferences. Sensitive data uses application-level field/blob encryption where required with keys protected/wrapped by Android Keystore.

Tokens and private signing keys are not written into canonical IK payloads or general pending-queue metadata. Account/tenant caches are isolated.

## Background work

- WorkManager: persistent sync/retry/cleanup/uploads.
- FCM: hint/wakeup, then sync.
- Foreground service: only visible, user-perceptible ongoing work such as active location sharing or relay operation when platform requirements make it appropriate.
- No perpetual polling.

## Local Kor Relay

Kor can explicitly start a Local Only Hotspot. Nearby clients join and discover Kor via NSD. Local operation is covered by [`36_LOCAL_RELAY_HOTSPOT.md`](36_LOCAL_RELAY_HOTSPOT.md).

## Permissions

See [`46_ANDROID_PERMISSIONS.md`](46_ANDROID_PERMISSIONS.md). Requests occur at point of use. The complete design avoids permanent background location, SMS/call-log, broad storage and accessibility/device-admin privileges.

## Navigation

Kor has no fixed canonical tab set of its own. The current **World** is the root context and the visible phone navigation is derived from the authorized Konnaxion/Orgo navigation for that World.

Recommended phone behavior:

```text
World: <current World>  ▾

bottom/navigation bar: 3–5 highest-value authorized destinations
More: remaining authorized World navigation
Profile/avatar: identity, Worlds, preferences, privacy, credentials, sync
Context/global actions: Scan, search, notifications when applicable
```

A destination may be named `Home`, `My work`, `Projects`, `Consultations`, `Team`, `Documents`, or something domain-specific because the owner environment exposes it. Kor MUST NOT force those surfaces into `Explore / Work / Nearby / Me`.

Primary pages use the minimal page grammar and Attention & Navigation rules defined in [`38_APP_UX_AND_INFORMATION_ARCHITECTURE.md`](38_APP_UX_AND_INFORMATION_ARCHITECTURE.md). Bottom navigation ordering follows owner metadata, while attention ranking is confined to landing/content promotion. Korios, local relay and semantic constellation are reachable contextually and through dedicated utility/history surfaces when useful, but are not mandatory top-level navigation categories.

## Notification/deep links

Push contains opaque identifiers/minimal display content. Tapping a notification deep-links to the relevant owner-domain surface/object and action context when resolvable; the related Korio remains available as communication/audit context. Kor refreshes current state when possible and shows offline/staleness state when not.

## Offline UI

Every mutation has explicit state:

```text
Saved locally
Queued
Relayed locally
Syncing
Transported
IK accepted
Owner confirmed
Conflict
Failed
```

No optimistic wording that falsely implies IK acceptance, owner authority or business completion.

## QR scanning

Custom scanner uses CameraX plus an offline-ready bundled decoder profile. QR decode and cryptographic/policy verification are separate stages.

## Battery

- push + event-driven sync;
- bounded WorkManager schedules;
- local relay only while user has started it;
- adaptive location frequency;
- no requirement for the full SemantiK Architect runtime on-device;
- bounded local semantic packages and lightweight navigation only;
- batch network transfers where safe.


## Email integration

Kor registers verified HTTPS App Links for **Open in Kor** and accepts `.eml`/share intents as source imports. App Links are navigation/resolution only; they never accept a Task or exercise a mandate through GET.

The app can display the exact Markdown representation sent by email alongside richer semantic context so the user can compare what was communicated across transports.


## Kor 0.7 adaptive runtime

Kor 0.7 keeps the World shell/navigation and implements the `kor.surface/1.2` adaptive rendering layer.

Implemented runtime responsibilities:

- render semantic detail blocks (`checklist`, `form`, `capture`, `evidence`, `timeline`, `map`, `compare`, `discussion`, `media`, `relationship`, `status`) with accessible equivalents;
- keep landing pages minimal even when detail blocks are available;
- implement lexicographic attention classes and bounded home slots instead of a flat additive top-N score;
- prevent local dismissal of non-dismissible required/critical attention;
- support revision-bound `seen`/`dismissed`/`snoozed` state;
- expose an explicitly policy-gated cross-World critical attention rail;
- show owner freshness (`fresh`, `aging`, `stale`, `expired`, `unknown`) and revalidate sensitive actions after context/revision change;
- resolve device capability requirements and permission-safe fallbacks per block/action;
- keep pending captures/evidence durable across process death and offline periods;
- localize all app chrome through Android resources; no user-facing production string should remain hard-coded in Kotlin.

See [`58_ADAPTIVE_SURFACE_MODEL.md`](58_ADAPTIVE_SURFACE_MODEL.md), [`59_ATTENTION_AND_INTERRUPTION_POLICY.md`](59_ATTENTION_AND_INTERRUPTION_POLICY.md) and [`60_CONTEXT_DEVICE_AND_FRESHNESS.md`](60_CONTEXT_DEVICE_AND_FRESHNESS.md).
