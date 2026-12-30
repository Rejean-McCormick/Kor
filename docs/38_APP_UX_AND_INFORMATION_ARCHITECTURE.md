# Android UX and Information Architecture

## Product mental model

Kor should feel like **the personal phone view of the user's Konnaxion/Orgo environment**, not a third application taxonomy layered on top of them.

The user should immediately understand:

1. which World/context they are in;
2. what changed or needs attention;
3. what their next useful action is;
4. the few numbers that describe the current situation;
5. how to open the same project/work/content structure in more detail.

Kor's defining UX operation is **projection**: select authorized owner-domain structure, reduce density, surface the next action, and preserve a path to detail.

## Information architecture rule

The canonical logical structure comes from Konnaxion/Orgo. Kor may adapt it for a phone, but MUST NOT replace it with an independent hierarchy.

```text
World
  ├── owner destination A
  │     └── object/detail/action
  ├── owner destination B
  │     └── object/detail/action
  ├── owner destination C
  └── More…
```

`Explore / Work / Nearby / Me` is explicitly **not** the canonical Kor architecture.

## World context

Where the ecosystem exposes Worlds, the current World is the root user context. A compact World selector is visible from primary surfaces when the person can belong to more than one World.

Changing World changes the projected navigation, announcements, stats and relevant items. It does not merge or leak state across World/tenant permission boundaries.

## Primary phone navigation

Kor selects a small number of high-value destinations from the authorized owner navigation.

Guidance:

- show **3–5** primary destinations directly on a phone;
- preserve their owner/domain names unless an explicitly approved mobile label mapping exists;
- expose remaining authorized destinations through **More** or an equivalent full navigation surface;
- keep identity/preferences behind avatar/profile rather than consuming a permanent primary tab by default;
- keep Scan/search/notifications as contextual/global actions when useful;
- do not hide a required destination merely because it does not fit the bottom bar.

Example only:

```text
World: Rivière Saint-François ▾

Home     My work     Projects     Messages     More
```

Another World may legitimately expose a different set, for example:

```text
Home     Consultations     Contributions     Team     More
```

These labels are not Kor-owned universal modules; they are projected destinations.

## Attention orchestration vs navigation stability

Kor treats **where things live** and **what deserves attention now** as two separate problems.

Primary phone navigation MUST remain stable and owner-derived. Urgency, unread state, deadlines, recency, frequency of use or local engagement MUST NOT continuously reorder the bottom bar. This protects spatial memory and avoids turning a ranking heuristic into a second information architecture.

Attention is promoted inside the current World landing/content surfaces instead. `kor.surface/1.1` can carry explicit owner signals:

```text
attention.kind / priority_band / required / unread / changed / due_at / badge / reason
promotion.eligible / placements / owner_weight / reason / starts_at / expires_at
continuation.resumable / progress / resume_surface_ref / label
```

Kor may combine those signals with encrypted local-only UX state:

```text
last_opened
last_seen
visit_count
pinned
dismissed_until
unfinished/resumable local context
```

Kor 0.7 uses a **lexicographic attention policy**: safety/critical → required/blocked → overdue/due → assigned → resumable → changed/unread → pinned → optional. Owner weight and local continuity signals may order items **within** a safe class, but cannot lift optional content above a higher obligation class. A card always has a human reason such as **Action requise**, **À faire aujourd’hui**, **Nouveau**, **Mis à jour**, **Continuer où vous étiez** or **Épinglé**.

Viewing the current projection may locally suppress repeated `unread/changed` promotion until a newer owner **revision** arrives. It never suppresses a required obligation, deadline, permission rule or authoritative state. Dismissal, snooze and acknowledgement are separate: required/critical content is not locally dismissible when owner policy forbids it; a snooze is only available under explicit policy; acknowledgement is an owner/IK action, never a side effect of opening a screen. See [`59_ATTENTION_AND_INTERRUPTION_POLICY.md`](59_ATTENTION_AND_INTERRUPTION_POLICY.md).

### World landing selection

