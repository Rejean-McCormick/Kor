# Adaptive Surface Model — Kor 0.7 Runtime

**Status:** normative and implemented in Kor 0.7.  
**Executable contract:** `kor.surface/1.2`.  
**Compatibility rule:** `kor.surface/1.0` and `1.1` remain valid inputs; a 1.2-capable client must preserve their current rendering behavior.

## Why this evolution exists

Kor 0.6 established the product boundary and Kor 0.7 implements the adaptive composition layer: Kor is a filtered, simplified mobile projection of authorized Konnaxion and Orgo Worlds/surfaces. Its current surface grammar — title, announcement, one primary action, a few stats and a bounded list — is intentionally excellent for **landing pages and action-oriented overviews**.

The scenario corpus also contains investigation, learning, collective creation, governance, emergency response, field capture, after-action review and public dissemination. Those situations should not force Kor into separate product modules, but neither should they all be compressed into the same list-card layout.

Kor 0.7 therefore separates two concepts:

1. **the stable owner-derived information architecture**, which remains unchanged; and
2. **the adaptive mobile composition of a surface**, which may vary according to the work the user is doing.

> Kor does not change products when the situation changes. It changes composition.

## Design invariants

The adaptive surface model MUST preserve these invariants:

1. Konnaxion/Orgo remain owners of their objects, navigation, permissions, obligations and outcomes.
2. A Kor surface MUST retain a stable owner reference and World context.
3. The phone's primary navigation MUST NOT be rebuilt from ranking, urgency, engagement or device signals.
4. Adaptation MUST NOT grant access, create authority, infer owner-domain success or silently weaken a requirement.
5. A surface MAY reduce or reorganize presentation density, but it MUST preserve access to authorized detail.
6. Consequential actions still resolve through the owner contract / applicable IK Profile.
7. Every adaptive choice that materially affects what the user sees SHOULD be explainable.
8. Offline rendering MUST remain honest about freshness, authority and synchronization.
9. Accessibility equivalents are part of the surface contract, not an afterthought.
10. Critical meaning MUST NOT depend on one visual block type, color, animation or unavailable device capability.

## Surface layers

A `kor.surface/1.2` projection is conceptually composed of four layers.

```text
identity / ownership
  owner + World + audience + revision

navigation
  stable destination + parent/children + primary candidate

attention / freshness / capabilities
  what matters now + how current it is + what the device can safely do

composition
  ordered semantic blocks rendered for the phone
```

The owner systems do not send Android widgets. They send **semantic presentation intent** and authoritative references. Kor chooses the concrete mobile component consistent with accessibility, platform conventions and device state.

## Landing surfaces remain minimal

World and section landing surfaces keep the established Kor grammar:

```text
World / context
Title
Short current-state sentence

[ ONE DOMINANT ACTION ]

2–4 stats

1–3 promoted / relevant items

See more
```

Adaptive blocks are primarily for deeper pages or for landing-page sections below the dominant action. A landing page must not become a desktop dashboard simply because more block types exist.

## `blocks[]` composition

`kor.surface/1.2` SHOULD allow an ordered `blocks[]` array. Each block has a stable `block_id`, a semantic `kind`, optional owner/artifact references, presentation policy and accessibility metadata.

Conceptual shape:

```text
blocks[]
  block_id
  kind
  title?
  summary?
  data / refs
  actions[]?
  visibility_policy?
  freshness_policy?
  capability_requirements?
  accessibility?
```

The first supported family should remain intentionally small and composable.

### `announcement`

Purpose: short state, instruction or contextual message.

Use for:

- “Field collection continues this week.”
- “Three facts changed since your last visit.”
- “This instruction is stale; reconnect before executing.”

### `action`

Purpose: one or more explicit actions where one may be dominant.

Rules:

- only one visually dominant action per local section;
- consequential actions reference owner actions / IK-aware contracts;
- destructive, high-impact or authority-sensitive actions expose confirmation policy explicitly;
- a disabled action explains why it is unavailable.

### `stats`

Purpose: bounded orientation metrics.

Rules:

- usually 2–4 values;
- owner-defined semantics only;
- never infer progress or severity from raw counts without owner meaning.

### `list`

Purpose: compact collection of items with optional attention state and navigation/action affordances.

Suitable for recent items, assigned work, contributions, people or documents.

### `checklist`

Purpose: ordered execution steps where completion semantics are owner-defined.

Each check item distinguishes:

- local mark/draft;
- submitted status;
- owner-confirmed completion.

Kor MUST NOT turn a local check mark into authoritative completion.

### `form`

Purpose: structured input with typed fields, validation, optional drafts and explicit submission.

Supports:

- short text / long text;
- numeric/value + unit;
- date/time;
- choice / multi-choice;
- boolean / acknowledgement;
- owner-defined validation and conditional visibility.

Local validation improves UX but never replaces owner validation.

### `capture`

Purpose: use device capabilities to collect field input.

Candidate capture modes:

- photo;
- video when policy permits;
- audio note;
- document/file;
- QR/barcode/visual code;
- current location / checkpoint;
- signature/attestation where legally and technically appropriate.

A capture block declares capabilities as `required`, `preferred` or `optional` and MUST define a fallback when the capability is not strictly required.

### `evidence`

Purpose: present or collect provenance-bearing evidence/artifacts.

Shows, as authorized:

- source/reference;
- capture/import time;
- integrity/digest state;
- verification status;
- relation to owner object/decision/task;
- upload/sync status.

Evidence presentation never implies epistemic validation merely because an artifact exists.

### `timeline`

Purpose: ordered events, changes, decisions or handoffs.

Supports:

- absolute timestamp;
- actor/source when authorized;
- event type;
- revision/change marker;
- link to detail/provenance.

Critical incident timelines MUST distinguish observed time, recorded time and synchronized time where these differ materially.

### `map`

Purpose: spatial context, route, coverage, incidents, sites or checkpoints.

Rules:

- location freshness is explicit;
- no point implies current position unless it is current and authorized;
- cached maps must indicate staleness where operationally important;
- a non-map list/text equivalent is required for accessibility and degraded operation.

### `compare`

Purpose: place options, cases, claims, versions or criteria side by side.

The block SHOULD preserve:

- criteria labels;
- source/evidence links;
- unknown / not-comparable states;
- owner-defined weighting if any;
- disagreements or uncertainty where supplied.

Kor MUST NOT invent a “winner” from incomplete criteria unless the owner domain explicitly provides the decision/outcome.

### `discussion`

Purpose: contextual conversation, proposal comments, questions or deliberation.

This is not a universal chat domain. The thread remains attached to its owner object/context and preserves moderation/visibility rules supplied by the owner.

### `media`

Purpose: text, image, audio, video or document learning/publication content.

Requires:

- language;
- version;
- source/provenance where relevant;
- transcript/captions or equivalent accessibility support for essential media;
- offline availability state when cached.

### `relationship`

Purpose: a bounded semantic/graph neighborhood or structured relationship list.

It may render as constellation, list, tree or another accessible form. Semantic relationships remain owner/Kristal/Da'at governed; layout is a Kor presentation concern.

### `status`

Purpose: state/progress/synchronization/assurance information.

It MUST use explicit textual state and must distinguish local, transport, admission and owner outcome.

## Surface intent is advisory, not a product module

A surface MAY declare an `intent` such as:

```text
understand
learn
create
choose
act
coordinate
review
publish
```

The intent helps Kor select density, defaults and block presentation. It does not create a new top-level navigation domain and it does not replace the owner surface type.

Examples:

- `understand`: emphasize provenance, timeline, evidence, relationship and compare blocks;
- `act`: emphasize action, checklist, capture, status and evidence;
- `coordinate`: emphasize current state, timeline, map, assignments and blocked items;
- `review`: emphasize timeline, compare, evidence and outcome links.

## Block adaptation vs semantic adaptation

Kor MAY adapt:

- block layout;
- collapsed/expanded state;
- phone-specific grouping;
- media quality according to bandwidth;
- map vs list default according to device/accessibility state;
- whether an optional capture capability is offered;
- which eligible attention item appears in a bounded slot.

Kor MUST NOT adapt by inventing:

- a different owner status;
- a different deadline;
- a different authority scope;
- a different factual conclusion;
- a hidden obligation;
- a permission not granted by the owner;
- a success state not confirmed by the owner.

## Progressive disclosure contract

Every dense block SHOULD support one of:

- bounded preview → full surface;
- collapsed summary → expanded detail;
- current focus → owner detail/deep link.

A user must never be forced to consume a full evidence set, long thread or large timeline on the landing page merely because it is available.

## Degraded rendering

A client that does not support a block kind MUST NOT silently discard critical meaning.

The projection SHOULD include one of:

- `fallback_text`;
- `fallback_surface_ref`;
- `owner_deep_link`;
- an alternative supported block.

For `required` or safety-critical content, absence of a safe renderer MUST fail closed for consequential actions and show a comprehensible explanation.

## Compatibility strategy

### `kor.surface/1.0`

Render exactly as the original minimal projection contract.

### `kor.surface/1.1`

Render minimal projection + attention/promotion/continuation.

### `kor.surface/1.2`

Render the same stable navigation and landing grammar, with optional `blocks[]`, revision/freshness and capability policy.

A 1.2 owner SHOULD still provide sufficient summary/primary-action data for older clients when compatibility is required.

## Non-goals

The adaptive surface model does not make Kor:

- a page-builder product for arbitrary untrusted UI;
- a second Konnaxion content model;
- a second Orgo workflow engine;
- a general-purpose browser;
- a universal chat application;
- a graph database;
- an authority engine;
- an AI system that decides what is true or what work is legally required.

Its job remains narrow: **present the right authorized owner context in the right mobile form for the current situation.**
