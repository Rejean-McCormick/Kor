# Product Scope

## Definition

**Kor** is the personal mobile access/projection layer for the kOA ecosystem. On a smartphone it presents a **filtered, simplified and action-oriented view of Konnaxion and Orgo** while preserving the same logical Worlds, destinations, objects, permissions and owner-domain meaning.

Kor includes the Android application, Kor-owned service/adapters, human transports, local/offline runtime and presentation surfaces. It is not a third business environment beside Konnaxion and Orgo.

**Korio** is the human-facing semantic projection of an IK interaction or IK protocol record. In ordinary language it remains countable: “I got a Korio for the archaeology project.” Technically, the Korio is not a second canonical business envelope and is not the primary information architecture of the app.

## Product mental model

```text
Konnaxion / Orgo
  Worlds + authorized navigation + domain objects + actions
                         │
                         ▼
                 Kor projection layer
       filter + summarize + adapt for phone/context
                         │
                         ▼
                      Kor UI
      stable landing + adaptive detail composition
```

The phone should feel familiar to a person who already knows the corresponding Konnaxion/Orgo environment. Kor may reduce density and choose a small number of owner-declared primary mobile destinations, but it MUST NOT invent a competing canonical domain hierarchy. Urgency and local engagement may reorder promoted content, not primary navigation.

A World is the root user context where the owner systems expose it. Membership, role, permissions and current context determine what Kor can project.

## Architectural premise

The complete system follows two complementary rules:

> If a notion must mean the same thing across Kor, Orgo, Konnaxion, Kristal/Da'at, EkoH or another participating system, it belongs in the authoritative owner or in IK/an IK Profile where the boundary uses IK.

> If a notion exists only to help a person perceive, navigate, understand, transport or act from a phone, it may belong in Kor.

Consequently Kor MUST NOT invent a competing canonical model for:

- owner-domain navigation or object identity;
- interaction identity;
- `command` / `query` / `event` class;
- source/target system identity;
- correlation or causation;
- idempotency;
- authority claims/admission;
- cross-system artifact references;
- IK protocol receipts.

## Why Kor exists

Desktop/full-environment interfaces and cross-system protocols are not, by themselves, good smartphone experiences. People need a fast answer to:

1. what is happening;
2. what do I need to do next;
3. where are we now;
4. where can I go for more detail.

Kor provides that mobile boundary while keeping authoritative state in its proper owner.

A typical projected path may be:

1. Konnaxion or Orgo exposes an authorized World/surface/object and its available actions;
2. Kor filters the projection by membership, role, permissions, context and device suitability;
3. Kor renders a minimal landing page with a dominant action and concise status;
4. deeper surfaces compose the semantic mobile blocks needed for the situation — for example checklist, form, capture, evidence, timeline, map, compare, discussion or media — while preserving the same owner-domain structure;
5. consequential human actions use the appropriate owner contract/IK Profile;
6. the target system authenticates, validates, authorizes and admits locally;
7. Receipts/Events and owner-domain state reconcile asynchronously;
8. Kor refreshes the projection without claiming authority it does not own.

## Main-page grammar

A Kor root/section page SHOULD normally contain:

```text
World / context
Title
Short announcement or current-state sentence

[ DOMINANT PRIMARY ACTION ]

2–4 general stats

small set of relevant/recent items
See more / full detail
```

The page is a mobile doorway, not a compressed desktop dashboard. Progressive disclosure keeps the main page sparse while detailed views remain available.

## Adaptive detail principle — Kor 0.7 runtime

Kor must be simple without being uniform. The root and section entrances stay sparse, but deeper pages may adapt their composition to the activity. The same app can therefore support understanding, learning, creation, collective choice, field execution, emergency coordination, review and public dissemination without creating eight top-level Kor modules.

The target design is defined in:

- [`58_ADAPTIVE_SURFACE_MODEL.md`](58_ADAPTIVE_SURFACE_MODEL.md);
- [`59_ATTENTION_AND_INTERRUPTION_POLICY.md`](59_ATTENTION_AND_INTERRUPTION_POLICY.md);
- [`60_CONTEXT_DEVICE_AND_FRESHNESS.md`](60_CONTEXT_DEVICE_AND_FRESHNESS.md);
- [`61_SCENARIO_ADAPTATION_MATRIX.md`](61_SCENARIO_ADAPTATION_MATRIX.md).