A World landing surface may show at most one dominant promoted action plus a few attention cards. Kor 0.7 uses bounded **slots** rather than a flat top-N list:

```text
PRIMARY NOW       0..1
TO DO / REQUIRED  0..2
CONTINUE          0..1
CHANGED / NEW     0..2
PINNED / FOLLOWED 0..1
```

Items are deduplicated/grouped by owner-provided case/project/thread/incident keys where possible. A safety-critical incident may intentionally occupy more space when distinct actions are genuinely required. Lower-priority changes appear as cards instead of destabilizing the main CTA.

### Search, pinning and restoration

`More` provides text search across authorized root destinations. Pinning changes local ordering inside `More` only; it does not grant permission and does not move the bottom navigation. Kor stores last-opened/seen state locally and restores the most useful cached context after restart. `parent_surface_ref` reconstructs the owner hierarchy for Back navigation.

### Internal deep links

`kor://surface/<surface_id>` is navigation-only. Kor resolves it only if that surface is already present in the authenticated subject's current cache. The link itself grants no access and performs no business action.

### Cross-World attention

World content remains isolated, but an explicitly eligible high-attention item may expose a **minimal global attention rail** when owner policy allows cross-World interruption. It reveals only privacy-safe summary/reason, then switches into the source World and revalidates authorization/revision before detail/action. The rail never merges World navigation or data.

## Main-page grammar

Primary/section landing pages are intentionally minimal.

```text
[World / context]

Title
Short announcement/current-state sentence

[ LARGE DOMINANT PRIMARY ACTION ]

stat        stat        stat

small set of relevant/recent items

See more
```

A main page should answer:

- **What is happening?**
- **What should I do?**
- **Where are we?**

Do not reproduce a desktop dashboard as a long grid of cards on a narrow screen.

### Dominant action

A main page SHOULD have at most one visually dominant primary action. Examples include:

- Continue my work
- Participate
- Add an observation
- View my next action
- Respond
- Submit report

Secondary actions remain visible but subordinate.

### General stats

Show only a few metrics that orient the person. Typical limits are 2–4 values, for example:

```text
3 to review   12 active   68% complete
```

Metrics are owner-derived or explicitly defined projections. Kor MUST NOT invent semantic meaning from raw counts.

## Adaptive detail composition — 0.7 runtime

The main-page grammar remains intentionally uniform. **Detail pages do not need to be.** Depending on the activity, a projected surface may compose semantic blocks such as:

- `checklist` for ordered execution;
- `form` for structured input/drafts;
- `capture` for photo/audio/file/QR/location under policy;
- `evidence` for provenance-bearing artifacts;
- `timeline` for events/changes/handoffs;
- `map` for spatial context plus an accessible list equivalent;
- `compare` for options/cases/criteria;
- `discussion` for contextual deliberation;
- `media` for versioned learning/publication content;
- `relationship` for bounded semantic connections;
- `status` for progress/sync/assurance.

These are rendering primitives, not new Kor domains. An investigation may emphasize evidence/timeline/compare; a field task may emphasize checklist/capture/status; a consultation may emphasize compare/discussion/evidence. The owner hierarchy and object identity do not change.

See [`58_ADAPTIVE_SURFACE_MODEL.md`](58_ADAPTIVE_SURFACE_MODEL.md).

## Progressive disclosure

Simplification applies primarily to entrances and overview pages. Detail can increase as the person drills down:

```text
World
→ section
→ project/case/consultation
→ item/task/contribution
→ complete detail/history/resources
```

A detailed surface may include description, status, deadlines, people, files, history, provenance, sync state and all authorized actions.

## Projection/filtering inputs

What Kor shows may depend on explicit authorized inputs such as:

- identity/account;
- World/tenant;
- membership;
- role/persona;
- permissions;
- current project/case/context;
- assigned work;
- recency or attention state;
- device/mobile suitability;
- user preferences.

Relevance/filtering is presentational. It MUST NOT silently grant permissions, remove owner obligations or change workflow state.

## Example — World home

```text
Rivière Saint-François

Field collection continues this week.

[ ADD AN OBSERVATION ]

148 contributions   32 participants   4 active zones

New field instruction
Recent observations
Project documents

Explore project
```

## Example — My work

```text
My work

You have 2 tasks due today.

[ CONTINUE ]

2 today   5 in progress   1 waiting

Site inspection        14:00
Validate photos        before 17:00

See all tasks
```

The task/assignment state remains Orgo-owned.

## Example — Consultation

```text
Mobility 2035

The consultation is open until 18 October.

[ PARTICIPATE ]

1,284 participants   47 proposals   16 days left

Your participation: no response sent

View proposals
```

## Example — Orgo situation

```text
Community Centre intervention

The intervention is active. Your next step is ready.

[ VIEW MY NEXT ACTION ]

6 tasks   4 complete   2 active

Equipment received     15:24
Inspection confirmed   14:52

Open situation
```

## Korio placement

Korio remains a first-class human communication/projection capability, but not the product's primary navigation model.

A Korio may appear:

- inline with a task/project/case/consultation;
- as an activity item;
- as a notification;
- in a conversation/history surface;
- in email/Markdown;
- in a dedicated inbox/history when the person needs one.

If a Korio is about a specific owner-domain object, the preferred tap destination is the relevant object/action context, with the Korio available for message/audit detail. Do not force an unnecessary detour through a generic inbox.

## Korio detail

When a standalone Korio detail is useful, sections may include:

1. what this is and its owner context;
2. what is being asked;
3. deadlines;
4. why it reached this person when explainable;
5. information/resources;
6. requirements;
7. explicit actions;
8. local/transport/IK/owner status;
9. issuer/signature/reference detail for advanced users/audit.

## Task offers and commitments

An offer must not hide commitment details behind the Accept button. Before acceptance show:

- task summary;
- acceptance deadline;
- execution deadline/window;
- location/estimated travel if applicable;
- required resources/expense rules;
- information-sharing implications;
- whether location sharing will be requested;
- mandate availability;
- criteria that made the user eligible, at a privacy-respecting level;
- decline action with `prefer not to say` reason.

Acceptance UI states:

```text
Accepting locally…
→ Sending…
→ Assignment confirmed
```

If offline and policy permits queued acceptance, say **“Acceptance queued — not confirmed yet.”** Never show “Assigned” until the owner-domain assignment is confirmed. If an explicit domain contract permits delegated offline execution, show the delegated scope separately rather than impersonating normal owner state.

## Nearby / Kor Relay

Nearby networking is a **contextual capability**, not a required top-level destination.

Entry points may appear from:

- a project/site page that supports local operation;
- a sync/connectivity status surface;
- Scan/join QR;
- an advanced utility/settings surface.

When relevant show simple human status such as:

```text
Local network available
Connected to site relay — Internet unavailable
3 items waiting for upstream sync
```

A hosting dashboard may still show participant count, bytes cached, pending reconciliation, session duration and Stop. Technical detail is progressively disclosed.

## QR and camera

Scan is a contextual/global action rather than a navigation domain. It may:

- open a project/surface;
- join a World or local relay under policy;
- identify an object;
- present/verify a mandate;
- record attendance/checkpoint;
- open a task/action.

QR decode and cryptographic/policy verification remain distinct stages.

In the 0.7 runtime, a projected block/action may declare a device capability as **required**, **preferred** or **optional**. Kor checks hardware/API availability, runtime permission and owner fallback policy. A denied optional photo may fall back to text when allowed; a truly required scan with no fallback fails closed with an explanation.

## Contributions

Contribution composer supports:

- text;
- photo/document attachment where policy permits;
- structured answers;
- optional current location;
- credential context disclosure selector;
- confidence/observation metadata when domain requests it.

The app must distinguish “I observed this”, “I infer this” and “This is from another source” when the project schema asks for that distinction.

## Credentials and profile

Identity/profile is normally accessible from avatar/account controls rather than a permanent `Me` tab. It may contain:

- identity and Worlds;
- availability;
- credential references/disclosure controls;
- notification/contact/email preferences;
- language/accessibility;
- privacy;
- device/sync state.

Credential surfaces remain references/projections; issuer/source systems are authoritative. Never display a single global trust score.

## Mandate QR

Presentation screen:

- task/action scope in human language;
- issuer;
- expiry/countdown;
- holder name/pseudonym only if required;
- dynamic refresh marker when applicable;
- high-contrast QR;
- offline verification explanation.

Scanner result uses explicit textual states such as `VALID — online confirmed`, `EXPIRED`, `REVOKED`, `WRONG PURPOSE` or `INVALID SIGNATURE`. Avoid generic green checkmarks without textual state.

## Revision and freshness — 0.7 runtime

Long-lived surfaces need explicit owner revision and freshness. Kor should be able to show **Updated since your last visit**, **Last synchronized …**, **Stale** or **Expired** without recreating the surface ID. Local seen/dismiss/snooze state binds to revision.

For operational surfaces, cached readability and actionability are separate: stale content may remain readable while sensitive actions are disabled or require refresh according to owner policy. See [`60_CONTEXT_DEVICE_AND_FRESHNESS.md`](60_CONTEXT_DEVICE_AND_FRESHNESS.md).

## Notification UX

Notifications are contextual deep links. A notification should open the relevant World/surface/object and action rather than a generic Korio inbox when the target can be resolved safely.

The user chooses by category/context:

- silent inbox/activity only;
- standard notification;
- priority notification;
- vibration/sound where system allows;
- server voice call escalation for explicitly opted-in eligible categories.

Sensitive content is not exposed on lock screen unless settings/policy permit it.

## Offline UX

Persistent connectivity indication is subtle but available. Every mutation shows an honest state such as:

- saved on this device;
- queued;
- sent to local relay;
- synchronized;
- IK accepted where applicable;
- owner confirmation received;
- conflict;
- failed, retry available.

Users can inspect pending work to see exactly what has not left the device/relay. Cached owner-domain content must show staleness when freshness matters.

## Semantic constellation interaction

The semantic constellation is a **contextual detail/exploration mode**. It may be opened from a project, concept, artifact or other owner-domain surface when relationships are useful to inspect.

Every constellation has:

- current focus;
- bounded visible neighborhood;
- **Why is this shown?** explainability;
- source/provenance path where authorized;
- structured/list equivalent for TalkBack/keyboard users;
- explicit action affordances separated from mere navigation;
- a clear route back to the owner-domain surface.

Opening a constellation, recentering, filtering or inspecting a concept never silently accepts a role/task or changes authoritative state.

## Accessibility

- minimum 48dp touch targets;
- scalable text and reflow;
- TalkBack labels for status and QR controls;
- primary action remains understandable without color;
- stats have textual labels and reading order;
- reduce-motion support;
- vibration/sound have visual/text equivalents;
- no time-critical information conveyed by animation alone;
- high-contrast status tokens;
- urgent flows still require understandable consent except where an external legal policy explicitly applies.

## UX invariants

1. The World/context is always recoverable.
2. Mobile navigation preserves owner-domain references.
3. Main pages are simpler than desktop pages, not semantically different.
4. One dominant action is preferred over many equal CTAs.
5. Korio, relay, QR and constellation are contextual capabilities, not mandatory top-level domains.
6. Cached/queued/transported/accepted/confirmed/completed are distinct states.
7. Presentation relevance never creates authorization or owner-domain truth.
8. Attention can reorder cards/content but not silently reorder primary navigation.
9. Every promoted item has an explainable reason and remains discoverable after dismissal.
10. Internal deep links navigate only to already-authorized cached surfaces.
11. Required/critical attention cannot be suppressed by local convenience state when policy forbids it.
12. Local seen/change state is revision-aware in the 0.7 runtime.
13. Adaptive blocks change presentation form, never owner meaning or authority.
14. Cached availability never implies freshness; stale/expired state is explicit where material.
15. Cross-World interruption is minimal and policy-gated; it never merges World content.