The key rule is:

> **Stable structure, adaptive composition.**

Kor may adapt presentation, attention placement, capture affordances, density and degraded/offline rendering. It must not adapt permissions, owner truth, authority, deadlines or business outcomes.

## Complete capability set

The product specification includes, as one target system:

- Konnaxion/Orgo mobile surface projection, stable navigation and adaptive detail composition;
- Korio projection and rendering;
- Android native application;
- Internet email reading and reply;
- low-bandwidth Markdown;
- semantic constellation as a contextual exploration view plus structured/list alternatives;
- local data/cache and complete offline interaction queue;
- local-only hotspot Kor Relay;
- voluntary availability and preferences;
- credential references and contextual EkoH qualification inputs;
- task offers, role proposals and explicit responses;
- scoped mandates and QR presentation/verification;
- evidence/checkpoint capture, forms, checklists, timelines, maps, comparisons and media/detail primitives;
- location-sharing sessions;
- push notifications, alerts and voice escalation;
- multilingual/accessibility behavior;
- observability, privacy, security and release controls.

There is no reduced MVP definition in this specification. Individual deployments may enable policy-controlled capabilities, but disabling a capability does not redefine the product architecture.

## Product principles

### Same structure, lower density

Kor projects authorized Konnaxion/Orgo structure instead of creating a separate product taxonomy. The visible phone navigation may select the most useful 3–5 destinations, while the full authorized structure remains reachable through a secondary navigation surface.

### One dominant action

A main page should normally present at most one dominant primary action. Secondary actions remain available but visually subordinate.

### Relevance is a projection concern

Kor may filter and rank what is shown using explicit inputs such as World, membership, role, permissions, current object/context, owner attention class, revision/freshness and mobile suitability. Local continuity signals may break ties inside safe attention classes. Presentation relevance does not change owner-domain truth or authorization.

### Stable structure, adaptive composition

Primary navigation is intentionally stable. Deeper content may compose different semantic block types according to activity, connectivity, accessibility and device capability. A field task can emphasize checklist/capture/evidence while an investigation can emphasize provenance/timeline/compare, yet both remain projections of their owner surfaces.

### General coordination

The same architecture supports museum projects, research, logistics, neighborhood work, volunteering and urgent incidents. Urgency changes priority, deadlines and escalation policy, not protocol ownership.

### Free and without advertising

Kor has no advertising surface or behavioral advertising profile. Telemetry is limited to security, reliability and product operation under explicit privacy rules.

### Voluntary, contextual participation

Users control availability, notification preferences, credential disclosure, location-sharing sessions and acceptance of proposed work except where a separately authorized organizational policy states otherwise.

### Credentials filter, they do not become a universal score

Credentials, EkoH contextual expertise and policy may gate or prioritize specific roles. Kor MUST NOT collapse them into a global trust, morality or worth score.

### Email is native

Email is a complete human participation transport where policy allows. A person can read and reply without installing Kor. A link opening Kor MUST NOT silently execute a consequential command.

### Semantic navigation is contextual

Kor can present authorized concepts and relationships as a bounded constellation when spatial exploration helps the current task. Spatial position and salience are presentation properties, never canonical truth or authority. The constellation is not a required universal landing page.

### Offline state is honest

Kor distinguishes local persistence, queued transmission, transport delivery, IK acceptance, terminal completion and owner-domain commitment. `accepted` never means `succeeded`.

### Minimum disclosure

Human renderings, owner-surface projections, QR presentations, relay packages and semantic packages disclose only what the actor and context are authorized to receive.

## Explicit non-goals

- replacing IK with a Kor-specific cross-system protocol;
- replacing Orgo as work authority;
- replacing Konnaxion's domain/navigation ownership with a Kor-specific hierarchy;
- replacing Da'at/Kristal epistemic ownership;
- treating email, relay hosting or device possession as authority;
- making `Explore / Work / Nearby / Me` or another fixed Kor-only tab set canonical;
- universal reputation/morality scoring;
- covert permanent location tracking;
- unrestricted arbitrary-hop mesh networking;
- storing full credential portfolios on relays;
- making visual salience equivalent to truth or priority authority;
- advertising or sale of behavioral data.
