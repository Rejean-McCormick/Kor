# Kor complete documentation — 0.7 runtime

See IMPLEMENTATION.fr.md and VALIDATION.md for actual implementation evidence. The adaptive-surface/attention/freshness model in chapters 58–61 is implemented by the Kor 0.7 runtime; deployment-specific owner bindings, external providers and release evidence remain separate obligations.

<!-- Source: 00_INDEX.md -->

# Runtime evidence

Start with [IMPLEMENTATION.fr.md](../IMPLEMENTATION.fr.md). The following chapters retain the complete target, not a claim that every capability is implemented.

# Kor Documentation Index

This documentation defines the complete target product, personal mobile projection architecture, human-interaction transports, security and operating model of **Kor**. Kor projects authorized Konnaxion/Orgo Worlds and surfaces into a simplified phone experience rather than defining a parallel canonical product hierarchy.

**Normative dependency:** Interaction Kernel `IK-Core/1.1` / `ik/1.1` envelope semantics are canonical for cross-system interactions where IK is adopted. Kor documentation MUST NOT redefine IK interaction identity, class, authority, correlation, causation, idempotency or protocol receipts.

For linear reading/export, see [`KOR_COMPLETE_DOCUMENTATION.md`](KOR_COMPLETE_DOCUMENTATION.md). French overview: [`../README.fr.md`](../README.fr.md).

## Read first

1. [`01_PRODUCT_SCOPE.md`](01_PRODUCT_SCOPE.md)
2. [`02_GLOSSARY.md`](02_GLOSSARY.md)
3. [`03_ARCHITECTURE.md`](03_ARCHITECTURE.md)
4. [`04_BOUNDARIES_AND_OWNERSHIP.md`](04_BOUNDARIES_AND_OWNERSHIP.md)
5. [`56_INTERACTION_KERNEL_ALIGNMENT.md`](56_INTERACTION_KERNEL_ALIGNMENT.md)
6. [`57_KOR_IK_PROFILE_CATALOG.md`](57_KOR_IK_PROFILE_CATALOG.md)
7. [`38_APP_UX_AND_INFORMATION_ARCHITECTURE.md`](38_APP_UX_AND_INFORMATION_ARCHITECTURE.md)
8. [`58_ADAPTIVE_SURFACE_MODEL.md`](58_ADAPTIVE_SURFACE_MODEL.md)
9. [`59_ATTENTION_AND_INTERRUPTION_POLICY.md`](59_ATTENTION_AND_INTERRUPTION_POLICY.md)
10. [`60_CONTEXT_DEVICE_AND_FRESHNESS.md`](60_CONTEXT_DEVICE_AND_FRESHNESS.md)
11. [`61_SCENARIO_ADAPTATION_MATRIX.md`](61_SCENARIO_ADAPTATION_MATRIX.md)
12. [`35_KORIO_PROTOCOL.md`](35_KORIO_PROTOCOL.md)
13. [`51_EMAIL_NATIVE_TRANSPORT.md`](51_EMAIL_NATIVE_TRANSPORT.md)
14. [`15_OFFLINE_AND_SYNC.md`](15_OFFLINE_AND_SYNC.md)
15. [`54_SEMANTIC_CONSTELLATION.md`](54_SEMANTIC_CONSTELLATION.md)

## Product, brand and UX

- [`01_PRODUCT_SCOPE.md`](01_PRODUCT_SCOPE.md)
- [`05_IMPLEMENTATION_STATUS.md`](05_IMPLEMENTATION_STATUS.md)
- [`26_SCENARIOS.md`](26_SCENARIOS.md)
- [`27_TOTAL_DELIVERY_CONTRACT.md`](27_TOTAL_DELIVERY_CONTRACT.md)
- [`38_APP_UX_AND_INFORMATION_ARCHITECTURE.md`](38_APP_UX_AND_INFORMATION_ARCHITECTURE.md)
- [`39_BRAND_AND_IDENTITY.md`](39_BRAND_AND_IDENTITY.md)
- [`40_VISUAL_AND_INTERACTION_SYSTEM.md`](40_VISUAL_AND_INTERACTION_SYSTEM.md)
- [`41_COPY_LANGUAGE_AND_LOCALIZATION.md`](41_COPY_LANGUAGE_AND_LOCALIZATION.md)
- [`50_GOOGLE_PLAY_STORE_LISTING.md`](50_GOOGLE_PLAY_STORE_LISTING.md)
- [`54_SEMANTIC_CONSTELLATION.md`](54_SEMANTIC_CONSTELLATION.md)
- [`58_ADAPTIVE_SURFACE_MODEL.md`](58_ADAPTIVE_SURFACE_MODEL.md)
- [`59_ATTENTION_AND_INTERRUPTION_POLICY.md`](59_ATTENTION_AND_INTERRUPTION_POLICY.md)
- [`60_CONTEXT_DEVICE_AND_FRESHNESS.md`](60_CONTEXT_DEVICE_AND_FRESHNESS.md)
- [`61_SCENARIO_ADAPTATION_MATRIX.md`](61_SCENARIO_ADAPTATION_MATRIX.md)

## Korio, email and transports

- [`35_KORIO_PROTOCOL.md`](35_KORIO_PROTOCOL.md) — Korio semantic projection contract
- [`42_KORIO_TRANSPORTS.md`](42_KORIO_TRANSPORTS.md)
- [`45_PROTOCOL_VERSIONING.md`](45_PROTOCOL_VERSIONING.md)
- [`47_SECURITY_PROTOCOL_PROFILE.md`](47_SECURITY_PROTOCOL_PROFILE.md)
- [`51_EMAIL_NATIVE_TRANSPORT.md`](51_EMAIL_NATIVE_TRANSPORT.md)
- [`52_KORIO_MARKDOWN_PROFILE.md`](52_KORIO_MARKDOWN_PROFILE.md)
- [`53_EMAIL_STANDARDS_AND_KRISTAL.md`](53_EMAIL_STANDARDS_AND_KRISTAL.md)
- [`../protocol/`](../protocol/)

## Android, offline and field operation

- [`06_ANDROID_APP.md`](06_ANDROID_APP.md)
- [`10_MANDATE_QR.md`](10_MANDATE_QR.md)
- [`11_EXECUTION_EVIDENCE.md`](11_EXECUTION_EVIDENCE.md)
- [`12_LOCATION_SHARING.md`](12_LOCATION_SHARING.md)
- [`13_NOTIFICATIONS_AND_CALLS.md`](13_NOTIFICATIONS_AND_CALLS.md)
- [`15_OFFLINE_AND_SYNC.md`](15_OFFLINE_AND_SYNC.md)
- [`36_LOCAL_RELAY_HOTSPOT.md`](36_LOCAL_RELAY_HOTSPOT.md)
- [`43_LOCAL_AUTHORITY_AND_RECONCILIATION.md`](43_LOCAL_AUTHORITY_AND_RECONCILIATION.md)
- [`46_ANDROID_PERMISSIONS.md`](46_ANDROID_PERMISSIONS.md)

## Identity, expertise and evidence

- [`07_AUTH_IDENTITY.md`](07_AUTH_IDENTITY.md)
- [`08_AVAILABILITY_AND_EKOH.md`](08_AVAILABILITY_AND_EKOH.md)
- [`09_DISPATCH_AND_TASK_OFFERS.md`](09_DISPATCH_AND_TASK_OFFERS.md)
- [`10_MANDATE_QR.md`](10_MANDATE_QR.md)
- [`11_EXECUTION_EVIDENCE.md`](11_EXECUTION_EVIDENCE.md)
- [`44_CREDENTIALS_ROLES_AND_FILTERING.md`](44_CREDENTIALS_ROLES_AND_FILTERING.md)
- [`53_EMAIL_STANDARDS_AND_KRISTAL.md`](53_EMAIL_STANDARDS_AND_KRISTAL.md)

## Architecture, data and integration

- [`03_ARCHITECTURE.md`](03_ARCHITECTURE.md)
- [`04_BOUNDARIES_AND_OWNERSHIP.md`](04_BOUNDARIES_AND_OWNERSHIP.md)
- [`17_DATA_MODEL.md`](17_DATA_MODEL.md)
- [`21_API_AND_INTEGRATION.md`](21_API_AND_INTEGRATION.md)
- [`34_MIGRATION_AND_COMPATIBILITY.md`](34_MIGRATION_AND_COMPATIBILITY.md)
- [`37_TECHNOLOGY_STACK.md`](37_TECHNOLOGY_STACK.md)
- [`48_REFERENCE_ARCHITECTURE_DIAGRAMS.md`](48_REFERENCE_ARCHITECTURE_DIAGRAMS.md)
- [`55_ARIANE_ALIGNMENT.md`](55_ARIANE_ALIGNMENT.md)
- [`56_INTERACTION_KERNEL_ALIGNMENT.md`](56_INTERACTION_KERNEL_ALIGNMENT.md)
- [`57_KOR_IK_PROFILE_CATALOG.md`](57_KOR_IK_PROFILE_CATALOG.md)
- [`58_ADAPTIVE_SURFACE_MODEL.md`](58_ADAPTIVE_SURFACE_MODEL.md)
- [`59_ATTENTION_AND_INTERRUPTION_POLICY.md`](59_ATTENTION_AND_INTERRUPTION_POLICY.md)
- [`60_CONTEXT_DEVICE_AND_FRESHNESS.md`](60_CONTEXT_DEVICE_AND_FRESHNESS.md)

## Security, privacy and reliability

- [`18_SECURITY_THREAT_MODEL.md`](18_SECURITY_THREAT_MODEL.md)
- [`19_PRIVACY_AND_DATA_SAFETY.md`](19_PRIVACY_AND_DATA_SAFETY.md)
- [`22_OBSERVABILITY_AND_OPERATIONS.md`](22_OBSERVABILITY_AND_OPERATIONS.md)
- [`23_TEST_AND_ACCEPTANCE.md`](23_TEST_AND_ACCEPTANCE.md)
- [`24_FAILURE_MODES.md`](24_FAILURE_MODES.md)
- [`30_RUNBOOK.md`](30_RUNBOOK.md)
- [`32_CONFIGURATION.md`](32_CONFIGURATION.md)
- [`33_DEVELOPMENT_AND_CI.md`](33_DEVELOPMENT_AND_CI.md)
- [`49_RELEASE_REQUIREMENTS.md`](49_RELEASE_REQUIREMENTS.md)

## Canonical Kor-owned schemas

- [`../schemas/owner-surface.schema.json`](../schemas/owner-surface.schema.json) — executable backward-compatible `kor.surface/1.0`, `1.1` and `1.2` contract
- [`../schemas/korio.schema.json`](../schemas/korio.schema.json) — human projection, not IK envelope
- [`../schemas/pending-interaction.schema.json`](../schemas/pending-interaction.schema.json) — local queue metadata around a canonical IK envelope
- [`../schemas/kor-delivery-receipt.schema.json`](../schemas/kor-delivery-receipt.schema.json) — transport receipt, not IK Receipt
- [`../schemas/korio-email-artifact.schema.json`](../schemas/korio-email-artifact.schema.json)
- [`../schemas/relay-session.schema.json`](../schemas/relay-session.schema.json)
- [`../schemas/mandate-presentation.schema.json`](../schemas/mandate-presentation.schema.json)

Legacy 0.3 schemas are retained under [`../schemas/legacy/0.3/`](../schemas/legacy/0.3/) for migration only and are non-canonical.


---

<!-- Source: 01_PRODUCT_SCOPE.md -->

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


---

<!-- Source: 02_GLOSSARY.md -->

# Glossary

## Canonical interaction terms

**Interaction Kernel (IK)** — established distributed interoperability protocol used for versioned cross-system envelope/Profile semantics where explicitly adopted. IK is not a central server, database or artifact store.

**IK Interaction** — canonical `command`, `query` or `event` envelope identified by IK `id` and governed by an IK Profile.

**IK Profile** — versioned use-case contract that pins payload schema, class, participants/capability expectations, authority requirements, artifact rules, delivery/idempotency rules and response expectations.

**IK Receipt** — protocol record describing admission/processing status. `accepted` does not mean the requested domain effect succeeded.

**ArtifactRef** — IK boundary reference to an owner-defined artifact identity/locator/integrity metadata. It does not transfer artifact ownership or epistemic validation.

## Kor and communication terms

**Kor** — personal mobile access/projection layer that renders authorized Konnaxion and Orgo Worlds/surfaces in a simplified phone experience, while also providing human communication, local interaction and field-execution capabilities.

**World** — Konnaxion-owned root context/isolation concept as exposed through the integrating product host. Kor may select a current World and project its authorized navigation, but does not mint World identity or redefine World membership/permissions.

**Mobile Surface Projection** — Kor presentation of an owner-domain destination/object/action for a phone. It may summarize, filter and reorder visible entry points while preserving stable owner references, authorization and semantics.

**Korio** — human-facing semantic projection of an IK interaction or IK protocol record. A Korio can be rendered in Android, email, Markdown, voice, semantic constellation or local relay form without becoming a new canonical interaction.

**Korio projection ID (`projection_id`)** — Kor-owned identifier for a particular human projection/version. It is not the IK interaction `id`.

**Korio Thread** — Kor UI grouping of projections related by IK correlation/causation, subject, owner-domain context and/or explicit presentation grouping. It is a projection; it does not create a second canonical causal graph.

**Korio Rendering** — deterministic or policy-controlled human representation of a Korio projection, such as Markdown, plain text, HTML, Android UI or speech.

**Kor Relay** — a Kor instance providing local transport/cache/discovery for nearby devices. Relay status grants transport responsibility only.

**Local Kor Network** — local connectivity domain, normally a star topology around a Local Only Hotspot relay. It is not a business authority.

## Ecosystem names

**kOA / Koali ecosystem** — system-of-systems context in which Kor participates.

**Konnaxion** — owner of Konnaxion product navigation/domain surfaces; the Konnaxion Worlds boundary owns canonical Universe/World/WorldRelease isolation and lifecycle semantics. Kor consumes authorized host projections and does not replace that ownership.

**Orgo** — owner of operational work state and business UI semantics including Signal, Workflow, Case, Task, IntegrationOperation, outbox and operational reconciliation. Kor projects authorized Orgo surfaces without taking over Orgo business authorization.

**Da'at** — mapping/ACL boundary into Kristal-native contracts where the established architecture requires it.

**Kristal** — owner of referent/epistemic artifact semantics, validation/recognition and related knowledge contracts.

**EkoH** — contextual expertise/qualification input. An EkoH signal is contextual and MUST NOT be converted into a universal person score.

**SemantiK Architect** — semantic-to-human communication planning/realization system used upstream where applicable.

**Ariane alignment** — Kor service engineering alignment with ports/adapters, anti-corruption layers, immutable artifacts where appropriate, fail-closed handling and release gates. It does not supersede IK.

## Human participation terms

**Contribution** — human-supplied observation, answer, file, measurement, resource offer or other input. When it crosses an owner boundary it is expressed through the appropriate IK Profile and artifact references.

**Availability Window** — voluntary Kor-owned declaration that a user may receive selected categories of human interaction during a bounded interval. External publication of that state uses an IK interaction/Profile where required.

**Role Proposal** — human-facing projection of a proposed role assignment. Acceptance is a new interaction toward the owner responsible for the assignment.

**Task Offer** — human-facing projection of a time-bounded offer concerning an Orgo Task or equivalent owner-domain work object. It is not a Task status and its response does not become committed assignment until the owner admits/commits it.

**Acceptance Deadline** — latest instant at which an offer response may be admitted under its Profile/policy.

**Execution Deadline** — owner-domain time by which assigned work should complete or reach a milestone.

**Task Bundle** — Kor-local authorized presentation/cache package containing instructions, context, resources, contacts, deadlines, constraints, artifact references and semantic/rendered content. It is a projection/cache, not canonical Task state.

## Authority and mandate terms

**Authority Claim** — authority material transported in the IK envelope `authority` field according to Profile and receiver admission policy. The sender transports claims; the receiver authenticates, validates, authorizes and admits locally.

**Mandate Presentation** — Kor-owned QR/digital/print presentation that binds a human-readable purpose to authority claims and/or immutable credential/artifact references. The presentation is not itself a new authority model.

**Verifier** — person/device/service that evaluates a mandate presentation and associated cryptographic/authority material.

**Redeem** — owner-domain transition showing a bounded/single-use authorization has been exercised.

**Execution Receipt** — human/domain evidence that a checkpoint occurred. Distinguish it from an IK protocol Receipt and from a Kor transport delivery receipt.

## Offline and transport terms

**Pending Interaction** — Kor-local queue record containing a complete IK envelope plus local delivery/retry metadata. It is not an `InteractionDraft` class in IK and does not imply receiver admission.

**Kor Delivery Receipt** — Kor transport-level proof that an email/relay/device channel accepted or delivered a projection/package. It is not an IK Receipt and not proof of domain success.

**Trust Bundle** — cached trust keys, issuer metadata, revocation snapshots and policy/version information used for local verification according to explicit staleness rules.

**Transport ID** — identity such as SMTP `Message-ID`, relay `delivery_id` or notification ID. It MUST NOT replace IK `id`.

## Semantic terms

**Semantic Package / Semantic Crystal** — compact Kor navigation package of concepts, relations, labels, salience inputs, policy tags and provenance/artifact references. It is not a Kristal artifact merely because of the word “crystal.”

**Semantic Constellation** — bounded permission-aware spatial projection of a semantic context. Salience means useful-to-show, not truth or moral importance.

**Local Semantic Navigation Runtime** — lightweight Android runtime for focus, neighborhood, ranking/clustering, language projection and action lookup over precomputed semantic packages.

## Verification states

**VALID_ONLINE** — local cryptographic checks plus required current online authority/revocation/redeem checks passed.

**VALID_OFFLINE_UNCONFIRMED** — locally verifiable signature/time/scope checks passed with cached material but current remote state could not be confirmed.

**INVALID** — required structure, signature, issuer, holder, time or scope check failed.

**REVOKED** — authoritative state says the referenced authorization/credential is revoked.

**ALREADY_REDEEMED** — authoritative state says a bounded/single-use authorization was already consumed.


## Kor 0.7 adaptive UX terms

### Adaptive surface
A Kor mobile projection whose **composition** can change according to owner intent, freshness, device capability, connectivity and accessibility while preserving the same owner references, permissions and navigation meaning.

### Semantic block
A bounded presentation primitive such as checklist, form, capture, evidence, timeline, map, compare, discussion, media, relationship or status. A block is not a new canonical owner object type.

### Attention class
An owner/domain meaningful category used before presentation tie-breakers, for example safety-critical, required, due, assigned, resumable, changed, pinned or optional. Higher classes cannot be overridden by low-risk engagement scoring.

### Interruption level
An explicit delivery/presentation policy describing whether an attention item is passive, notifiable, priority-notifiable or interruptive. Importance and interruption are separate.

### Freshness
The time/revision validity of a projection for its intended use. A cached surface can be readable but stale or expired for operational action.

### Seen revision
The latest owner revision the user has locally viewed. It replaces timestamp-only assumptions for “new/changed” presentation in the 0.7 runtime.

### Cross-World attention rail
A minimal global pointer to explicitly eligible high-priority attention in another authorized World. It switches to that World before detail/action and never merges World data.


---

<!-- Source: 03_ARCHITECTURE.md -->

# Target Architecture

## Architectural thesis

Kor is the personal mobile projection boundary over authorized Konnaxion and Orgo surfaces, with IK-mediated interaction semantics where adopted.

```text
Konnaxion / Orgo own domain structure, objects and authoritative state.
IK owns canonical cross-system interaction semantics where adopted.
Kor owns mobile filtering/presentation, human projection/delivery,
local interaction state and field-device UX.
```

Kor is not a second workflow engine, authority protocol, event bus, distributed database or parallel product taxonomy. Its completeness comes from mobile/human capability breadth, not from duplicating the canonical semantics and navigation already established elsewhere.

## System context

```text
                           HUMAN / CURRENT WORLD
                                  │
                                  ▼
                    ╔════════════════════════╗
                    ║        KOR PHONE       ║
                    ║ filtered mobile view  ║
                    ╚═══════╤════════════════╝
                            │
       stable landing + adaptive detail composition
                            │
             ┌──────────────┴──────────────┐
             │                             │
             ▼                             ▼
       Konnaxion surfaces              Orgo surfaces
       navigation/objects              work/state/actions
             │                             │
             └──────────────┬──────────────┘
                            │
                  owner contracts / IK
                            │
                   ╔═══════════════════╗
                   ║ INTERACTION KERNEL║
                   ║      ik/1.1       ║
                   ╚════════╤══════════╝
                            │
              ┌─────────────┼──────────────┐
              ▼             ▼              ▼
            Orgo          Da'at          others
                            │         EkoH/Konnaxion/etc.
                            ▼
                         Kristal

Transversal Kor capabilities around the phone projection:
Korio · offline/sync · email · QR/camera · notifications · relay · semantic view
```

IK is distributed. The diagram means “Kor participates in IK-governed boundaries where relevant,” not “all reads/navigation pass through a central IK service.” Owner-domain read/projection contracts may be direct or mediated according to the ecosystem architecture; they do not change ownership.

## Mobile projection contract

Kor needs an explicit projection contract from Konnaxion/Orgo (or an authorized adapter) sufficient to render a phone experience without copying business logic. Kor 0.7 executes backward-compatible `kor.surface/1.0`, `1.1` and `1.2`; 1.2 adds adaptive blocks, explicit revision/freshness and capability policy; see [`58_ADAPTIVE_SURFACE_MODEL.md`](58_ADAPTIVE_SURFACE_MODEL.md).

A projected surface may describe:

- stable owner-domain surface/object reference;
- World/context reference;
- title and short summary/state;
- authorized navigation parent/children;
- visibility and permission requirements;
- dominant primary action when available;
- secondary actions;
- explicit attention/promotion signals and human reason;
- resumable/continuation context;
- stable navigation key/icon/group metadata;
- a small set of summary metrics;
- relevant/recent items;
- owner revision/freshness policy;
- ordered semantic detail blocks (1.2);
- required/preferred/optional device capabilities and safe fallbacks (1.2);
- deep-link/detail routes;
- available mobile capabilities such as scan, capture, offline or semantic exploration.

Kor may cache, filter, summarize and lay out this material for the device. It MUST NOT reinterpret that convenience metadata as owner authority or mint a competing canonical hierarchy.

### Adaptive composition layer — Kor 0.7 runtime

The projection runtime conceptually separates:

```text
owner surface + World + permissions
            ↓
stable navigation shell
            ↓
attention / freshness / capability policy
            ↓
adaptive semantic blocks
            ↓
accessible Android rendering
```

Landing surfaces remain intentionally sparse. Detail surfaces may compose bounded primitives such as checklist, form, capture, evidence, timeline, map, compare, discussion, media, relationship and status. These are renderable semantics, not new owner-domain object types.

Attention is also split into **semantic class** and **presentation ordering**. Critical/required/due classes dominate optional/local convenience; local signals only order within safe classes. Cross-World interruption is a minimal pointer to an explicitly eligible source World, not a merged global domain. See [`59_ATTENTION_AND_INTERRUPTION_POLICY.md`](59_ATTENTION_AND_INTERRUPTION_POLICY.md).

Freshness and capability adaptation are explicit inputs. Kor may change layout/fallback according to connectivity, permission and accessibility, but cannot change owner meaning. See [`60_CONTEXT_DEVICE_AND_FRESHNESS.md`](60_CONTEXT_DEVICE_AND_FRESHNESS.md).

## 1. Canonical IK dependency

Kor binds to the established IK envelope/Profile contract instead of copying it.

The canonical IK envelope includes, as defined by IK Core:

```text
specversion
id
class = command | query | event
time
profile { id, version }
source
target when required
subject
operation
correlation_id
causation_id
idempotency_key
authority
data_schema
data
artifact_refs
governance
response
trace
evidence
extensions
```

Kor MUST NOT define semantically competing versions of those fields inside a Korio projection.

## 2. Korio projection layer

A Korio is a presentation object referencing a canonical IK interaction/protocol record.

```text
IK interaction id
      │
      ├── Korio projection A → Android card
      ├── Korio projection B → Markdown email
      ├── Korio projection C → constellation
      └── Korio projection D → voice rendering
```

Projection data may contain:

- `projection_id`;
- canonical `interaction_ref`;
- intended human audience/presentation context;
- locale and accessibility hints;
- human title/summary/body/action labels;
- deadline display rules derived from the Profile/domain payload;
- semantic package references;
- renderings and transport hints;
- projection version/digest;
- explicit local sync/admission state for user comprehension.

Projection data MUST NOT become the authority source for fields owned by IK or the target domain.

## 3. Interaction adapter

The Kor interaction adapter has two directions.

### IK → human

```text
IK envelope / Receipt / owner artifact reference
        ↓ validate/admit for Kor boundary
Profile-aware projection planner
        ↓
Korio semantic projection
        ↓
Android / email / Markdown / voice / relay
```

### human → IK

```text
human explicit action
        ↓
Korio action contract / UI validation
        ↓
Profile-specific IK envelope builder
        ↓
local Kor pending-interaction queue if offline
        ↓
IK boundary transmission/admission
        ↓
owner-domain effect + Receipt/Event reconciliation
```

The adapter MUST be deterministic for security-sensitive mappings and covered by contract tests.

## 4. Owner systems

### Konnaxion

Konnaxion owns its domain surfaces, World/context structure, content/objects and navigation meaning exposed to Kor. Kor may project an authorized subset onto the phone, but does not create a parallel canonical Konnaxion hierarchy.

### Orgo

Orgo owns operational state: Signals, Workflows, Cases, Tasks, IntegrationOperations, assignments and operational reconciliation, together with the operational surfaces/navigation it exposes. Kor can render and originate interactions about those objects, but cannot mutate Orgo database state directly or turn a mobile shortcut into a new owner-domain object.

### Da'at / Kristal

Kor uses artifact references and established IK/Kristal boundary contracts. It does not invent epistemic validation because a file or email was received. If a source must become a Kristal artifact, the established Da'at/Kristal path remains authoritative.

### EkoH

EkoH provides contextual expertise/qualification inputs. Kor may render the reason a qualification gate passed/failed according to policy, but it does not transform contextual signals into universal scoring.

### SemantiK Architect

SemantiK Architect may produce semantic-to-human plans, labels, summaries or packages. Kor owns the on-device presentation/navigation experience and must preserve source/provenance references.

## 5. Android runtime

The Android application contains:

- owner-surface/navigation projection cache;
- current World/context state;
- deterministic attention policy separated from stable owner navigation;
- lexicographic attention classes + bounded home slots/interruption policy (0.7 runtime);
- encrypted local UX state (seen/opened/pinned/dismissed/snoozed, revision-bound in 0.7);
- hierarchical navigation/back-stack restoration and internal surface deep-link resolution;
- projection store;
- semantic neighborhood cache;
- pending IK interaction queue;
- pending owner-action reference queue resolved into canonical IK only by the trusted binding;
- delivery/admission/reconciliation state;
- task/work projections;
- user availability/preferences;
- credential references/trust bundles;
- local relay state;
- QR/camera UX;
- adaptive block renderers and capability fallbacks (0.7 runtime);
- evidence/capture drafts/artifact upload queue;
- owner revision/freshness cache and stale/expired presentation (0.7 runtime);
- location-session state;
- notification state.

No local table becomes owner-domain canonical state merely because it is available offline.

## 6. Offline architecture

A pending action is represented locally as:

```text
PendingInteraction
  local_queue_id
  ik_envelope              # complete canonical IK shape
  request_fingerprint?     # calculated according to IK reliable profile when required
  created_at_local
  transport_state
  retry_state
  last_receipt?
  last_error?
```

The `ik_envelope.id` is stable across retries. The `idempotency_key` identifies the logical effect where required by the Profile. Kor transport retry metadata lives outside the envelope.

There is no Kor-specific authoritative merge algorithm for owner-domain effects. The target owner admits and reconciles according to IK/Profile/domain rules.

## 7. Email architecture

Email is a human representation/transport, not the canonical interaction record.

```text
owner interaction
   ↓ IK
Kor projection
   ↓ MIME
human-readable body
+ interaction reference
+ optional portable IK envelope / artifact refs
   ↓ reply
Kor ingress parser
   ↓ deterministic action mapping
new IK interaction
```

SMTP `Message-ID`, `In-Reply-To` and `References` assist transport threading. Canonical correlation/causation use IK fields.

## 8. Local Kor Relay

The relay provides:

- discovery;
- secure local session;
- authenticated participant transport;
- chunking/backpressure;
- cache/dedupe;
- delivery receipts;
- transfer of Korio projections, complete IK envelopes and artifact packages allowed by policy.

It does not provide:

- new canonical interaction IDs;
- new authority;
- owner-domain conflict resolution;
- independent causal semantics;
- hidden acceptance of privileged commands.

## 9. QR/mandate architecture

A mandate QR is a presentation mechanism. It may contain or reference:

- interaction/subject reference;
- authority claim context;
- issuer identity;
- proof/signature material;
- scope/time constraints;
- owner-defined credential/artifact reference;
- offline verification metadata.

The authority semantics come from IK/Profile/domain policy, not from the QR format itself.

## 10. Semantic constellation

The constellation is an optional contextual Kor projection available from an authorized Konnaxion/Orgo surface when spatial exploration is useful. It is not the canonical home/navigation model. It can combine:

- owner-domain object projections;
- IK interaction relationships;
- artifact/provenance references;
- human roles/resources/locations;
- action affordances.

Focus, coordinates and salience are presentation state. They never override owner-domain or IK semantics.

## 11. Reliability

Kor follows IK reliability where applicable:

```text
at-least-once delivery
+ idempotent processing
+ reconciliation
```

Kor distinguishes:

1. locally saved;
2. queued;
3. transport sent;
4. IK accepted/rejected;
5. terminal protocol result where available;
6. owner-domain state observed;
7. human projection updated.

## 12. Security

Identity, authentication, trust, authority, admission and ownership are distinct.

The sender may transport authority claims. The receiver authenticates, validates, authorizes and admits locally. Kor MUST fail closed for privileged action when required trust, Profile compatibility, schema validity, authority or artifact integrity cannot be established.

## 13. Service architecture

Kor server/service code uses ports/adapters:

```text
                Kor projection/application core
                          │ ports
       ┌──────────────────┼───────────────────────┐
       ▼                  ▼                       ▼
 IK adapter          Email/MIME adapter      Relay/push/voice
       │
 owner systems through established IK boundaries
```

Ariane engineering conventions may shape service implementation, but IK remains the canonical cross-system interaction contract.

## 14. Architecture invariants

1. one authoritative owner per mutable domain state;
2. no cross-system database writes;
3. Korio projection identity never replaces IK interaction identity;
4. transport identity never replaces IK interaction identity;
5. Kor offline state never falsely implies remote admission;
6. `accepted` never means `succeeded`;
7. relay/email/push delivery never implies business authority;
8. owner artifact references do not transfer ownership;
9. visual salience never implies truth;
10. every consequential human action maps to an explicit versioned contract;
11. IK Core is not enlarged merely to understand every Kor/domain field; Profiles carry use-case semantics;
12. Kor remains complete at the human layer without becoming a competing kernel;
13. phone navigation derives from authorized Konnaxion/Orgo structure rather than a fixed Kor-only hierarchy;
14. a Kor page may simplify presentation, but simplification never changes object identity, permission or owner-domain meaning.


---

<!-- Source: 04_BOUNDARIES_AND_OWNERSHIP.md -->

# Boundaries and Ownership

## Core boundary

> **Konnaxion/Orgo own their domain structure and state; IK owns canonical cross-system interaction semantics where adopted; Kor owns the personal mobile projection and field-execution experience.**

## Ownership matrix

| State / concept | Authoritative owner | Kor may own/cache | Kor MUST NOT claim |
|---|---|---|---|
| IK envelope identity/class/profile | Interaction Kernel contract + emitting/receiving participants | validated local copy | alternate canonical Kor identity |
| correlation/causation/idempotency | IK semantics | indexes/projection links | second causal/idempotency graph |
| authority claim/admission | IK Profile + receiver policy | display/explanation of status | authority because Kor displayed it |
| Konnaxion World/navigation/domain surfaces | Konnaxion | filtered mobile projection/cache | parallel canonical hierarchy or object identity |
| Orgo navigation/operational surfaces | Orgo | filtered mobile projection/cache | parallel canonical hierarchy or shortcut-defined workflow state |
| Signal/Workflow/Case/Task | Orgo | projection/cache | canonical mutation outside Orgo contract |
| assignment | Orgo or explicit owner | offer/projection/pending response | committed assignment before owner commit |
| operational reconciliation | Orgo | human status | independent conflict resolution |
| epistemic artifact/assertion | Kristal via established boundary | ArtifactRef/provenance display | new assertion merely from receipt |
| Da'at mapping/admission | Da'at | status/ref | bypassed Kristal admission |
| EkoH contextual expertise | EkoH | contextual display/cache | universal person score |
| human availability/preferences | Kor when configured as owner | canonical Kor-local/service state | unrelated domain authority |
| Korio projection | Kor | canonical Kor projection | replacement for IK envelope |
| email/relay delivery | Kor/transports | delivery records | business success |
| semantic layout/salience | Kor | full presentation state | truth/authority |
| QR presentation | Kor | presentation/cache | new mandate authority model |
| device key/registration | Kor security boundary | registration state | owner-domain authorization by itself |

## Rules

### Rule 1 — Korio is projection, not hidden workflow

A Korio renders an interaction. It does not become a parallel Task, Case, assignment or authority record.

### Rule 2 — cross-system primitives come from IK

Kor MUST reuse IK for canonical `id`, class, Profile, source/target, correlation, causation, idempotency, authority claims, artifact references and protocol receipt semantics wherever the boundary adopts IK.

### Rule 3 — local-first does not mean locally authoritative

Kor may work extensively offline. Local queue state is explicit and reversible. Owner-domain commitment is shown only after authoritative confirmation.

### Rule 4 — relay capability is transport capability

Hosting a Kor Relay permits network operations allowed by the relay contract. It does not grant assignment, mandate, credential or workflow authority.

### Rule 5 — offer is not Task state

A Task Offer is rendered from an interaction/profile and may have Kor delivery/presentation state. The Task and assignment lifecycle remain in Orgo.

### Rule 6 — mandate is scoped authority material

QR presentation does not create authority. Verification evaluates the associated claim/proof/reference according to Profile/domain policy and current or cached trust state.

### Rule 7 — contextual expertise stays contextual

Kor shows qualification rationale without turning EkoH or credential inputs into a global ranking of people.

### Rule 8 — transport events stay transport events

SMTP delivery, push receipt, relay receipt and voice-provider callback are transport facts. They do not silently mutate owner-domain state.

### Rule 9 — email evidence is evidence, not truth

Raw email and authentication metadata may become source artifacts/references. Their existence does not validate every body claim.

### Rule 10 — artifact reference is not artifact ownership

A Kor cache or relay may carry an `ArtifactRef` and optionally authorized bytes. It does not gain authority to mutate the owner artifact.

### Rule 11 — accepted is not succeeded

Kor UI and logs MUST distinguish IK admission/acceptance from terminal effect and from owner-domain state.

### Rule 12 — complete product does not mean complete ownership

Kor contains the complete human/mobile experience—projected Konnaxion/Orgo navigation, email, Android, offline, relay, QR, semantic exploration, field capture, alerts and operations—while preserving external ownership boundaries.

### Rule 13 — projected navigation is not a parallel taxonomy

Kor MAY select, order and summarize authorized owner-domain destinations for a phone. It MUST preserve owner references and MUST NOT turn those mobile choices into a new canonical navigation hierarchy. `Explore / Work / Nearby / Me` are not canonical product domains.

### Rule 14 — simplification is presentational

A large desktop surface may become a title, short state, one dominant action, a few metrics and a short list on Kor. This reduction changes presentation density only; it does not change permissions, object identity, workflow state or semantic ownership.

## Adaptive-surface ownership

In the Kor 0.7 runtime, adaptive composition does not move ownership boundaries.

| Concern | Owner | Kor may do | Kor must not do |
|---|---|---|---|
| surface/object meaning | Konnaxion/Orgo | render/summarize/project | redefine status or object identity |
| navigation hierarchy | Konnaxion/Orgo | choose bounded phone placement from authorized metadata | build a competing canonical hierarchy |
| attention class / interruption eligibility | owner policy/domain contract | place/rank within the declared class and OS/user constraints | infer criticality from text/clicks |
| freshness policy / revision | owner projection contract | display stale/expired state; compare local seen revision | fabricate currentness |
| block layout | Kor | choose accessible phone component/layout | change semantic facts/actions |
| device capability | Kor/Android/user | detect availability/permission and choose allowed fallback | imply unavailable capture happened |
| local seen/pin/snooze state | Kor device | improve continuity within policy | acknowledge/complete owner obligations locally |

Cross-World attention may expose a minimal interruptive pointer only when owner policy permits it; it never merges World data or permissions.


---

<!-- Source: 05_IMPLEMENTATION_STATUS.md -->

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


---

<!-- Source: 06_ANDROID_APP.md -->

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


---

<!-- Source: 07_AUTH_IDENTITY.md -->

# Authentication, Identity and Device Trust

**Status:** target specification.

## Identity layers

Keep these questions distinct:

```text
Authentication: who controls this session?
Organization membership: which Orgo tenant may this subject enter?
Authorization: what may the subject do in Orgo?
Device trust: what registered device/key is making this request?
Mandate holder binding: who/what may present this specific mandate?
Suitability: is the subject appropriate for this task in this context?
```

No one layer replaces the others.

## Native authentication

Preferred native flow is standards-based OIDC Authorization Code with PKCE through a system browser/custom tab. The Android app is a public client and MUST NOT contain a client secret.

The Kor Service may exchange/validate tokens only through documented identity contracts. A Koali identity/session is not automatically an Orgo-authorized session; explicit subject/organization mapping remains required.

For upstream Orgo deployments that currently expose only cookie-oriented web sessions, the mobile integration requires an explicit native-token boundary rather than scraping web cookies.

## Session design

- short-lived access token;
- refresh credential rotated/revocable when supported;
- tokens never stored in pending interaction queue metadata;
- logout revokes server session where possible and destroys local secure token material;
- cached work may remain only according to retention/offline policy;
- organization disablement must block next online authorization even if offline data remains readable according to local policy.

## Device registration

On first successful enrollment, the app creates a non-exportable signing key in Android Keystore and registers the public key with Kor Service.

Device record includes:

```text
device_id
subject_id
organization_id
public_key
key_algorithm
app_instance_id
app_version
platform_version
push_registration_ref
created_at
last_seen_at
revoked_at
```

Do not use IMEI, IMSI, SIM serial or other persistent hardware identifiers.

## Device-bound high-value actions

Selected actions MAY require a device signature over a server challenge, for example:

- accepting a sensitive Task Offer;
- presenting a holder-bound mandate;
- redeeming a high-value mandate;
- changing high-impact notification/escalation preferences.

Play Integrity may be used as an additional risk signal online. It MUST NOT replace user authentication, authorization, mandate signature verification or organization policy.

## Biometrics

The app MAY require Android biometric/device-credential confirmation before displaying or using a sensitive mandate. Biometric data never leaves the OS biometric subsystem and is not collected by the app.

## Lost/stolen device

Server-side device revocation stops new online tokens/mandates and marks the device untrusted. Remote deletion is best-effort on next connectivity; documentation MUST NOT promise immediate deletion from a device that remains offline.

Short mandate expirations, holder binding and limited local retention reduce offline exposure.

## IK authority alignment

Device/session authentication is an input to IK receiver admission, not a substitute for it. A human action crossing a system boundary carries the authority claims required by the target Profile; the receiver validates those claims and authorizes locally.

Kor MUST NOT infer that a device registered to a user is authorized for every Profile, Orgo organization or mandate scope.


---

<!-- Source: 08_AVAILABILITY_AND_EKOH.md -->

# Availability, Qualification and EkoH

## Goal

Kor lets people voluntarily declare when/how they may be contacted for relevant coordination and helps present contextual qualification decisions without creating a universal ranking of people.

## Ownership

By default, the availability declaration is Kor-owned human preference state. If another owner is configured, that explicit contract takes precedence.

When availability must cross a system boundary, Kor publishes the committed change through an IK Profile such as `kor.availability.changed/1.0.0`. The outbound Event describes a fact already committed by Kor.

## Availability model

```text
availability_id
subject_ref
starts_at
ends_at
categories[]
area/coarse geography policy?
contact/channel preferences
constraints?
version
updated_at
```

Availability is voluntary and revocable. “Available” does not mean “assigned,” “qualified” or “authorized.”

## Qualification context

Qualification is evaluated against a precise context:

```text
requested role/task
owner/domain
organization
location/context if relevant
required credentials
safeguarding constraints
EkoH domain/context
policy version
```

## Inputs

Possible inputs include:

- user availability;
- validated credential references;
- explicit role requirements;
- EkoH contextual expertise signals;
- distance/area constraints where consented;
- current workload or scheduling projections if authorized;
- organization policy;
- declared preferences.

No input becomes a global personal score.

## EkoH contract

EkoH is contextual. Every lookup/use includes the requested domain/context and policy purpose. Kor preserves the distinction between:

1. the EkoH signal;
2. credential facts;
3. policy evaluation;
4. final owner decision;
5. human explanation.

Absence of an EkoH signal does not imply failure unless policy explicitly requires it.

## Cross-system interactions

Kor does not invent a parallel EkoH transport protocol. If a boundary uses IK, requests/results use the admitted owner Profile or artifact/reference contract. Kor renders only the information the human is permitted to see.

## Candidate selection

Selection/ranking must be explainable in contextual terms. Example reasons:

```text
available during required window
credential X valid
EkoH context Y meets policy threshold
within consented area
role preference matches
```

Hidden moral/reputation ranking is prohibited.

## Sensitive roles

For safeguarding, regulated or high-risk roles, policy may require multiple independent inputs and explicit owner approval. Kor’s UI shows unmet requirements before acceptance where feasible.

## Revalidation

Before a consequential assignment/response is admitted, the owner/Profile can require fresh checks. Cached/offline qualification is labeled with its freshness and does not silently become current online validation.

## Privacy

Kor stores/discloses the minimum qualification material required for the decision. Full credential portfolios are not propagated to relays or unrelated participants.


---

<!-- Source: 09_DISPATCH_AND_TASK_OFFERS.md -->

# Dispatch and Task Offers

## Principle

A Task Offer is a human-facing offer concerning owner-domain work. It is **not** an Orgo Task status and is not a standalone Kor authority state machine.

The canonical cross-system pattern uses IK Profiles and Orgo-owned assignment state.

## Offer publication

```text
Orgo/dispatch owner commits offer context
      ↓
IK event: orgo.task.offer.published/1.0.0
      ↓
Kor receives Profile-aware interaction
      ↓
Korio projection: task_offer
      ↓
Android / email / Markdown / relay
```

Because it is an IK Event, publication describes a fact already committed by its publisher.

## Human response

```text
person chooses Accept/Decline
      ↓ explicit confirmation
Kor builds IK command
profile: orgo.task.offer.respond/1.0.0
causation_id: published offer interaction id
correlation_id: offer/work correlation
idempotency_key: stable logical response key
      ↓
Orgo admits command
      ↓
assignment race/policy transaction
      ↓
Receipt and/or assignment Event
      ↓
Kor projection updates
```

## Required human facts

A Task Offer projection should show, as authorized:

- concise purpose;
- task/context reference;
- requesting organization/role;
- acceptance deadline;
- execution deadline/milestones;
- location/travel expectations;
- resources/contacts;
- required credentials/mandate constraints;
- expected evidence;
- compensation/expense terms if applicable;
- consequences of acceptance;
- current sync/admission state.

## Acceptance deadline vs execution deadline

These are distinct. Kor MUST render them separately and avoid language that implies work is complete merely because an offer was accepted.

## Race safety

Multiple people may receive the same or competing offers. Orgo/owner resolves assignment atomically according to its domain policy. Kor cannot declare a winner from local timestamps.

A client that pressed Accept offline shows **Queued** until admitted. If another assignment wins, the losing interaction reconciles to rejection/conflict and the UI explains that the task was no longer available.

## Decline

Decline is also a new IK command where the owner needs the decision. Reason is optional unless policy requires it and should use minimum disclosure.

## Expiry

Expired offers become non-actionable in Kor. An offline response made before local expiry can still be rejected by the owner if authoritative time/policy says it was too late.

## Re-offer

A re-offer is a new committed owner fact and therefore a new IK interaction, even if it concerns the same Task. It can share correlation/subject references.

## Email

Email reply syntax (`ACCEPT`, `DECLINE`) maps deterministically to the same response Profile. SMTP Message-ID is evidence/thread metadata; IK causation points to the canonical offer interaction.

## No DispatchOffer shadow authority

Kor may maintain projection/delivery status for offers, but it does not maintain an independent canonical `DispatchOffer.ACCEPTED` state that competes with Orgo assignment.


---

<!-- Source: 10_MANDATE_QR.md -->

# QR Mandate Presentation

## Purpose

Kor can display and scan QR presentations that help a person prove or inspect scoped authority in the field.

The QR is a **presentation mechanism**, not an independent Kor authority model.

## Authority source

The underlying authority comes from the relevant IK Profile/domain policy and referenced credential/artifact/issuer material. The receiver/verifier authenticates, validates, authorizes and admits locally.

## Presentation design

Canonical Kor schema: [`../schemas/mandate-presentation.schema.json`](../schemas/mandate-presentation.schema.json).

A presentation may bind:

```text
presentation_id
interaction_ref?
subject/holder reference?
authority context
issuer/proof material
credential/artifact refs
scope summary
valid-from / valid-until
offline verification metadata
human display fields
```

## Minimum disclosure

The QR should disclose only what the verifier needs for the requested operation. Prefer yes/no scoped proofs or references over full credential portfolios where feasible.

## Holder binding

High-value mandates should bind to a subject/device/holder verification method appropriate to policy. A copied QR screenshot must not automatically grant the same authority to another person.

## Online verification

Online verification can check:

1. syntax/version;
2. signature/proof integrity;
3. issuer/trust;
4. holder binding;
5. validity interval;
6. requested scope;
7. current revocation/redeem state;
8. required owner/Profile policy;
9. artifact integrity when referenced.

A successful presentation verification still does not mutate owner-domain state unless an explicit command/redeem interaction is performed.

## Offline verification

Offline mode uses cached trust/policy/revocation material and returns a reduced-assurance state when current remote facts cannot be confirmed.

```text
VALID_OFFLINE_UNCONFIRMED
```

must never be displayed as equivalent to `VALID_ONLINE`.

## Redeem / exercise

If exercising a mandate changes authoritative state (single-use pickup, handoff, access grant), Kor creates the appropriate IK command under the domain Profile. The owner performs the transition and returns Receipt/Event/state.

```text
scan/present
  ↓ local verification
explicit exercise action
  ↓ IK command with authority claims/proofs
owner admission + redeem
  ↓ confirmation Event/Receipt
Kor display update
```

## Printed QR

Printed presentations are supported when policy permits. They require bounded validity and a verification model appropriate to inability to update the paper after issuance.

## QR contents

Compact CBOR/COSE or URI/reference encodings may be used by versioned signing profiles. The QR payload MUST identify its version and verification method. Unknown security-critical versions fail closed.

## Privacy and accessibility

Kor provides non-visual text describing what the QR authorizes and its expiry. QR scanning is never the only accessible path when an alternative verification method is required by policy/accessibility needs.


---

<!-- Source: 11_EXECUTION_EVIDENCE.md -->

# Execution Evidence and Checkpoints

## Principle

A Task reaching a particular Orgo state does not automatically prove that a real-world outcome occurred. Kor captures evidence material and checkpoint observations while preserving owner and epistemic boundaries.

## Evidence material

Possible classes:

- photo/video/audio where policy permits;
- document/file;
- QR verification/exercise record;
- signed receipt;
- human observation/answer;
- measurement;
- location sample within a consented session;
- timestamp/device capture metadata;
- external owner artifact reference.

## Local draft lifecycle

```text
capture
  ↓
local immutable bytes/digest + metadata
  ↓
EvidenceDraft
  ↓ upload/owner storage when possible
ArtifactRef
  ↓
IK command under relevant owner Profile
  ↓
owner intake / validation / downstream processing
```

Kor does not label material as validated Kristal knowledge merely because capture/upload succeeded.

## Artifact integrity

Files are hashed, type/size checked and stored/uploaded according to owner policy. Artifact references record integrity metadata where supported. Locators never embed credentials.

## Expected evidence

Work projections may list required/optional evidence derived from owner policy. Kor can block a local “submit completion” action when mandatory local fields are absent, but final admission remains the target owner's responsibility.

## Immutable checkpoints

When a real-world checkpoint is recorded, preserve immutable event/evidence identity and source digests. Corrections are new records/interactions linked causally; do not rewrite signed historical evidence silently.

## Completion flow

```text
human captures required evidence
→ artifacts uploaded/referenced
→ IK command orgo.work.status.submit or orgo.evidence.submit
→ Orgo validates/admit domain transition
→ committed owner state
→ IK Receipt/Event
→ Kor updates human projection
```

## Kristal boundary

If evidence enters an epistemic workflow, use the established IK/Da'at/Kristal path. Kor preserves raw source provenance and `ArtifactRef`s; it does not bypass epistemic admission.

## Offline

Offline capture remains local with integrity metadata. Submission is queued as a pending IK interaction. UI distinguishes **captured locally** from **received by owner** and **accepted/validated**.


---

<!-- Source: 12_LOCATION_SHARING.md -->

# Location Sharing

**Status:** target specification.

## Principle

Location sharing is **task-scoped, explicit and time-bounded**. The application is not a general tracker.

The user should understand:

```text
who can see location
why it is needed
which task it relates to
when sharing starts
when it stops
whether precise or approximate location is required
```

## Android approach

Avoid `ACCESS_BACKGROUND_LOCATION` in the complete design. When live task tracking is needed, the user starts a visible **location foreground service** from the task screen while the app is in use. Android then shows an ongoing notification and the user can stop sharing.

Required platform capabilities are expected to include:

```text
ACCESS_COARSE_LOCATION and/or ACCESS_FINE_LOCATION
FOREGROUND_SERVICE
FOREGROUND_SERVICE_LOCATION
```

The exact manifest is implementation authority when source exists.

## Session model

```text
location_session_id
task_id
subject_id
device_id
started_at
stopped_at?
precision_policy       COARSE_ALLOWED | PRECISE_REQUIRED
sampling_policy
viewer_policy
retention_policy
purpose
status                 ACTIVE | STOPPED | EXPIRED | REVOKED
```

Starting a session must be a deliberate UI action. Assignment alone does not start tracking.

## Visibility

Owner/domain policy specifies viewers, typically:

- assigned coordinator/dispatcher;
- explicitly authorized team members;
- no general organization-wide map unless policy grants it.

The app must not expose exact live location through push notification text.

## Precision

Prefer coarse/balanced accuracy when enough. Use high accuracy only when the Task really depends on it, for example a difficult pickup/handoff point. User denial of precise location should degrade gracefully where policy permits.

## Sampling and battery

Sampling is adaptive:

- lower frequency when stationary;
- balanced-power fused location by default;
- higher frequency only during short active transport where operational value justifies it;
- upload batches when safe;
- stop immediately on task/session termination.

The system should communicate stale timestamps clearly; a map point is never assumed current without its observed time.

## Offline

While disconnected, a started session may keep a bounded encrypted local track if the user was told this will happen. On reconnect, policy determines whether to upload:

- all retained samples;
- reduced/derived checkpoints;
- nothing, if the session was configured live-only.

Offline upload must preserve original observation timestamps.

## Derived events

Kor Service MAY derive operational events such as:

- entered pickup geofence;
- arrived near destination;
- stopped sharing.

If published across systems, a derived fact is emitted as an IK Event only after the publisher has committed the observation/session fact locally. It remains evidence/projection, not automatic Task completion.

## Retention

Default target policy:

- raw high-frequency samples: shortest practical period, suggested maximum 24 hours after task completion unless a documented use requires more;
- derived operational checkpoints: may remain with Task evidence according to Work retention policy;
- user can see active session and recent collection status.

Production deployment must set actual retention by law, organization policy and documented purpose.

## Play policy implications

Google Play restricts background location to core use cases. The foreground-service design deliberately avoids permanent background tracking. Any later introduction of `ACCESS_BACKGROUND_LOCATION` requires a new ADR, policy review, prominent disclosure, Play declaration/review and updated Data Safety documentation.


## IK boundary

Location samples remain Kor-owned session data unless an explicit owner contract says otherwise. Cross-system publication uses an admitted Profile such as `kor.location.session.changed/1.0.0` or an owner-specific Profile. Consequential domain effects require their own command; merely sharing location cannot silently complete work.


---

<!-- Source: 13_NOTIFICATIONS_AND_CALLS.md -->

# Notifications, Alerts and Calls

## User choice

Kor respects notification preferences, quiet modes and organization policy while allowing explicitly configured urgent escalation. Channel selection never changes canonical interaction meaning.

## Channels

- in-app surfaces;
- Android notifications;
- email;
- local relay indication;
- server/provider voice call where policy allows.

FCM or provider push is a wake-up/delivery hint, never canonical state.

## Notification identity

Notification IDs are device delivery identities. They reference `projection_id`/IK `id`; they do not replace them.

## Actions

Inline notification actions map through the same Profile-specific action builder as in-app actions. A button cannot directly mutate Orgo or other owner state through provider callback semantics.

## Calls

Voice escalation may render a Korio summary and collect a narrowly defined response. Provider DTMF/speech results are transport input that must be deterministically mapped to a new IK interaction before any domain effect.

## Escalation

Escalation policy can consider urgency, delivery failures, response deadline and explicit preferences. It MUST NOT infer that someone declined merely because one channel failed.

## Delivery facts

Push delivered/opened, call answered and email accepted are Kor transport facts. None is equivalent to Task Offer acceptance or owner-domain completion.


## Attention and interruption — 0.7 runtime

Notification delivery is derived from explicit attention/interruption policy, not from a generic numeric engagement score. Importance and interruption are distinct. An owner item may be `required` but only `notify`, or `safety_critical` + `interruptive` where policy permits.

Cross-World notification/attention must reveal only the minimum safe context until the app switches to the source World and revalidates authorization/revision.

Repeated low-level updates from the same owner incident/project SHOULD be coalesced by grouping/revision so Kor does not create alert fatigue. Coalescing must preserve the highest active attention class, acknowledgement requirement and expiry/deadline.

Opening a notification marks only presentation/open state. It never acknowledges or completes an owner obligation unless the user executes an explicit mapped action.


---

<!-- Source: 14_EMAIL_INGRESS.md -->

# Email Transport, Ingress and Offline Import

## Native Korio email

A Korio projection can be rendered as Markdown/plain/HTML and delivered by SMTP/MIME. The recipient may read it in email, reply under the permitted action grammar or open the same referenced **IK interaction** in Kor.

## Ordinary inbound email

Ordinary email is preserved first as an immutable `EmailArtifact`/source reference. Classification or explicit user action may then create a new Profile-specific IK interaction.

Ambiguous text is never silently promoted to a privileged command.

## Reply path

```text
email reply
→ source/auth/thread validation
→ resolve original IK interaction/projection
→ parse allowlisted action syntax
→ build new IK envelope
→ queue/transmit
→ owner admission/reconciliation
```

Repeated provider delivery must not create repeated logical effects.

## Android share/open

Shared files/`mailto`/open intents enter a preview screen showing what will be submitted, target context and privacy impact before a new interaction is created.

## Offline import

Files/messages imported offline retain source digests and local status. Any cross-system action becomes a `PendingInteraction`, not a legacy Kor Local Command.

## Safety

- no consequential GET links;
- no authority inferred from sender address alone;
- preserve transport authentication evidence without overclaiming it;
- malware/type/size checks for attachments;
- minimum disclosure;
- explicit Profile mapping for actions.


---

<!-- Source: 15_OFFLINE_AND_SYNC.md -->

# Offline and Synchronization

## Objective

Kor remains useful without Internet while preserving canonical IK and owner-domain semantics. Offline capability is extensive; offline authority is never implied merely by local availability.

## Local package

Kor may cache, under policy and storage limits:

- Korio projections/renderings;
- complete IK envelopes/protocol records needed for current work;
- owner-domain projections (Task/Case/assignment summaries);
- semantic neighborhoods and labels;
- authorized artifact bytes plus `ArtifactRef` metadata;
- trust bundles/revocation snapshots;
- user availability/preferences;
- mandate presentations;
- local relay peer/session metadata;
- pending interactions;
- evidence drafts/upload state.

Each cached object records version, source, freshness and authorization metadata sufficient to avoid presenting stale data as current truth.

## Pending interaction queue

An offline human action that will cross a system boundary is converted into a complete IK envelope as early as practical and stored in a Kor queue.

Canonical schema: [`../schemas/pending-interaction.schema.json`](../schemas/pending-interaction.schema.json).

```text
local_queue_id
IK envelope
created_at_local
transport_state
attempt_count
next_attempt_at
last_transport_id?
last_ik_receipt?
last_error?
```

The queue metadata is Kor-owned. The envelope is governed by IK/Profile semantics.


## Offline owner-action references

For a `kor.surface/1.1` `owner_action`, Android may queue the already-declared `{surface_id, owner_action_ref}` locally when Internet is unavailable. This queue is Kor-local UX/transport state and is encrypted at rest. It is deliberately **not** a client-authored IK envelope.

When connectivity returns, Kor sends the reference to the Kor Service. The trusted deployment binding resolves the current owner surface and authenticated principal into the complete canonical IK interaction, validates it, and enters the normal interaction queue. The client then tracks transport, admission and outcome separately. A stale/deleted surface or undeclared action is rejected rather than guessed.

## Stable identity and idempotency

Retries reuse the same semantic interaction and required `idempotency_key`. Kor MUST NOT create a new logical effect simply because a network attempt timed out.

Where IK Reliable semantics apply, request fingerprinting follows the canonical IK algorithm/profile. Kor-specific local queue metadata is excluded from semantic fingerprinting.

## Local state language

The UI distinguishes at least:

- **Saved locally** — data exists only on this device;
- **Queued** — a valid interaction is waiting for transport;
- **Relayed locally** — a local transport accepted the package;
- **Sent** — a transport attempt completed sufficiently to await protocol result;
- **Accepted** — IK receiver admitted/accepted according to the Receipt semantics;
- **Rejected** — receiver rejected/admission failed;
- **Confirmed** — authoritative owner-domain state/event confirms the relevant result;
- **Conflict** — replay/admission/domain reconciliation requires human or owner resolution;
- **Failed** — no automatic safe continuation remains.

`Accepted` is never shown as `Completed` by default.

## Synchronization directions

### Pull / projection refresh

Kor refreshes:

- owner-domain projections;
- new IK Events/Receipts relevant to the subject;
- Korio projections;
- semantic packages;
- artifact availability;
- trust/policy bundles;
- transport delivery state.

### Push / interaction emission

Kor transmits pending IK interactions through the configured boundary adapter. Consequential commands use explicit target and authority material required by their Profile.

## Relay synchronization

When Internet is unavailable, a Kor Relay may transport complete pending IK envelopes and their Korio projections between authorized participants.

Relay receipt means only that the relay accepted/forwarded transport data. It does not mean the target IK participant accepted the interaction.

A later Internet-connected node may forward the same canonical envelope. Dedupe relies on interaction identity/idempotency rather than rewriting the request.

## Conflict model

Kor does not resolve another owner's mutable state by last-write-wins.

Examples:

- two offline users accept one Task Offer → Orgo admits at most the allowed assignment effect; losing clients reconcile to authoritative result;
- expired offer accepted offline → target may reject due to Profile/domain time policy;
- mandate revoked while offline → local display remains `VALID_OFFLINE_UNCONFIRMED`; online owner may reject;
- stale task revision → target may return conflict/current revision; Kor refreshes and explains;
- idempotency key reused with changed semantic request → surface IK idempotency conflict.

## Ordering

Kor may maintain transport ordering and local timestamps for UX, but canonical causality uses IK `causation_id`/`correlation_id` and Profile-defined ordering rules.

Local hybrid/logical clocks MAY assist deterministic UI ordering or relay queues; they MUST NOT replace IK causation or owner-domain revisions.

## Offline authority

A cached credential/trust bundle can support local verification under explicit policy. It does not make unknown revocation/global state magically current.

If a deployment permits genuinely delegated local authority, the authority claim and scope must be expressible and verifiable under the relevant IK Profile/domain contract. “The phone was offline” is never sufficient authority.

## Evidence offline

Evidence capture stores immutable local source bytes/digests and metadata before upload where possible. Later submission references those artifacts through the proper owner/Profile contract. A local image/file is evidence material, not automatically a validated Kristal assertion.

## Deletion and retention

Logout/account removal clears or cryptographically renders inaccessible user-scoped caches according to policy. Relay caches expire aggressively unless explicit operational policy requires longer retention.


## Freshness-aware offline projection — 0.7 runtime

Offline availability and freshness are separate. A surface may be cached and readable while no longer being current enough for a safe operational action. The 0.7 runtime uses owner revision/freshness metadata and explicit local presentation states.

```text
cached + fresh    → normal offline reading/actions allowed by policy
cached + aging    → show age where material
cached + stale    → warn; restrict actions according to owner policy
cached + expired  → do not execute consequential action unless an explicit offline delegation permits it
freshness unknown → state uncertainty; never imply online-current
```

Local `seen`/`dismissed` state binds to a revision token. A newly synchronized revision can re-enter attention even if the same `surface_id` was previously seen or dismissed.

Capture blocks use durable local drafts. Photo/audio/file/location capture follows:

```text
local encrypted draft → queue → upload/relay → owner artifact/reference → owner outcome
```

Kor must preserve the distinction between local capture, transfer, admission and owner attachment/verification. Optional media prefetch may degrade under resource constraints; pending actions/evidence may not be silently evicted.


---

<!-- Source: 16_SEMANTIC_DELIVERY.md -->

# Semantic Delivery and SemantiK Architect

## Decision

Kor is **semantic-first but not heavy-runtime-first**.

Human semantic context is derived from canonical IK interactions, authorized owner-domain projections and semantic services. Kor does not create a second canonical operational graph.

Complementary Kor-owned outputs include:

1. **semantic package** — bounded concepts, relations, provenance/artifact refs, policy tags, action refs and salience inputs;
2. **Markdown/text rendering** — complete low-bandwidth human meaning;
3. **optional HTML rendering**;
4. **Korio projection package** — structured human projection referencing the canonical IK interaction.

SemantiK Architect remains upstream/server-side by default for heavy semantic/language realization. Kor Android contains the complete lightweight navigation/runtime needed by the product.

## Why

- natural navigation without heavy NLP on every device;
- predictable offline/battery behavior;
- complete human-readable email/Markdown path;
- one canonical interaction/context can project to multiple human surfaces;
- provenance/versioning remains attached to projections;
- no visual graph becomes a hidden authority or query language.

## Mobile semantic package

Illustrative fields:

```json
{
  "package_id": "sha256:...",
  "interaction_refs": ["ik:01..."],
  "owner_refs": ["orgo:task/..."],
  "content_version": "...",
  "policy_version": "...",
  "language": "fr-CA",
  "focus": "concept:delivery",
  "concepts": [
    {"id":"concept:delivery","labels":{"fr-CA":"livraison"},"kind":"action"}
  ],
  "relations": [
    {"from":"concept:pickup","kind":"before","to":"concept:delivery","artifact_refs":["..."]}
  ],
  "salience": [
    {"concept_id":"concept:pickup","score":0.82,"explain_ref":"..."}
  ],
  "renderings": {
    "markdown_ref":"sha256:...",
    "plain_ref":"sha256:..."
  }
}
```

Coordinates are absent because layout is local presentation state.

## Natural constellation

The user navigates by focus and authorized neighborhood. Salience means useful-to-display, not truth, authority or moral worth. Reader/permission policy applies before display.

## Critical instructions

Decision/safety-sensitive interactions retain a complete versioned structured/text rendering. The user must not need to reconstruct critical meaning from spatial layout.

A rendering change that affects human meaning creates a new projection/content version and may invalidate stale cached renderings; it does not mutate the underlying IK interaction.

## Email relationship

The same Korio projection can produce concise `text/markdown` email. Low-bandwidth recipients receive sufficient human meaning without the whole semantic neighborhood.

## Kristal distinction

Kor semantic packages are presentation/navigation material. They are not Kristal assertions. Provenance uses explicit `ArtifactRef`/owner references and the established Da'at/Kristal boundary when epistemic processing is needed.

## On-device boundary

The complete Kor product does not require the full SemantiK Architect implementation on every phone. This is an architectural separation, not a deferred product phase: Android contains all local semantic navigation, caching, accessibility and rendering capabilities required by Kor, while heavy upstream semantic compilation remains owned by its service boundary.


---

<!-- Source: 17_DATA_MODEL.md -->

# Data Model

## Design rule

Kor persists human projections, transport state, device-local interaction state and Kor-owned preferences. It does not mirror owner databases as new canonical truth and does not duplicate the IK envelope schema under a Kor namespace.

## External canonical records

Kor treats these as external canonical contracts when used:

### IK Interaction Envelope

Canonical external record governed by IK `ik/1.1`.

Key fields used by Kor include `id`, `class`, `profile`, `source`, `target`, `subject`, `correlation_id`, `causation_id`, `idempotency_key`, `authority`, `data`, `artifact_refs`, `response`, `evidence` and extensions.

Kor generates bindings from the pinned IK contract rather than owning a forked schema.

### IK Receipt / QueryResult

External protocol records used to reconcile admission/query outcomes. Kor stores them as received records plus indexes, not as Kor-defined replacements.

### ArtifactRef

External boundary reference to owner-defined artifacts.

## Kor-owned entities

### OwnerSurfaceProjection cache

Kor stores a mobile projection record for owner-defined pages/navigation without taking ownership of the underlying object or navigation semantics. Executable contract: `schemas/owner-surface.schema.json` accepts backward-compatible `kor.surface/1.0`, `kor.surface/1.1` and `kor.surface/1.2`. The 1.2 form adds adaptive blocks, revision/freshness, interruption policy and capability metadata while preserving owner identity/authority.

```text
surface_id
surface_specversion
owner.system                 # konnaxion | orgo
owner.surface_ref
owner.deep_link?             # HTTPS only
audience.subject_ref
world.world_ref
world.title
navigation.destination_ref
navigation.stable_key?
navigation.label / icon? / group?
navigation.order
navigation.primary / primary_candidate?
navigation.parent_surface_ref?
presentation.title / announcement? / body?
attention?                   # explicit owner signal, not inferred domain truth
promotion?                   # eligible placements + bounded owner weight
continuation?                # resumable/progress/target
primary_action?              # navigate | owner_deep_link | owner_action
secondary_actions[0..4]
stats[0..4]
items[0..40]                 # item-level attention/promotion optional
created_at
expires_at?
```

`owner.surface_ref`, `world.world_ref` and `navigation.destination_ref` remain owner references. Kor may rank eligible presentation content for the phone but does not mint substitute domain identities. Primary navigation stays owner-derived/stable. `owner_action_ref` is only a declared capability: Kor queues the reference locally and the approved owner/IK binding must build and validate the canonical interaction before transport.


### Proposed OwnerSurfaceProjection additions — `kor.surface/1.2`

The 0.7 runtime adds presentation/adaptation metadata without changing canonical owner identity or authority. Conceptual additions:

```text
revision                         # owner-comparable revision token
updated_at
intent?                          # understand | learn | create | choose | act | coordinate | review | publish

freshness?
  observed_at?
  stale_after?
  expires_at?
  policy                         # informational | operational | safety_sensitive

attention?
  class                          # safety_critical | required | due | assigned | resumable | changed | pinned | optional
  reason?
  due_at?
  badge?

interruption?
  level                          # none | passive | notify | priority_notify | interruptive
  allowed_cross_world
  requires_acknowledgement
  expires_at?
  reason?

dismissal_policy?
  mode                           # forbidden | dismiss | snooze
  max_snooze_until?

blocks[]
  block_id
  kind                           # announcement/action/stats/list/checklist/form/capture/evidence/timeline/map/compare/discussion/media/relationship/status
  title? / summary?
  owner/artifact refs?
  actions[]?
  revision?
  fallback_text? / fallback_surface_ref?
  capability_requirements[]?
  accessibility?
```

`blocks[]` are semantic presentation primitives, not canonical owner object types. Unsupported critical blocks must have a safe fallback or fail closed for consequential actions.

### LocalUxState

Encrypted device-local presentation history, never an owner-domain record:

```text
key = surface_id
last_opened_at?
last_seen_at?                  # existing 0.6 compatibility
visit_count
pinned
dismissed_until?              # existing 0.6 compatibility
unfinished

# 0.7 runtime
seen_revision?
dismissed_revision?
snoozed_revision?
snoozed_until?
last_block_ref?
```

The Room row key is `SHA-256(surface_id)` so the plaintext surface identifier is not exposed as the local database primary key; the logical key and UX values remain inside the encrypted payload.

It may influence attention ordering and restoration only. In the 0.7 runtime, local attention state is revision-bound so a changed owner revision can reappear. It never changes permissions, deadlines, assignment, admission or outcome; local opening/dismissal never counts as owner acknowledgement.

### PendingOwnerAction

Offline-safe request to execute an action already declared by the current owner surface:

```text
local_queue_id
surface_id                     # encrypted request payload
owner_action_ref               # encrypted request payload
transport_state
admission_state
outcome_state
remote_interaction_id?
attempt_count
```

The device does not invent an IK envelope. The trusted server binding resolves the declared action into a canonical interaction and validates it before submission.

### KorioProjection

```text
projection_id
projection_specversion
interaction_ref
protocol_record_ref?
audience
presentation
human_timing?
actions[]
renderings[]
semantic_package_ref?
projection_digest?
created_at
expires_at?
```

`interaction_ref.id` points to the canonical IK interaction. Projection fields are optimized for human presentation and may vary by audience/locale.

### KorioRendering

```text
rendering_id
projection_id
media_type
locale
profile_version
content_ref or inline_content
digest
created_at
```

Rendered text is reproducible where practical. Security-sensitive renderings include the facts needed for a safe decision.

### PendingInteraction

```text
local_queue_id
ik_interaction_id
canonical_envelope_json
request_fingerprint?
created_at_local
transport_state
attempt_count
next_attempt_at?
last_delivery_id?
last_receipt_json?
last_error_code?
```

The envelope remains canonical IK shape. Local state is outside the envelope.

### KorDeliveryReceipt

```text
delivery_id
channel
projection_id?
ik_interaction_id?
accepted_at_transport?
delivered_at_transport?
peer_or_provider_ref?
digest?
metadata
```

This is not an IK Receipt.

### EmailArtifact

```text
email_artifact_id
raw_source_ref or bytes_digest
message_id
received_at
mime_inventory
trusted_auth_observations
interaction_id?
projection_id?
artifact_refs[]
```

Raw mail/source references are preserved for provenance according to privacy policy.

### RelaySession

```text
relay_session_id
host_device_id
network_session_ref
created_at
expires_at
policy_version
trust_bundle_version
participant_count
transport_state
```

No business authority is implied.

### RelayDelivery

```text
delivery_id
relay_session_id
sender_device_ref
recipient_scope
payload_type
payload_digest
ik_interaction_id?
projection_id?
accepted_at
forwarded_at?
```

### AvailabilityDeclaration

Kor-owned when configured as the availability authority:

```text
availability_id
subject_ref
starts_at
ends_at
categories
area_policy?
constraints?
version
updated_at
```

Changes published externally become IK Events under the applicable Profile.

### SemanticPackage

```text
package_id
package_version
content_digest
focus_concepts[]
concepts[]
relations[]
labels
salience_inputs
policy_tags
artifact/provenance refs
action refs
created_at
expires_at?
```

Coordinates/layout are local presentation state, not canonical semantic data.

### MandatePresentation

```text
presentation_id
subject_ref?
interaction_ref?
authority_context
credential_or_artifact_refs[]
proof_material
scope_summary
validity_summary
offline_verification_metadata
human_display
```

The presentation does not own the authority semantics.

### AdaptiveCaptureDraft — 0.7 runtime

A generalized local-first draft may back `capture` and `form` blocks before an owner-specific interaction/artifact is built.

```text
draft_id
surface_id / block_id
owner_action_ref?
field_values?
local_artifacts[]
location_sample?
created_at / updated_at
source_revision
submission_state
```

This is device-local UX state. Submission still resolves through the owner contract/Profile; draft existence never implies owner receipt.

### EvidenceDraft

```text
evidence_draft_id
subject_ref
local_artifacts[]
captured_at
capture_context
intended_profile
upload_state
artifact_refs[]
```

### LocationSession

```text
location_session_id
subject_ref
purpose
starts_at
ends_at
precision_policy
visibility_policy
state
last_sample?
```

Kor owns the user-controlled session experience unless an explicit owner contract says otherwise.

### DeviceRegistration

```text
device_id
subject_ref
public_key_ref
push_token_ref?
registered_at
last_seen_at
security_state
```

Device registration does not by itself grant owner-domain authority.

## Relationships

```text
IK Interaction 1 ── * KorioProjection
KorioProjection 1 ── * KorioRendering
IK Interaction 1 ── 0..1 PendingInteraction(local)
KorioProjection 1 ── * KorDeliveryReceipt
RelaySession 1 ── * RelayDelivery
SemanticPackage * ── * ArtifactRef / interaction refs
EvidenceDraft 0..* ── * ArtifactRef after upload
```

## No duplicated canonical fields

Kor MAY index copies of `profile`, `subject`, `correlation_id`, deadlines or domain refs for query performance. Such columns are derived indexes. The original IK record/owner projection remains the source of meaning.

## Schema evolution

Kor-owned schemas use their own semantic versions. IK schema/Profile versions remain externally pinned. Database migrations MUST preserve references to canonical IK IDs and owner-domain IDs.


---

<!-- Source: 18_SECURITY_THREAT_MODEL.md -->

# Security and Threat Model

**Status:** normative target.

## Security objectives

Protect:

1. Orgo authorization and tenant separation;
2. mandate authenticity, scope and non-replay properties;
3. sensitive offline data on lost/stolen devices;
4. user location and vulnerable-person information;
5. integrity of task/evidence synchronization;
6. notification/call channels from spoofing and abuse;
7. audit provenance without creating a surveillance system.

## Trust boundaries

```text
Android app ↔ Android OS/Keystore
Android app ↔ Kor Service
Kor Service ↔ Orgo
Kor Service ↔ EkoH/Konnaxion
Kor Service ↔ SemantiK Architect
Kor Service ↔ push/voice/email providers
Verifier app/web ↔ Kor Service
Kor Service/Orgo ↔ Kristal references
```

Every crossing has authentication, authorization, validation and bounded payload requirements.

## Major threats and controls

### QR forgery

**Threat:** attacker invents or edits a mandate.  
**Controls:** COSE signature; trusted issuer keys; canonical claims; no “valid” UI before crypto verification.

### QR screenshot/copy replay

**Threat:** valid QR copied and reused.  
**Controls:** short expiry; holder binding; single-use online redeem for high-value action; bounded use count; verifier receipts; risk-based online requirement.

### Revoked credential used offline

**Threat:** offline verifier has stale revocation data.  
**Controls:** explicit `VALID_OFFLINE_UNCONFIRMED`; max revocation-snapshot age; high-value scopes require online; short expiry.

### Stolen phone

**Threat:** cached tasks/mandates/evidence exposed.  
**Controls:** device lock expectation; app re-auth/biometric for sensitive surfaces; Keystore-protected encryption; local retention limits; device revocation; short mandate expiry; optional screenshot restriction for restricted screens.

### Cross-tenant cache leak

**Threat:** user switches organizations/accounts and sees another tenant's data.  
**Controls:** hard account+organization partitioning; separate DB/encryption context where feasible; purge/lock on logout; tests for account switching.

### Token theft

**Threat:** auth token extracted from queue/log/backup.  
**Controls:** tokens never embedded in commands; secure credential store; redact logs; Android backup policy reviewed; short-lived access tokens and revocation.

### Push spoofing / sensitive push leakage

**Threat:** fake or lock-screen notification reveals private content.  
**Controls:** push contains opaque event/object IDs; app fetches authorized state; notification preview privacy setting; provider authentication.

### Location abuse

**Threat:** tracking beyond a task or by unauthorized viewers.  
**Controls:** user-started session; visible foreground notification; viewer ACL; short retention; no permanent background-location permission by design; audit reads if required; no advertising/analytics use.

### Malicious email/attachment

**Threat:** HTML/script/malware or parser abuse.  
**Controls:** bounded MIME parsing; no trusted HTML rendering; file size/count limits; untrusted attachment handling; server malware scanning when available; content hashes.

### Offline pending-interaction replay/tamper

**Threat:** a queued IK interaction is altered, duplicated or replayed.  
**Controls:** encrypted queue; stable IK `id`; stable required `idempotency_key`; IK request fingerprint/conformance checks; origin authentication where required; owner authorization/revision checks; IK receipts and reconciliation.

### Compromised/rooted/emulated device

**Threat:** app instrumentation/key misuse.  
**Controls:** Android Keystore; app integrity checks for selected high-value actions; Play Integrity as risk signal; server-side authorization; do not rely on root detection as sole control.

### Malicious verifier

**Threat:** verifier harvests credentials or claims fake scans.  
**Controls:** minimum disclosure; credential expiry; verifier authentication for redeem; device/verifier signatures for higher-grade receipts; rate limits; privacy-preserving receipt fields.

### Server/provider outage

**Threat:** no online authorization/revocation/push.  
**Controls:** bounded offline packages and trust cache; explicit degraded state; alternate channels; no false success.


### Malicious Kor Relay / fake hotspot

**Threat:** an attacker hosts a network that looks like the intended field relay, modifies Korios, harvests credentials or invents assignments.  
**Controls:** join-QR session fingerprint; authenticated local handshake; integrity protection for portable IK records and Korio projections; selective credential disclosure; relay cannot broaden audience; relay host has no implicit business authority; authoritative effects are admitted only under the relevant IK Profile/owner policy.

### Local relay flooding / storage exhaustion

**Threat:** participant floods the relay with large or repeated Korios/blobs.  
**Controls:** authenticated sessions, per-session/per-device rate limits, maximum frame/blob size, bounded cache, quotas, content digest deduplication, coordinator kick/ban where authorized.

### Korio projection spoofing / authority confusion

**Threat:** an attacker fabricates a Korio-looking alert, role assignment or mandate presentation, or a UI mistakenly treats projection integrity as domain authority.  
**Controls:** bind each consequential projection to its IK interaction reference; verify portable IK material under its Profile/authority contract; treat Korio projection signatures only as projection/integrity evidence; authenticate transport as applicable; UI distinguishes self-asserted contributions, pending interactions, admitted instructions and owner-confirmed outcomes.

### Offline authority escalation

**Threat:** a disconnected participant uses network isolation to claim permissions they do not have.  
**Controls:** only authority material recognized by the applicable IK Profile/domain policy may authorize a privileged action; cached delegation/capability material is scope- and time-bounded; local UI labels verification freshness; relay membership never grants authority; unknown, expired or unsupported authority fails closed; later reconciliation never retroactively converts an unauthorized local action into an authorized one.


### Canonical-ID confusion

**Threat:** a transport `Message-ID`, relay delivery ID or Korio `projection_id` is mistaken for the canonical interaction identity.  
**Controls:** IK `id` is the sole canonical cross-system interaction identifier; transport/projection IDs remain namespaced local identities; logs, deep links and receipts carry both only with explicit field names.

### Receipt/status confusion

**Threat:** transport delivery, IK acceptance or a Kor-local render state is displayed as final business success.  
**Controls:** status taxonomy separates delivery, IK admission/acceptance, final IK receipt and owner-domain outcome; UI copy never maps `delivered`, `accepted` or `rendered` to an Orgo assignment or completed work unless the owner-confirmed result says so.

### Unsupported or downgraded Profile

**Threat:** a peer substitutes a weaker/older Profile contract, omits required authority/idempotency, or coerces Kor into a legacy interpretation.  
**Controls:** pin supported Profile IDs/versions; validate descriptor and payload schema; fail closed on unsupported authority requirements; legacy 0.3 objects enter only through explicit migration adapters and never silently become current interactions.

### Attention-class escalation/spoofing

**Threat:** untrusted presentation text, a local heuristic or a low-trust publisher marks optional content as critical/required to force interruption.  
**Controls:** attention class/interruption eligibility come only from the authorized owner projection/policy; Kor never infers criticality from words/color/clicks; publisher authorization and tenant/subject scope are validated; local signals can only order within safe classes.

### Dismissal bypass of required work

**Threat:** a local “hide” state suppresses a required/critical obligation.  
**Controls:** explicit owner dismissal policy; non-dismissible classes ignore/reject local dismiss; snooze is bounded/policy-driven; acknowledgement is a consequential owner/IK action; newer revisions invalidate prior dismissal unless policy explicitly preserves it.

### Stale-data action

**Threat:** cached instructions/maps/status are used after their operational validity window.  
**Controls:** owner revision/freshness policy, visible stale/expired state, action gating/revalidation for sensitive operations, clock-skew handling, no equation of cache presence with currentness.

### Adaptive-block downgrade

**Threat:** a client ignores an unsupported critical block and still enables the action.  
**Controls:** explicit safe fallback, supported-block negotiation where needed, fail closed for consequential paths when required meaning cannot be rendered.

### Capability/permission confusion

**Threat:** denied/unavailable camera, microphone or location capability is mistaken for completed evidence or silently replaced with lower assurance.  
**Controls:** required/preferred/optional capability policy; owner-defined fallback only; local capture/upload/admission/owner attachment states remain distinct.

### Cross-World disclosure

**Threat:** global attention reveals sensitive detail from another World/tenant.  
**Controls:** cross-World interruption is explicitly owner-policy-gated, minimal, privacy-safe and subject-scoped; tapping switches World and revalidates authorization before detail/action.

## Cryptographic requirements

- TLS 1.3 is preferred for Kor cloud/local secure channels; approved TLS 1.2 compatibility may be retained where required by platform/server policy.
- Do not invent ciphers/protocols.
- Private device keys are generated non-exportable in Android Keystore.
- Issuer signing keys live in server-side KMS/HSM-capable infrastructure, not application source or mobile app.
- Key IDs and validity intervals are versioned.
- Rotation keeps old verification keys until all valid credentials signed by them expire/revoke.
- Signed payloads use deterministic/canonical representation covered by test vectors.
- Hashes use SHA-256 or stronger approved equivalent.

## Play Integrity

Play Integrity may be requested at high-value online boundaries and bound to the request/action digest. It can help detect tampered app binaries or risky environments, but it is supplemental and must degrade according to policy if unavailable.

## Logging rules

Never log:

- access/refresh tokens;
- full QR credential payload by default;
- exact live location at info level;
- full email bodies/attachments;
- EkoH protected source details;
- vulnerable-person details.

Use stable opaque IDs and IK correlation IDs.

## Abuse controls

- rate limit verification/redeem endpoints;
- per-device and per-subject anomaly detection for rapid repeated redeems;
- provider-webhook signature verification;
- idempotency keys on all external side effects;
- lockout/throttling that avoids turning emergency access into an easy denial-of-service vector;
- admin tooling for issuer/device/mandate revocation.

## Security review gates

Production release requires:

- mobile static/dependency scan;
- API authz/tenant tests;
- QR crypto test vectors and independent review;
- lost-device/local-storage review;
- provider webhook verification tests;
- location privacy review;
- Data Safety SDK inventory;
- penetration test for public verifier/redeem endpoints before high-value use.

## Email-specific threats

| Threat | Required control |
| --- | --- |
| spoofed From/display name | trusted boundary SPF/DKIM/DMARC evidence + explicit identity policy; never trust display name alone |
| forged `Authentication-Results` | allowlist trusted `authserv-id` / ingress boundary |
| malicious MIME nesting/zip bomb | depth/size/decompression limits |
| tracking pixel / external resource | no automatic remote fetch during ingestion/rendering |
| HTML/script abuse | sanitize or prefer Markdown/plain; no active content execution |
| URL scanner triggers action | GET/deep link is navigation only; explicit authenticated mutation required |
| quoted text parsed as new ACCEPT | reply parser isolates new content and thread; ambiguous commands require confirmation |
| priority header abuse | treat as presentation hint only; canonical priority comes from policy/authority |
| attachment/source confusion | per-part digest/provenance and explicit content identity |


---

<!-- Source: 19_PRIVACY_AND_DATA_SAFETY.md -->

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


---

<!-- Source: 20_GOOGLE_PLAY_RELEASE.md -->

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


---

<!-- Source: 21_API_AND_INTEGRATION.md -->

# API and Integration Contracts

## API style

The Kor Service API is a human-layer API around projections, sync, transports and device-local workflow. It is not a replacement IK protocol endpoint and is not a generic Orgo write API.

Canonical OpenAPI: [`../openapi/kor-service.openapi.json`](../openapi/kor-service.openapi.json).

## Core API groups

### Projections

```text
GET  /v1/korios/{projection_id}
GET  /v1/interactions/{interaction_id}/projections
GET  /v1/sync/projections
```

Returns Kor-owned human projections and local/user-visible reconciliation status.

### Mobile owner-surface projections

```text
PUT    /v1/mobile/surfaces/{surface_id}   If-Match required; `0` creates
GET    /v1/mobile/surfaces/{surface_id}
DELETE /v1/mobile/surfaces/{surface_id}
GET    /v1/sync/mobile-surfaces
POST   /v1/mobile/surfaces/{surface_id}/actions
```

These records accept `kor.surface/1.0`, backward-compatible `kor.surface/1.1` and the adaptive `kor.surface/1.2` implemented by Kor 0.7. All three versions are **presentation projections of owner structure**, not a Kor-owned domain model. Each record preserves the owner system/ref, World ref/title, owner navigation destination, minimal presentation, optional attention/promotion/continuation metadata, dominant/secondary actions, up to four orientation stats and a bounded relevant-item list.

The publishing adapter must already have resolved visibility and permissions. Kor additionally scopes storage to the authenticated tenant/subject, requires optimistic revision on updates, and never interprets publication as owner-domain authorization or workflow completion. Only HTTPS external deep links are admitted by this contract.
`POST /v1/mobile/surfaces/{surface_id}/actions` accepts only an `owner_action_ref` already declared by the current stored surface. Kor does not accept a client-authored domain payload here. The trusted deployment binding builds a complete canonical interaction from the authenticated principal + current owner surface, then normal IK validation/idempotency/transport rules apply. If the binding is absent, the endpoint fails closed.

### Proposed `kor.surface/1.2` integration additions

The endpoint family can remain stable while the representation evolves. A 1.2 publisher would additionally supply, as applicable:

- owner revision and `updated_at`;
- freshness policy/time bounds;
- attention class and interruption/dismissal policy;
- semantic `blocks[]`;
- device capability requirements and safe fallbacks;
- optional grouping keys for attention-slot deduplication.

Publisher adapters remain responsible for owner-side visibility/permission decisions. Kor validates representation shape and subject/tenant scope, but it does not infer a permission from the presence of a block/action.


### Human actions / IK submission

```text
POST /v1/interactions
GET  /v1/interactions/{interaction_id}/status
POST /v1/sync/pending
```

`POST /v1/interactions` accepts a complete IK envelope conforming to the pinned IK baseline or a narrowly typed Kor action endpoint that deterministically builds one. The API MUST NOT invent alternative authority/correlation/idempotency semantics.

### Email

```text
POST /v1/email/ingress
POST /v1/email/render
```

Ingress preserves raw source/provenance, parses transport metadata and maps explicit human reply syntax to a new Profile-specific IK interaction.

### Relay

```text
POST /v1/relay/sessions
POST /v1/relay/sessions/{id}/join
POST /v1/relay/sessions/{id}/deliveries
GET  /v1/relay/sessions/{id}/deliveries
```

These endpoints manage transport/cache only.

### Mandate presentation / verification

```text
POST /v1/mandate/presentations
POST /v1/mandate/verify
```

Verification returns an explicit assurance state and evidence/explanation. It does not mutate owner-domain state unless a separate IK interaction is created for a redeem/exercise operation.

### Device and preferences

```text
POST /v1/devices/register
DELETE /v1/devices/{id}
GET/PUT /v1/preferences
GET/PUT /v1/availability
```

Availability changes that must cross system boundaries emit IK Events after Kor commits Kor-owned state.

## IK adapter

The IK adapter validates against the pinned contract and Profile registry available to the deployment.

Outbound path:

```text
Kor action
→ build complete IK envelope
→ schema/Profile validation
→ authority material
→ idempotency/fingerprint when required
→ durable emission
→ target boundary
```

Inbound path:

```text
IK record
→ transport authentication
→ schema/Profile compatibility
→ Kor boundary admission
→ projection planning
→ device/email/relay delivery
```

Kor admission is distinct from target owner admission for commands Kor later forwards.

## Orgo integration

Kor never writes Orgo tables directly. Interactions that request Orgo effects use the appropriate admitted Profile. Orgo remains responsible for local transaction, optimistic concurrency, assignment races, outbox and reconciliation.

A Task Offer response follows:

```text
Kor → IK command orgo.task.offer.respond
    → Orgo admission
    → Orgo assignment transaction/race resolution
    → IK Receipt/Event
    → Kor projection refresh
```

## Kristal / Da'at integration

Field evidence and email source artifacts are referenced through `ArtifactRef` and owner contracts. When Kristal processing is required, the established IK/Da'at/Kristal boundary is used. Kor does not call a hypothetical “create truth” endpoint.

## EkoH integration

Qualification lookups/events carry explicit context and purpose. Responses/signals remain contextual. Absence of a signal does not automatically fail unless policy requires it.

## SemantiK Architect integration

Kor may request/receive semantic communication plans/packages through the established service contract. Returned content carries version/provenance references. On-device Kor performs bounded navigation and rendering, not authoritative semantic validation.

## Provider adapters

SMTP, push, voice, object storage and local hotspot implementations are anti-corruption adapters. Provider-specific IDs/statuses remain transport metadata.

## Error model

Errors distinguish:

- local validation failure;
- unsupported Profile/version;
- transport failure;
- IK admission rejection;
- idempotency conflict;
- authority failure;
- owner-domain conflict;
- artifact integrity/availability failure;
- degraded/offline verification.

The UI MUST NOT collapse these into a generic success/failure state when the distinction changes the user's next action.


---

<!-- Source: 22_OBSERVABILITY_AND_OPERATIONS.md -->

# Observability and Operations

## Goal

Operators must distinguish **human delivery**, **IK admission/reliability** and **owner-domain outcome** without logging sensitive payloads.

Key questions include:

```text
Are Korio projections being rendered and delivered?
Are pending IK interactions leaving devices/relays?
Are IK interactions accepted/rejected/conflicted?
Are owner-domain outcomes reconciling?
Are Task Offer responses reaching Orgo exactly once logically?
Are QR verifications/redeems and trust bundles healthy?
Are location sessions ending correctly?
Are email/provider callbacks trustworthy and processing?
Is any tenant/reader boundary leaking data?
```

## Metrics

Suggested metric families:

### Projection / delivery

- projection render latency/failure by Profile/rendering version;
- email/push/relay/voice delivery state;
- Android sync freshness;
- relay backlog/storage/backpressure;
- semantic package render/cache failure.

### IK boundary

- interactions emitted/received by Profile/class;
- admission accepted/rejected;
- idempotent replay counts;
- idempotency conflicts;
- Receipt latency;
- pending queue age/attempt distribution;
- unsupported Profile/version errors.

### Owner reconciliation

- assignment outcome latency/conflict;
- contribution/evidence intake result;
- artifact upload/reference failure;
- owner-state refresh lag;
- orphaned reconciliation count.

### Security / trust

- authority rejection reasons in broad categories;
- invalid projection/package signatures;
- QR verification states/replay attempts;
- trust-bundle staleness;
- webhook/transport authentication failures.

Do not use user IDs, exact location, full Task IDs, email subjects/bodies or credential values as general metric labels.

## Tracing

Trace cross-boundary work with redacted identifiers:

```text
human action
→ projection/action id
→ IK interaction id / correlation
→ Kor Service adapter
→ target participant
→ IK Receipt/Event
→ owner reconciliation
→ projection refresh
```

IK `correlation_id` is semantic/cross-system correlation. W3C trace context, when used, remains technical tracing and is not interchangeable with IK causality.

## Audit

Audit consequential facts such as:

- device registration/revocation;
- availability/critical preference changes;
- human response submitted with interaction/Profile reference;
- authority/mandate verification and exercise attempt;
- location session start/stop;
- evidence submission;
- policy/admin changes;
- relay session security events.

Audit records distinguish transport observation, IK admission and owner-domain result.

## Health/readiness

Kor Service exposes dependency-aware readiness/degraded status for:

- IK/Profile contract registry/bindings;
- owner participants required by deployment;
- email/push/voice providers;
- artifact storage;
- EkoH/SemantiK adapters;
- trust/revocation services.

An optional voice outage should not mark unrelated cached read flows unavailable.

## Reconciliation jobs

Durable jobs cover:

- pending interaction sent but Receipt missing;
- provider delivery callback missing;
- owner effect committed but projection refresh missing;
- artifact uploaded but interaction submission interrupted;
- location session orphaned after process/device failure;
- QR exercise timeout with unknown owner outcome.

Reconciliation uses canonical IDs/idempotency and owner contracts, never ad-hoc cross-database writes.

## Email observability

Track typed states such as render version, SMTP acceptance, DSN/MDN when available, parse/quarantine state, trusted authentication observations, App Link resolution and reply-to-IK mapping outcome.

Remote tracking pixels are not the primary read signal.

## Runbook

See [`30_RUNBOOK.md`](30_RUNBOOK.md).


---

<!-- Source: 23_TEST_AND_ACCEPTANCE.md -->

# Test and Acceptance Plan

## Scope

Acceptance covers the complete system and its cross-boundary invariants. Passing isolated Android/email features is insufficient if canonical IK identity, authority or reconciliation diverges across transports.

## Unit tests

- Korio projection schema/rendering;
- Profile-aware action mapping;
- IK envelope builder without semantic field drift;
- pending-interaction queue transitions;
- IK request fingerprint/idempotency integration vectors where required;
- email reply grammar and quoted-text rejection;
- relay frame replay/dedupe/backpressure;
- QR presentation/proof checks;
- offline assurance state language;
- qualification policy and EkoH contextual handling;
- semantic package parsing/salience explainability;
- 0.7 attention-class ordering and dismissal/snooze policy;
- revision/freshness state derivation;
- adaptive block fallback selection and capability policy;
- redaction/logging helpers.

## Contract tests

- Konnaxion/Orgo surface-projection contract: stable owner refs, World context, navigation, permissions, summaries, stats, `kor.surface/1.1` attention/promotion/continuation and available actions;
- when `kor.surface/1.2` lands: backward compatibility plus revision/freshness, interruption/dismissal policy, semantic blocks, capability requirements and safe fallbacks;
- Android ↔ Kor Service OpenAPI;
- Kor ↔ pinned IK envelope/Profile schemas;
- each Kor-supported Profile payload descriptor;
- Kor/Orgo Profile adapter;
- Da'at/Kristal artifact boundary when exercised;
- EkoH/SemantiK adapters;
- provider callback signatures;
- legacy 0.3 migration fixtures.

## Integration tests

- durable service persistence/outbox where applicable;
- at-least-once send with idempotent processing;
- same key + same fingerprint replay;
- same key + different fingerprint conflict;
- Task Offer concurrent accept race resolved by Orgo;
- device revocation;
- tenant/reader isolation;
- email/relay duplicate delivery converging on one canonical interaction;
- artifact upload interrupted/reconciled;
- owner event drives projection refresh.

## Android instrumentation

Across API 26 and representative current levels, including target API family:

- World selection and tenant/account isolation;
- projected navigation preserves owner destination/object references;
- 3–5 primary phone destinations plus full authorized navigation through More/equivalent;
- attention/urgency changes do not reorder primary navigation; explicit promotion changes landing/content order only;
- ranking reasons are visible/explainable and required/deadline signals outrank recency/frequency;
- 0.7 runtime: lexicographic attention class cannot be overridden by optional owner weight/local engagement;
- 0.7 runtime: required/critical attention cannot be locally dismissed when policy forbids it; snooze/dismiss/acknowledge remain distinct;
- 0.7 runtime: cross-World attention exposes only policy-authorized minimal context and switches World before detail/action;
- local seen state suppresses repeated unread/changed promotion only after the current projection was viewed;
- 0.7 runtime: seen/change state binds to owner revision and reappears when revision advances;
- search and pinning in More never hide an authorized destination;
- `parent_surface_ref` reconstructs Back hierarchy and last-opened context restores after process restart;
- `kor://surface/<id>` opens only an already-authorized cached surface and performs no business action;
- offline `owner_action_ref` queues locally, then transport/admission/outcome remain distinct through reconciliation;
- main page renders short state, one dominant action, bounded stats and relevant items without desktop-dashboard overflow;
- 0.7 runtime: adaptive detail blocks render accessible equivalents without changing owner facts/actions;
- 0.7 runtime: capability-required/preferred/optional paths behave correctly for granted, denied and unavailable device capabilities;
- 0.7 runtime: stale/expired operational data is visibly distinguished and sensitive actions revalidate context/revision;
- deep links/notifications resolve to owner context rather than forcing a generic inbox detour when possible;
- install/enrollment/logout;
- notification allow/deny;
- camera allow/deny;
- QR from paper/screen;
- online and offline QR verification states;
- process death/reboot with pending interactions;
- WorkManager retry/reconciliation;
- location session start/stop and precision choices;
- Local Only Hotspot host/join on physical devices;
- NSD/manual fallback;
- fake relay fingerprint mismatch;
- relay operation without Internet;
- TalkBack/large font/keyboard or switch paths;
- account/organization isolation;
- semantic constellation + structured equivalent.

## Security tests

- altered signed projection/package fails integrity verification;
- altered canonical IK payload fails expected validation/signature/trust policy;
- unknown Profile/security-critical version fails closed;
- stale revocation state renders `VALID_OFFLINE_UNCONFIRMED`;
- copied single-use QR cannot double-redeem online;
- holder binding rejects wrong subject/device where required;
- token not embedded in pending interaction/local transport payload;
- malicious HTML/MIME safely handled;
- push/email/relay transport cannot create authority;
- protected Task cannot be inferred through identifiers/counts/notifications;
- relay host cannot mint valid owner-domain authority.

## Core offline acceptance

1. synchronize an authorized Task/Korio projection, trust material and instructions;
2. enter airplane mode;
3. read/explore context and capture evidence;
4. make an allowed human action;
5. Kor builds a complete IK envelope and stores `PendingInteraction`;
6. UI says queued/local, not accepted or completed;
7. owner state changes remotely to create a meaningful conflict;
8. reconnect/relay forward;
9. interaction is admitted/rejected exactly once logically;
10. artifact upload is idempotent;
11. projection reconciles to owner result with clear explanation.

## Cross-transport identity acceptance

For one owner-published interaction:

1. render Android Korio;
2. render email Korio;
3. render Markdown/plain fallback;
4. open semantic constellation context;
5. verify all reference the same IK `id`/Profile;
6. verify each has its own scoped projection/transport ID;
7. accept through Android and separately replay the same logical response through a duplicated transport fixture;
8. verify one owner logical effect;
9. verify `accepted` and terminal outcome remain distinct in UI/logs.

## Task Offer end-to-end

1. Orgo commits offer context;
2. emits `orgo.task.offer.published` Event;
3. Kor renders accept-by/execute-by facts;
4. candidate accepts;
5. Kor emits `orgo.task.offer.respond` Command with causal/idempotent semantics;
6. Orgo resolves race and commits assignment or rejection;
7. Receipt/Event returns;
8. Kor projection reflects authoritative result;
9. no shadow `DispatchOffer.ACCEPTED` is treated as canonical.

## Mandate end-to-end

1. user receives scoped authority material/presentation;
2. QR shown on device or paper;
3. verifier validates proof/scope/holder/freshness;
4. UI states exact assurance level;
5. if exercise changes state, verifier/Kor emits the required IK command;
6. owner redeem occurs exactly once;
7. execution evidence/projection updates without exposing unrelated context.

## Email acceptance

- exact raw source digest preservation;
- Message-ID/References threading is transport-only;
- `X-Kor-Interaction-ID` maps to canonical IK ID;
- machine part stripping leaves complete safe Markdown;
- untrusted Authentication-Results cannot authorize domain actions;
- DSN/MDN do not become business completion;
- GET App Link cannot accept/redeem;
- quoted historical `ACCEPT` not parsed as new intent;
- deterministic reply maps to correct new Profile interaction/causation;
- Open in Kor resolves the same canonical IK interaction.

## Scenario-adaptation acceptance — 0.7 runtime

The adaptive runtime is not accepted merely because every block type has a screenshot. It must pass scenario archetypes covering the eight experience bands in [`61_SCENARIO_ADAPTATION_MATRIX.md`](61_SCENARIO_ADAPTATION_MATRIX.md). At minimum:

1. investigation/evidence comparison with changed source revision;
2. learning/knowledge capture with media + photo/audio draft;
3. collaborative creation with draft/version continuity;
4. collective choice with criteria/evidence/disagreement visible;
5. field execution with checklist + offline evidence;
6. critical coordination with cross-World interruption + freshness + degraded network;
7. after-action review with timeline and historical revision integrity;
8. public/multilingual publication superseded after source change.

Each case must verify owner references/permissions, accessible rendering, honest offline state, freshness, action boundary and recovery from unavailable device capabilities.

## Performance targets

Targets are measured on declared baseline devices/environments, not assumed facts:

- cached projection interactive p95 < 500 ms after navigation;
- local QR decode + cryptographic checks p95 < 300 ms for supported payload size;
- cold start to useful cached surface p95 < 3 s;
- queueing complete pending IK interaction < 100 ms perceived operation;
- no main-thread network/crypto causing ANR.

## Release acceptance

All applicable release requirements in [`49_RELEASE_REQUIREMENTS.md`](49_RELEASE_REQUIREMENTS.md) must pass, including IK/Profile conformance, cross-transport tests, offline/relay tests, accessibility/localization, privacy/security and rollback/migration validation.


---

<!-- Source: 24_FAILURE_MODES.md -->

# Failure Modes and Degraded Behavior

## Rule

Degraded behavior preserves ownership and meaning. Kor may become less capable; it must not become more authoritative because a dependency failed.

| Failure | Required behavior |
|---|---|
| No Internet | cached authorized projections remain readable; complete IK interactions queue locally; no fake acceptance |
| IK/Profile version unsupported | read-only safe fallback where possible; consequential action disabled/fails closed |
| Target owner unavailable | queue/retry only when Profile/policy allows; show owner unavailable |
| IK interaction accepted but terminal outcome missing | show accepted/processing; reconcile; do not show succeeded |
| Idempotency conflict | stop automatic retry; show conflict/operator/user resolution path |
| Orgo revision/assignment conflict | refresh authoritative state; no last-write-wins in Kor |
| Artifact upload unavailable | keep local immutable draft/digest; do not claim owner received evidence |
| Local hotspot cannot start | explain OS/device limitation; keep offline queue/email alternatives |
| NSD fails | QR/manual local endpoint fallback with authenticated fingerprint |
| Relay host disappears | clients keep their own records; reconnect/retry without ID rewrite |
| Malicious relay modifies signed/digested package | integrity failure; reject/quarantine |
| Email machine part stripped | human Markdown remains complete; canonical interaction can resolve by ID when authorized |
| SMTP accepted, delivery unknown | remain transport-accepted; do not infer read/action |
| Malformed MIME | preserve/quarantine source; do not fabricate structure |
| Push unavailable/permission denied | app still works through sync/email/local channels |
| EkoH unavailable | follow policy: human decision/degraded qualification if allowed; never fabricate score |
| SemantiK unavailable | use approved cached/structured text; no critical meaning depends only on generated semantics |
| Trust/revocation service offline | use explicit offline assurance policy; never call stale state online-valid |
| QR redeem response lost | retry same logical IK command/idempotency; reconcile owner state |
| Location provider fails | stop/mark stale; do not fabricate coordinates; allow policy fallback if available |
| Voice provider fails | alternate opted channels; no inferred decline |
| Owner revision newer than locally seen/dismissed revision | invalidate change suppression; show the new revision according to attention policy |
| Critical/required item receives local dismiss attempt | refuse or offer only owner-allowed snooze; do not remove mandatory attention |
| Cross-World critical pointer cannot disclose safely | show privacy-safe generic attention or notification count; require World switch/auth before detail |
| Cached operational surface becomes stale | show stale age/state; restrict sensitive action according to owner freshness policy; do not imply currentness |
| Required adaptive block unsupported by client | use declared safe fallback; otherwise disable consequential action/fail closed with explanation |
| Camera/microphone/location capability unavailable or denied | use owner-declared fallback when allowed; otherwise explain blocked path without fabricating capture |
| Translation revision trails source revision | mark translation stale; follow owner policy for display/action; never silently call it current |
| Notification storm / many same-incident updates | coalesce by owner grouping/revision while preserving the highest attention class and acknowledgement requirement |

## Fail-open vs fail-closed

Fail closed for authority, security-critical schema/Profile compatibility, holder binding, mandatory artifact integrity and prohibited disclosure.

Fail safely/degrade for optional presentation enhancements, optional provider channels, semantic layout and advisory qualification inputs when policy allows.

For the adaptive-surface model, **missing renderer/capability is a presentation failure, not permission to reinterpret the task**. Critical content must retain a safe textual/detail fallback or the consequential action remains unavailable.


---

<!-- Source: 25_ACCESSIBILITY_AND_I18N.md -->

# Accessibility, Language and Field Usability

**Status:** target specification.

## Accessibility baseline

The Android application MUST be usable with:

- TalkBack;
- large font/display scaling;
- switch/keyboard navigation where Android supports it;
- high-contrast/light/dark system settings;
- reduced dexterity / one-handed operation;
- color vision differences.

Do not communicate mandate validity, urgency or sync state through color alone.

## Field design

- minimum comfortable touch targets;
- short action labels with status confirmation;
- high contrast outdoors;
- avoid dense dashboards during active execution;
- keep critical instructions accessible offline;
- show timestamps and freshness;
- use haptic/audio cues only as supplements;
- prevent accidental completion/redeem with appropriate confirmation, but do not add excessive friction to routine actions.

## Language

All user-facing app-chrome strings are localized resources, not hard-coded. Initial target locales SHOULD include `fr-CA` and `en` because current source material is bilingual, but actual launch locales are a product decision. Hard-coded French/English production strings in Compose/Kotlin are a release defect.

Task content has its own language/version metadata independent of app chrome language.

## SemantiK Architect and translation

Server-side semantic rendering may produce localized task presentations. Critical content must identify its approved/source version. A translation generated later must not silently replace an approved offline instruction without version/freshness indication.

## Adaptive block accessibility — 0.7 runtime

Every semantic block kind has an equivalent that preserves meaning and action:

- map → location/list representation;
- relationship/constellation → structured list/tree;
- audio/video → transcript/captions for essential content;
- comparison table → criterion-grouped vertical representation at large text;
- drag/reorder → explicit move/action controls;
- timeline → ordered semantic list with timestamps/source labels;
- capture → labelled permission/capability state and non-gesture-only controls.

An unsupported accessibility path for a critical block is not an acceptable “visual-only” release.

## Translation freshness — 0.7 runtime

Owner content locale is independent from app chrome locale. Versioned translated content SHOULD expose source revision and translation revision/status. If source revision advances first, Kor must show that the translation is stale and follow owner policy; it must not silently present the previous translation as current.

## Emergency/urgent comprehension

Use plain language:

```text
Accept by 14:05
Complete by 14:40
Location sharing OFF
Mandate valid until 15:10
Saved on this phone — not yet synchronized
```

Avoid ambiguous icons without labels.

## QR accessibility

Mandate screen includes human-readable content and reference, not QR alone. Paper print format should include sufficient contrast/quiet zone and a text fallback/reference for damaged codes.


---

<!-- Source: 26_SCENARIOS.md -->

# Canonical Usage Scenarios

**Status:** product acceptance scenarios. These are target behavior, not proof of deployment.

The supplied Koali scenario mosaics establish recurring patterns: understand signals, learn/share situated knowledge, collaborate/create, choose/govern, organize/act, respond/coordinate, remember/improve and disseminate publicly — while preserving provenance, working offline where necessary and reconnecting action to evidence.

The detailed Kor 0.7 mapping is in [`61_SCENARIO_ADAPTATION_MATRIX.md`](61_SCENARIO_ADAPTATION_MATRIX.md). The key conclusion is that Kor needs **one stable shell plus adaptive surface composition**, not one fixed card grammar and not a new top-level module for every scenario family.

Across all scenarios, Kor is the mobile projection of authorized Konnaxion/Orgo context. Korio is one human communication projection inside that experience. Consequential cross-system actions are IK interactions admitted under a Profile and routed to the owning domain; transport delivery or local rendering is never itself the business commit.

## SC-UX-001 — Same World, simplified phone surface

**Situation:** a participant can access a Konnaxion World with Home, Projects, Consultations, Team and Documents.  
**Flow:** Kor selects the same World, projects the highest-value phone destinations, renders Home as one short announcement + one dominant action + three stats, and exposes the remaining authorized destinations through More.  
**Acceptance:** every destination/object deep-links to the same owner reference; Kor does not create a parallel `Explore / Work / Nearby / Me` taxonomy or broaden permissions.

## SC-UX-002 — Orgo work projected without becoming Kor work state

**Situation:** a worker has Orgo tasks inside a Case.  
**Flow:** Kor shows “My work”, a next-action button, concise counts and a short due list; opening an item reveals the owner Task/Case detail and permitted actions.  
**Acceptance:** task/assignment state remains Orgo-owned; queued/offline actions are not shown as committed before owner confirmation.

## SC-MOB-001 — Hardware-store retrieval during an incident

**Situation:** a field team needs a part immediately.  
**Flow:** Orgo Task → candidate qualification → 3-minute offer → accept → scoped purchasing/pickup mandate → optional location session → store scan/redeem → transport → handoff evidence → Task completion.  
**Acceptance:** store verifier sees only issuer, allowed resource/limit, validity and holder proof; not the full incident Case.

## SC-MOB-002 — Routine equipment pickup

Same primitives, no emergency. A technician accepts tomorrow's pickup, presents a paper QR, custodian scans it, and the Task records release and later installation. Demonstrates that mandate/dispatch are general coordination features.

## SC-MOB-003 — Offline wildfire field work

A team synchronizes tasks/maps/instructions, loses all connectivity, records observations/evidence and performs offline mandate checks. On reconnection, the queued IK interactions are submitted with their original stable identity/idempotency semantics and conflicts are resolved by the owner without “latest device wins.”

## SC-MOB-004 — Volunteer availability

A person marks themselves available for logistics for two hours and chooses push + voice call only for critical offers. Availability expires automatically. No permanent tracking starts.

## SC-MOB-005 — Sensitive transport assignment

A transport Task includes capability and safeguarding gates. A driving credential alone is insufficient because policy requires additional contextual gates and human approval. EkoH signals remain scoped; the final eligibility decision is explainable.

## SC-MOB-006 — Expired offer race

Two qualified candidates receive an offer. Candidate A accepts first and Orgo assignment commits. Candidate B taps accept seconds later and receives “no longer available.” B is never shown as assigned.

## SC-MOB-007 — Offline acceptance intent

For a low-risk policy that permits it, the user records an acceptance intent while disconnected. UI says “queued — assignment not confirmed.” The server may reject it if expired/claimed before reconnect.

## SC-MOB-008 — QR copied from a screenshot

A single-use online mandate is copied. First authorized redeem succeeds. Second scan reports already redeemed. No Task state is altered by the rejected replay.

## SC-MOB-009 — Paper QR without internet

A verifier scans a paper mandate offline. Signature and expiry pass using cached trust material. UI says “signature valid — online status not confirmed” because revocation/redeem freshness cannot be guaranteed.

## SC-MOB-010 — Location sharing denied

User accepts a task but declines location permission. If location is optional, execution continues with manual checkpoints. If precise live location is a mandatory disclosed gate, the app explains that the user cannot enter that execution mode and offers coordinator contact/reassignment.

## SC-MOB-011 — Email received while disconnected

User shares an `.eml` file into Kor with no network. App stores an encrypted EmailArtifact/local import record. On reconnect it is normalized and submitted to Orgo Intake; only then does the UI show the accepted Signal reference.

## SC-MOB-012 — Semantic instructions

Server generates concise French instructions plus semantic crystals. The app stores both. Offline, rendered text remains fully usable. If the semantic runtime is unavailable, no critical function is lost.

## SC-MOB-013 — Notification permission denied

User declines Android notifications. App still works. The availability/settings screen warns that push offers will not alert them and lets them choose email/voice alternatives if configured.

## SC-MOB-014 — Lost device

Coordinator revokes a device. New mandates and online actions from it fail. Existing offline exposure is bounded by device lock, app encryption and expiration; product does not promise instant remote erasure while offline.

## SC-MOB-015 — Assignment changes during offline execution

A Task is reassigned on server while the original worker is offline. Their later status mutation conflicts. App shows the current assignment/state and blocks silent last-write-wins.

## SC-MOB-016 — Multilingual urgent instruction update

An instruction changes while translations already exist. Server returns a new semantic/rendering version and identifies stale variants. App shows freshness and never silently treats an outdated offline translation as current.

## SC-KOR-017 — Museum archaeology Korio

A museum starts an archaeology project and sends an invitation Korio. A participant receives it online, joins the project and later visits a field site. They contribute a photo and observation. The contribution is retained as an observation even if no archaeology credential is present. A validated archaeology credential plus relevant EkoH context makes another participant eligible for a review role; they receive a role-proposal Korio and the authorized contextual information needed for review.

## SC-KOR-018 — Archaeology project on a phone hotspot

The field site has no Internet. One participant starts a Kor Relay using Local Only Hotspot. Other Kor users join by QR/system Wi-Fi. They exchange project Korios and submit observations. The host has no extra review authority. A participant can exercise a bounded cached delegation only when the applicable IK Profile/domain policy permits that offline authority; otherwise the role response remains pending/provisional until an owner can admit and commit it.

## SC-KOR-019 — Hardware-store scan becomes execution evidence

A participant accepts a Korio Task Offer to pick up a part. The Task Bundle contains item/substitution rules and a scoped purchase/pickup mandate. At checkout the store scans the mandate. Online verification/exercise succeeds under the applicable owner/IK contract and emits the corresponding receipt/evidence reference. The coordinator sees that the pickup checkpoint happened without receiving unrelated personal or Case data.

## SC-KOR-020 — Relay host is malicious

A malicious host creates a hotspot named like a legitimate Kor session. Participants who scan the legitimate join QR detect a fingerprint mismatch and refuse the session. If a legitimate relay host modifies a signed/digested Korio projection or portable canonical IK package, integrity verification fails. Hosting never grants assignment authority.

## SC-KOR-021 — Credential filter without discarding public input

A public project asks anyone nearby to report a possible artifact location. All observations are accepted as unreviewed contributions. Only credential-validated reviewers receive the review role. The system does not delete or de-rank observations merely because their contributors lack credentials; it labels provenance and verification state.


## Kor 0.7 adaptive-design acceptance scenarios

These scenarios are design targets and are **not** claims of current 0.6 runtime implementation.

### SC-ADAPT-022 — Required item cannot be hidden

**Situation:** an owner surface declares a required safety action and forbids dismissal.  
**Flow:** the user opens the attention menu and attempts to hide it. Kor offers only the permitted acknowledgement/action/escalation or an owner-allowed snooze; the destination remains visible.  
**Acceptance:** local UX state cannot suppress a non-dismissible required/critical owner revision.

### SC-ADAPT-023 — Same surface changes revision

**Situation:** a long-lived project surface remains `surface_id=P1`, but the owner changes instructions from revision 41 to 42.  
**Flow:** Kor had previously marked revision 41 seen. Revision 42 syncs.  
**Acceptance:** Kor presents “Updated since your last visit” even though `created_at` and `surface_id` are old; any dismissal tied to revision 41 does not hide revision 42.

### SC-ADAPT-024 — Critical attention in another World

**Situation:** the user is browsing a personal/community World while an authorized emergency World publishes an interruptive required action.  
**Flow:** Kor shows a privacy-minimal global attention rail. Tap switches to the emergency World, revalidates authorization/revision and opens the target surface.  
**Acceptance:** no unrelated emergency-World detail leaks before context switch; primary navigation of the current World is not reordered.

### SC-ADAPT-025 — Field action with capability fallback

**Situation:** an inspection requests photo evidence as preferred, text observation as allowed fallback. Camera permission is denied.  
**Flow:** Kor explains the photo option is unavailable and offers structured text capture.  
**Acceptance:** the task remains actionable under owner policy and Kor does not fabricate a photo/evidence receipt.

### SC-ADAPT-026 — Required capture capability unavailable

**Situation:** a mandate verification path explicitly requires QR scanning and has no alternative.  
**Flow:** the device has no usable camera/scan capability.  
**Acceptance:** Kor fails closed for that path, explains the requirement and exposes the owner-provided alternate contact/device route if any.

### SC-ADAPT-027 — Operational surface becomes stale offline

**Situation:** wildfire instructions are cached. The owner freshness window expires while the device remains offline.  
**Flow:** the instructions stay readable for context, but Kor marks them stale/expired according to policy and blocks actions that require current state.  
**Acceptance:** cached availability is never presented as proof of current validity.

### SC-ADAPT-028 — Compare before collective choice

**Situation:** a consultation exposes three options, criteria, evidence and disagreements.  
**Flow:** Kor renders a `compare` block with an accessible vertical equivalent and links to provenance; contribution/action remains owner-governed.  
**Acceptance:** Kor does not invent a winning option or hide unknown/non-comparable criteria.

### SC-ADAPT-029 — Knowledge capture with audio/photo

**Situation:** a retiring expert demonstrates a method in the field.  
**Flow:** Kor presents a capture surface with structured notes, audio and photo as allowed capabilities; drafts persist offline.  
**Acceptance:** each captured artifact retains local status/provenance and only becomes owner-attached after upload/admission.

### SC-ADAPT-030 — Source changes after publication

**Situation:** a source document changes and dependent public media may now be misleading.  
**Flow:** owner revision propagates; Kor marks affected publication surfaces changed/stale and exposes source/version links.  
**Acceptance:** the previous version is not silently presented as current and translated variants can independently show stale status.


---

<!-- Source: 27_TOTAL_DELIVERY_CONTRACT.md -->

# Total Delivery Contract

## Principle

Kor is specified and accepted as a **complete system**. This repository does not define an MVP, phased product scope or architecture that becomes valid only after later stages.

All capabilities in the specification are part of the target contract:

- IK alignment and Profile-aware interaction adapter;
- Korio projections and deterministic rendering;
- Android application with stable owner-derived navigation and adaptive mobile surface composition;
- email and Markdown participation;
- semantic constellation;
- offline queue/reconciliation;
- local Kor Relay;
- availability and contextual qualification;
- task/role offers and responses;
- QR mandate presentation/verification;
- evidence capture plus adaptive form/checklist/capture/timeline/map/compare/media/detail primitives;
- location sessions;
- notifications and voice escalation;
- accessibility/localization;
- privacy/security/operations;
- complete release and conformance gates.

## Delivery rule

Engineering work may be parallelized, dependency-ordered and integrated incrementally, but those are implementation scheduling choices, not reductions of product scope.

A release claiming conformance to `0.4.0-spec` MUST satisfy the complete applicable release requirements and may not call a missing required subsystem “out of scope” merely because it would have belonged to a later phase in an older document.

## Dependency ordering is not product phasing

Some components have technical prerequisites. For example:

```text
IK bindings/profile catalog
      ↓
interaction adapter
      ↓
projection/rendering + pending queue
      ↓
email / Android / relay / QR / field flows
```

This ordering exists to maintain correctness. It does not redefine the product into partial editions.

## Integration completeness

A complete build must prove the cross-surface invariants, not only isolated feature success.

Examples:

- a Task Offer delivered by email and Android references the same IK interaction;
- accepting it through either transport emits the same Profile semantics and idempotent logical effect;
- offline acceptance remains visibly pending until IK/owner confirmation;
- relay delivery cannot create authority;
- QR verification cannot bypass Profile/domain authorization;
- evidence captured offline preserves artifact integrity/provenance through reconciliation;
- constellation, list and Markdown views express the same decision-relevant facts;
- accessibility alternatives can complete the same permitted actions;
- `accepted` and `succeeded` remain distinct across UI, logs and tests;
- adaptive block rendering preserves owner meaning and has safe fallbacks for unsupported critical content;
- attention-class precedence cannot be overridden by optional engagement/promotion signals;
- cached operational content exposes freshness/staleness and does not become more authoritative offline.

## Conformance over feature flags

Feature flags MAY control operational rollout, provider availability or organization policy. They MUST NOT alter protocol meaning, ownership boundaries or silently remove required safety behavior.

A disabled provider must have explicit degraded behavior. A disabled capability must not cause another subsystem to impersonate its authority.

## Release readiness

The complete release gate is defined by [`49_RELEASE_REQUIREMENTS.md`](49_RELEASE_REQUIREMENTS.md), [`23_TEST_AND_ACCEPTANCE.md`](23_TEST_AND_ACCEPTANCE.md), security/privacy requirements and IK/Profile conformance.


---

<!-- Source: 28_ADR_REGISTER.md -->

# ADR Register

| ADR | Decision | Status |
|---|---|---|
| [0001](../adr/0001-mobile-layer-not-second-work-engine.md) | Mobile layer is not a second Work engine | Accepted |
| [0002](../adr/0002-native-android-play.md) | Native Android / Google Play | Accepted |
| [0003](../adr/0003-server-side-semantik.md) | SemantiK Architect server-side by default | Accepted |
| [0004](../adr/0004-signed-qr-mandates.md) | Signed/scoped QR mandate presentation | Accepted, interpreted through IK authority model |
| [0005](../adr/0005-no-background-location-v1.md) | No permanent background location by default | Accepted |
| [0006](../adr/0006-server-voice-escalation.md) | Server-side/provider voice escalation | Accepted |
| [0007](../adr/0007-dispatch-offer-separate-from-task.md) | Human Task Offer separate from Task status | Accepted / IK-aligned |
| [0008](../adr/0008-rendered-text-plus-semantic-package.md) | Rendered text plus semantic package | Accepted |
| [0009](../adr/0009-korio-is-message-envelope.md) | Korio as message envelope | **Superseded by 0017** |
| [0010](../adr/0010-local-hotspot-relay-not-authority.md) | Relay transports; no authority from hosting | Accepted |
| [0011](../adr/0011-local-relay-v1-star-topology.md) | Bounded star relay topology | Accepted |
| [0012](../adr/0012-korio-compact-signed-profile.md) | Compact signed transport objects | Accepted for projection/transport integrity, not authority |
| [0013](../adr/0013-email-first-class-korio-transport.md) | Email first-class human transport | Accepted |
| [0014](../adr/0014-markdown-low-bandwidth-baseline.md) | Markdown low-bandwidth baseline | Accepted |
| [0015](../adr/0015-natural-semantic-constellation.md) | Natural semantic constellation primary surface | **Superseded by 0020** |
| [0016](../adr/0016-ariane-aligned-service-architecture.md) | Ariane engineering alignment | Accepted |
| [0017](../adr/0017-korio-projects-ik-interaction.md) | Korio projects IK interaction | **Accepted / normative** |
| [0018](../adr/0018-offline-queues-complete-ik-envelope.md) | Offline queue stores complete IK envelope | **Accepted / normative** |
| [0019](../adr/0019-total-system-no-mvp-phases.md) | Complete system, no MVP/phased scope | **Accepted / normative** |
| [0020](../adr/0020-mobile-projection-of-konnaxion-orgo.md) | Kor is the mobile projection of Konnaxion and Orgo | **Accepted / normative** |
| [0021](../adr/0021-attention-and-stable-navigation.md) | Attention orchestration with stable owner-derived navigation | **Accepted / normative** |
| [0022](../adr/0022-adaptive-surface-runtime.md) | Adaptive 1.2 surfaces, attention/freshness and device-capability runtime | **Accepted / normative** |


---

<!-- Source: 29_IMPLEMENTATION_CHECKLIST.md -->

# Implementation Checklist

This checklist covers the **complete Kor system**. Items may be developed in dependency order or in parallel, but none is designated as a reduced MVP scope.

## Repository / contract baseline

- [ ] create `apps/android`, `services/kor`, `packages/contracts`, `packages/ik-bindings`, `packages/korio`, `profiles`
- [ ] pin canonical IK dependency/version and generate bindings
- [ ] validate Kor-supported Profile descriptors against IK Profile schema
- [ ] validate Kor-owned JSON Schemas and OpenAPI
- [ ] CI lint/type/test/build/security gates
- [ ] environment/config schema and secret management

## IK adapter and Korio projection

- [ ] validate inbound/outbound canonical IK envelopes
- [ ] preserve IK `id`, class, Profile, source/target, correlation, causation, idempotency and authority semantics
- [ ] implement `projection_id`-based Korio model
- [ ] Profile-aware projection planner
- [ ] Markdown/plain/HTML/Android/voice renderers
- [ ] interaction-to-projection indexes
- [ ] projection integrity/signing where required
- [ ] explicit IK Receipt vs Kor delivery receipt vs execution evidence model
- [ ] compatibility/golden vectors

## Local pending interactions / sync

- [ ] Room schema for complete IK envelopes plus local queue metadata
- [ ] stable retry identity and IK idempotency/fingerprint behavior
- [ ] pull projection/Event/Receipt synchronization
- [ ] push pending-interaction synchronization
- [ ] accepted ≠ succeeded UI states
- [ ] conflict/rejection explanation UI
- [ ] artifact upload/retry reconciliation
- [ ] retention/cleanup

## Local Kor Relay

- [ ] Local Only Hotspot start/stop UX
- [ ] `NEARBY_WIFI_DEVICES` flow
- [ ] NSD advertisement/discovery
- [ ] join QR + session fingerprint
- [ ] authenticated encrypted local session
- [ ] payload types for IK records/Korio projections/artifacts/trust bundles
- [ ] frame chunking/backpressure/dedupe
- [ ] Kor delivery receipts
- [ ] upstream forwarding without ID rewriting
- [ ] fake-hotspot/replay/flood tests
- [ ] relay host has no implicit business authority

## Authentication / device

- [ ] OIDC Authorization Code + PKCE or approved equivalent
- [ ] explicit subject/organization mapping
- [ ] Android Keystore device key
- [ ] device registration/revocation
- [ ] secure token storage/rotation
- [ ] high-value device-presence/biometric confirmation policy
- [ ] logout/cache behavior

## Availability / qualification / EkoH

- [ ] Kor availability ownership model
- [ ] availability CRUD/versioning
- [ ] `kor.availability.changed` Event emission where configured
- [ ] qualification policy versioning
- [ ] EkoH contextual adapter
- [ ] credential reference verification
- [ ] explainable candidate filtering
- [ ] no universal trust/person score

## Task offers / roles / contributions

- [ ] `orgo.task.offer.published` renderer
- [ ] `orgo.task.offer.respond` builder/admission handling
- [ ] task-offer expiry/race reconciliation
- [ ] role proposal published/respond profiles
- [ ] assignment change projection
- [ ] contribution submission profile
- [ ] acknowledgement/status submission profiles
- [ ] owner-domain state never shadowed as canonical Kor state

## Notifications / calls

- [ ] FCM registration/rotation
- [ ] Android notification channels and permission UX
- [ ] privacy-safe wake-up payloads
- [ ] inline actions map to same IK Profile builders
- [ ] provider delivery receipts remain transport facts
- [ ] voice adapter/opt-in and deterministic response mapping
- [ ] no restricted call-log/SMS permissions

## QR mandate presentation

- [ ] `MandatePresentation` schema/renderer
- [ ] issuer/trust/proof verification
- [ ] compact encoding test vectors
- [ ] CameraX scanning
- [ ] cached trust/revocation bundle with freshness metadata
- [ ] online vs offline assurance language
- [ ] holder binding where required
- [ ] explicit IK command for redeem/exercise owner effect
- [ ] paper layout and accessibility fallback

## Evidence

- [ ] local immutable capture/digests
- [ ] EvidenceDraft model
- [ ] owner artifact upload/reference handling
- [ ] untrusted file/type/size policy
- [ ] `orgo.evidence.submit` / work-status interactions
- [ ] provenance preservation
- [ ] Da'at/Kristal path when epistemic processing is required

## Location

- [ ] explicit location-session UX
- [ ] foreground location service and manifest declarations
- [ ] precision/viewer/retention policy
- [ ] offline sample behavior
- [ ] Profile/Event publication where authorized
- [ ] Play foreground-service declarations/review material

## Email

- [ ] Korio email v2 SMTP/MIME adapter
- [ ] Markdown complete baseline
- [ ] compatible multipart/alternative rendering
- [ ] portable rich package with optional canonical IK record
- [ ] raw EmailArtifact store/digest/bounded parser
- [ ] App Link/share/open integration
- [ ] Message-ID/References transport threading
- [ ] canonical IK causation/correlation mapping
- [ ] DSN/MDN transport observations
- [ ] trusted Authentication-Results boundary
- [ ] deterministic reply → IK interaction mapping
- [ ] duplicate/retry idempotency handling

## Mobile projection / navigation

- [x] Kor-side owner-surface projection contract accepts `kor.surface/1.0` and `kor.surface/1.1`; upstream Konnaxion/Orgo publisher adapters still required
- [x] World/context switch implemented over subject-scoped cached surfaces; upstream authorization remains owner responsibility
- [x] projected destinations retain owner refs and HTTPS deep links
- [x] phone primary navigation derives from cached owner navigation, not fixed Kor-only tabs
- [x] remaining root destinations reachable through `Plus`
- [x] primary page grammar implemented: announcement + dominant action + max 4 stats + bounded items
- [x] projected child surfaces and HTTPS owner deep links provide progressive disclosure when supplied
- [x] internal `kor://surface/<id>` deep links resolve only to authorized cached surfaces; production notification/App Link provider wiring still required
- [x] account/sync utilities live in header menu; no permanent `Me` tab
- [x] mobile shell contains no mandatory relay/scan/constellation top-level domain
- [x] stable primary nav separated from dynamic attention promotion
- [x] deterministic attention ranking with explicit reason and local seen suppression
- [x] encrypted local open/seen/pin/dismiss state and last-context restoration
- [x] hierarchical Back reconstruction from `parent_surface_ref`
- [x] searchable/pinnable `Plus` without hiding authorized destinations
- [x] offline owner-action reference queue + fail-closed server binding endpoint

## Kor 0.7 adaptive surfaces / attention / context

Design and executable implementation are aligned with `docs/58`–`61`. Deployment owner publishers/bindings remain integration dependencies.

- [x] add backward-compatible `kor.surface/1.2` schema and fixtures
- [x] add owner `revision` / `updated_at` / freshness policy and client freshness derivation
- [x] migrate local seen/dismiss/snooze state to revision-bound semantics
- [x] replace flat additive promotion precedence with lexicographic attention classes + deterministic within-class tie-breaks
- [x] enforce owner dismissal/snooze/acknowledgement policy; required/critical cannot be hidden locally when forbidden
- [x] implement bounded home attention slots and owner grouping/deduplication
- [x] implement privacy-minimal, policy-gated cross-World critical attention rail
- [x] implement semantic block renderer registry + unsupported-block safe fallback
- [x] implement `checklist` block with local/submitted/owner-confirmed states
- [x] implement `form` block with drafts/validation/submission boundary
- [x] implement `capture` block for photo/file/QR and policy-approved audio/location modes
- [x] implement `evidence` block with provenance/integrity/upload state
- [x] implement `timeline` block with observed/recorded/sync time distinctions where supplied
- [x] implement `map` block + accessible list alternative + freshness labels
- [x] implement `compare` block + accessible reflow and unknown/not-comparable states
- [x] implement contextual `discussion` / `media` / `relationship` / `status` blocks
- [x] implement capability requirement resolver (`required` / `preferred` / `optional`) and owner fallback
- [x] persist generalized adaptive capture drafts across process death/offline
- [x] implement translation/source revision status and stale-translation UX
- [x] move all Android user-facing chrome strings to localized resources
- [x] add scenario-archetype test suite from `61_SCENARIO_ADAPTATION_MATRIX.md`

## Semantic constellation

- [ ] semantic upstream adapter
- [ ] semantic package + content/policy versioning
- [ ] Profile/domain/ArtifactRef relationships
- [ ] lightweight local navigation runtime
- [ ] Compose constellation
- [ ] complete structured/list accessibility equivalent
- [ ] offline neighborhood cache/prefetch
- [ ] stale/permission/version invalidation
- [ ] salience explainability

## Security / privacy

- [ ] threat model reviewed
- [ ] receiver-local authority/admission tests
- [ ] tenant/organization isolation tests
- [ ] no secrets/credentials in locators/logs
- [ ] local backup/encryption policy
- [ ] Data Safety inventory/privacy policy/account deletion
- [ ] high-value action security review
- [ ] penetration testing

## Observability / operations

- [ ] trace IK `id`/correlation without leaking sensitive payloads
- [ ] distinguish transport/admission/domain metrics
- [ ] durable outbox/reconciliation jobs
- [ ] provider dependency health/degraded modes
- [ ] runbooks for push, Orgo, IK/Profile incompatibility, relay, QR keys, location, EkoH and email

## Release / acceptance

- [ ] target/compile SDK policy satisfied
- [ ] `.aab` / Play App Signing
- [ ] privacy/Data Safety/FGS declarations
- [ ] full conformance and scenario suite
- [ ] IK/Profile contract tests
- [ ] email interoperability tests
- [ ] offline/relay end-to-end tests
- [ ] accessibility/localization tests
- [ ] release compatibility manifest includes IK/Profile/Korio/relay versions
- [ ] rollback and migration plan


---

<!-- Source: 30_RUNBOOK.md -->

# Operations Runbook

**Status:** target operational procedure.

## 1. Push outage

Symptoms: offer delivery attempts fail or FCM rejects broadly.

Actions:

1. confirm Kor Service/IK adapter/Orgo remain healthy;
2. inspect provider status and credential expiry;
3. stop retries from becoming a storm;
4. use configured email/SMS/voice channels only for users/policies that allow them;
5. preserve offers/deadlines — do not auto-accept or silently extend unless workflow policy does so;
6. communicate degraded push status in app/web surfaces when possible.

## 2. Orgo unavailable

1. Kor Service enters degraded read/cache mode;
2. stop claiming assignment/status commits;
3. retain complete pending IK interactions with stable `id`/required `idempotency_key` where policy permits;
4. keep offline verification available from cached trust material;
5. reconcile all ambiguous operations when Orgo returns.

## 3. QR issuer key compromise

1. disable affected issuer key immediately;
2. publish trust/revocation update;
3. revoke credentials signed by compromised key according to incident policy;
4. require online verification for affected scopes until clients update;
5. rotate signing key in KMS/HSM;
6. preserve old key metadata for forensic verification but not trust;
7. audit mandate issuance/redemption during exposure window.

## 4. Suspected QR replay abuse

1. rate-limit suspect mandate/verifier/device;
2. check the canonical owner state and applicable IK/Profile receipt/outcome;
3. revoke mandate if required;
4. preserve receipts/correlation IDs;
5. do not delete evidence needed for investigation;
6. notify authorized coordinator/security role.

## 5. Location session will not stop

1. client stop control must terminate foreground service locally;
2. Kor Service marks session stopped/revoked even if device callback is delayed;
3. reject new samples after stop boundary except bounded in-flight samples according to policy;
4. alert operator if a session exceeds maximum duration;
5. investigate app version/device-specific behavior.

## 6. Lost device

1. revoke DeviceRegistration;
2. revoke/rotate affected session credentials;
3. revoke active holder-bound mandates when warranted;
4. invalidate push token;
5. next-online wipe/lock is best effort only;
6. review sensitive local package expiry/retention exposure.

## 7. EkoH unavailable

Follow qualification policy:

- mandatory EkoH-dependent gate: fail closed or authorized human override;
- advisory EkoH signal: continue with explicit degraded/human decision;
- never substitute stale unrelated-domain signals.

## 8. SemantiK Architect unavailable

Serve last approved rendered text if still valid, or canonical non-semantic instructions. Mark stale packages. Do not block basic Task execution solely because semantic enrichment is unavailable.

## 9. Suspected tenant leak

Treat as security incident:

1. disable affected endpoint/session path;
2. preserve audit logs;
3. identify organization/account/device boundaries;
4. rotate tokens/keys as necessary;
5. follow legal/privacy breach process;
6. add regression test before re-enable.

## 10. Play production rollback

Use staged rollout controls, halt rollout, and publish a fixed build rather than attempting to downgrade user data schema unsafely. Mobile DB migrations must support forward repair. Server must maintain API compatibility with the prior supported app version during rollback window.


## 11. Local Kor Relay abuse or impersonation

1. preserve session ID/fingerprint and relevant signed/digested Korio projections, IK records and receipts;
2. block/revoke malicious device/session credentials where online authority exists;
3. invalidate compromised join material;
4. inform affected participants to stop the local session and rejoin only through a trusted QR/fingerprint;
5. do not discard participant-origin evidence solely because the relay was malicious—revalidate origin signatures individually;
6. review whether any Profile/domain-recognized offline delegation or capability was exercised and reconcile/revoke under the owning policy; relay membership itself is never authority.

## 12. Korio routing leak / wrong audience

1. disable affected routing rule/endpoint;
2. identify IK interaction IDs, projection IDs, intended and actual audiences;
3. revoke retrievable content links and rotate keys where applicable;
4. preserve audit/receipt evidence;
5. follow privacy/security incident process;
6. add audience-isolation regression tests before re-enable.

## 13. Relay reconciliation backlog

1. prioritize small IK headers/receipts and Korio projection metadata before large artifacts/blobs;
2. enforce per-session quotas and fair scheduling;
3. use content digest deduplication;
4. surface backlog to users instead of claiming sync;
5. avoid retry storms with exponential backoff and jitter;
6. do not expire authoritative deadlines merely because upload is slow—server policy determines outcome.


## Email incident runbook

### Mail delivery degradation

1. confirm Kor app/direct delivery remains healthy;
2. inspect SMTP provider acceptance/failure metrics;
3. do not resend consequential offers blindly if duplicate delivery could confuse recipients;
4. preserve stable IK `id`, required `idempotency_key` and Kor `projection_id` across retry;
5. surface channel degradation in operator status;
6. use alternate channels according to user/policy preferences.

### Email parser/quarantine spike

1. stop semantic extraction for affected messages if parser safety is uncertain;
2. retain raw source/digest under quarantine policy;
3. inspect MIME depth/attachment patterns without executing active content;
4. deploy parser fix through release gate;
5. replay only idempotently and with original provenance.

### Authentication-result anomaly

If trusted-boundary `authserv-id` configuration changes unexpectedly, fail closed for decisions that depended on email authentication until boundary/configuration is revalidated.

## 14. IK/Profile conformance incident

Symptoms include unsupported `specversion`, Profile-schema mismatch, authority requirement mismatch, repeated fingerprint conflict, or a service interpreting a delivery receipt as business success.

1. stop the affected interaction path from producing new consequential effects;
2. preserve canonical IK `id`, Profile/version, request fingerprint, receipts and owner outcome evidence;
3. do not rewrite the record into a Kor-local command/envelope to bypass validation;
4. compare against the pinned IK contract/TCK and Profile descriptor;
5. isolate whether the fault is projection, adapter, receiver admission or owner-domain processing;
6. replay only when IK idempotency/reconciliation rules permit it;
7. add a cross-transport and status-taxonomy regression test before re-enable.


---

<!-- Source: 31_REFERENCES.md -->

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


---

<!-- Source: 32_CONFIGURATION.md -->

# Configuration and Environments

This document defines the configuration contract for the target implementation. Secrets MUST NOT be committed to the repository.

## Environment classes

| Environment | Purpose | Production data allowed | External delivery |
|---|---|---:|---|
| `local` | developer workstation/emulator | no | fake/sandbox only |
| `dev` | shared integration | synthetic only | sandbox providers |
| `staging` | release candidate validation | minimized test accounts | sandbox or isolated production-like providers |
| `prod` | live service | yes, per policy | production providers |

Production and non-production trust roots, QR signing keys, OAuth clients, push credentials and databases MUST be isolated.

## Android configuration

The Android client SHOULD use build variants or generated runtime configuration for non-secret values such as:

- Kor Service base URL;
- OAuth/OIDC issuer and client ID;
- deep-link/app-link domains;
- privacy-policy and support links;
- feature flags that are safe to expose;
- telemetry environment name;
- QR trust-root identifiers and key-set endpoint;
- maximum local retention windows.

Client binaries MUST NOT contain server private keys, provider secrets, database credentials, reusable service credentials or hidden administrative tokens.

## Kor Service configuration

The Kor Service SHOULD support environment variables or an equivalent secret/configuration provider. Canonical names below are illustrative and become normative only when implementation lands.

```text
KOR_PUBLIC_BASE_URL
ORGO_BASE_URL
ORGO_SERVICE_AUDIENCE
OIDC_ISSUER
OIDC_AUDIENCE
OIDC_JWKS_URI
DATABASE_URL
REDIS_URL                       # optional; queues/cache/rate limiting
FCM_PROJECT_ID
FCM_CREDENTIAL_REF              # reference, never raw credential in git
MANDATE_ACTIVE_KID
MANDATE_SIGNING_KEY_REF         # HSM/KMS/secret-manager reference
MANDATE_JWKS_PUBLIC_URL
VOICE_PROVIDER
VOICE_PROVIDER_CREDENTIAL_REF
LOCATION_DEFAULT_TTL_SECONDS
EVIDENCE_DEFAULT_TTL_SECONDS
MAX_EMAIL_BYTES
KORIO_MAX_INLINE_BYTES
KORIO_MAX_TTL_SECONDS
KORIO_DEFAULT_RETENTION_CLASS
KOR_IK_SPECVERSION=ik/1.1
KOR_IK_PROFILE_CATALOG_REF
KOR_KORIO_PROJECTION_VERSION=korio/2.0
RELAY_MAX_PARTICIPANTS
RELAY_MAX_CACHE_BYTES
RELAY_MAX_SESSION_SECONDS
RELAY_PROTOCOL_MIN_VERSION
SEMANTIK_BASE_URL
EKOH_BASE_URL
KRISTAL_BASE_URL                # only if an explicit integration is enabled
```


## Interaction Kernel binding

Kor configuration MUST pin the IK wire contract and supported Profile versions. Configuration does not redefine IK semantics.

```text
KOR_IK_SPECVERSION=ik/1.1
KOR_IK_PROFILE_CATALOG_REF        # immutable/pinned catalog or lock reference
KOR_IK_PROFILE_COMPATIBILITY     # explicit supported profile/version set
KOR_KORIO_PROJECTION_VERSION=korio/2.0
KOR_RELAY_PROTOCOL=kor-relay/2
```

The runtime MUST fail closed for an unsupported `specversion`, Profile version or authority requirement rather than reinterpret it as a Kor-local equivalent. Profile descriptors in `profiles/` are Kor integration contracts; an established owner Profile with the same purpose takes precedence.

Transport and projection settings MAY tune rendering, retries, cache and delivery. They MUST NOT override IK identity, authority, admission, idempotency or owner-domain policy.

## Feature flags

Security-sensitive flags MUST default to the safer/off state and MUST NOT silently weaken authorization. Suggested flags:

```text
kor.korio.enabled
kor.relay.enabled
kor.dispatch.enabled
kor.email_import.enabled
kor.location_share.enabled
kor.voice_escalation.enabled
kor.qr.offline_verify.enabled
kor.qr.online_redeem.enabled
kor.semantic_packages.enabled
kor.play_integrity.enabled
```

A feature flag may disable a capability. It MUST NOT bypass a Gate, authorization check, signature validation, holder binding or audit requirement.

## Remote configuration

Remote configuration is suitable for presentation and operational tuning such as retry intervals, non-security notification copy, or feature rollout. It MUST NOT be the sole authority for:

- trusted signing keys;
- authorization policy;
- revocation state;
- cryptographic algorithms;
- identity assurance requirements;
- mandatory safety constraints.

## Secret rotation

Every production secret or signing key MUST have an owner, creation date, rotation procedure and revocation procedure. Mandate verification MUST support overlapping public keys by `kid` so active credentials survive a safe signing-key rotation.

## Clock assumptions

Offer deadlines and mandate validity use server-authoritative UTC timestamps. The client MAY display local time but MUST tolerate device-clock skew. Online validation uses server time; offline QR validation reports when local clock confidence is insufficient.

## Configuration validation

Kor Service startup MUST fail closed when required production configuration is missing or contradictory. The Android app MUST surface a clear unavailable/configuration state rather than falling back to an untrusted endpoint.


## Email / semantic configuration

Configuration families should include:

```text
KOR_EMAIL_ENABLED
KOR_EMAIL_DEFAULT_PROFILE           # minimal|compatible|rich
KOR_EMAIL_MAX_MESSAGE_BYTES
KOR_EMAIL_MAX_MIME_DEPTH
KOR_EMAIL_MAX_PARTS
KOR_EMAIL_TRUSTED_AUTHSERV_IDS
KOR_EMAIL_REMOTE_CONTENT_FETCH=false
KOR_MARKDOWN_PROFILE=korio-markdown/2
KOR_SEMANTIC_PACKAGE_MAX_BYTES
KOR_SEMANTIC_NEIGHBOR_BUDGET
KOR_SEMANTIC_PREFETCH_BUDGET
```

Exact environment variable names become normative only in implementation. Secrets/passwords/private keys are never committed to repository configuration.


---

<!-- Source: 33_DEVELOPMENT_AND_CI.md -->

# Executable workflow

Use `make check` and the Gradle tasks in `android/`. See [../IMPLEMENTATION.fr.md](../IMPLEMENTATION.fr.md). The full-system gates below remain target requirements.

# Development, Build and CI

This is the target contributor workflow once application and service source are added. Until then, this repository is a specification package and contract seed.

## Toolchain target

Android:

- current stable Android Studio compatible with `compileSdk 36+`;
- JDK version pinned by Gradle toolchain;
- Kotlin and Android Gradle Plugin versions pinned in the repository;
- Gradle Wrapper committed;
- physical-device testing for camera, QR, notifications, foreground location and offline transitions.

Kor Service:

- runtime and package-manager versions MUST be pinned;
- dependency lockfiles MUST be committed;
- database migrations MUST be forward-reviewed and rollback-aware;
- generated OpenAPI/contracts MUST be reproducible.

## Local developer path

A future implementation SHOULD converge on commands equivalent to:

```text
./gradlew :apps:android:assembleDebug
./gradlew :apps:android:test
./gradlew :apps:android:lint

# Kor Service commands depend on selected runtime
make kor-service-test
make contract-test
make integration-test
```

The exact commands belong in the root README once code exists. Documentation MUST NOT pretend placeholder commands are currently executable.

## Required CI gates

Every merge to the protected default branch SHOULD require:

1. formatting/static analysis;
2. Android unit tests and lint;
3. Kor Service/IK adapter unit/integration tests;
4. JSON Schema and OpenAPI validation;
5. Korio projection signing/rendering vectors plus pinned IK conformance vectors;
6. local relay protocol fuzz/size/replay tests;
7. contract compatibility checks against supported Orgo versions;
8. database migration checks;
9. dependency and secret scanning;
10. SBOM generation for release builds;
11. release signing only from protected CI/release infrastructure;
12. instrumentation tests for critical flows on at least one supported API level.

## Critical instrumentation journeys

The release pipeline MUST exercise, where technically automatable:

- sign-in and device registration;
- notification permission allowed and denied;
- offer receipt, accept, decline and expiry;
- race where another candidate accepts first;
- offline accept queued then reconciled;
- QR present and scan from another phone;
- QR scan from printed paper;
- expired, revoked, wrong-scope and replayed QR;
- online redeem and offline verification states;
- start/stop location-sharing foreground service;
- start/join Local Only Hotspot and NSD discovery;
- Kor Relay join-fingerprint mismatch rejection;
- local contribution relay and later reconciliation;
- connectivity loss/recovery during a mission;
- `.eml` import and attachment constraints;
- loss/revocation of a device session;
- app process death during queued synchronization.

## Contract generation

OpenAPI and JSON Schema in `openapi/` and `schemas/` are source contracts. Generated Kotlin/server models MUST NOT be hand-edited. CI SHOULD regenerate and fail on unexpected diffs.

## Dependency policy

Dependencies MUST have a clear product purpose. Avoid SDKs that collect data unrelated to core functionality. Any SDK affecting Google Play Data Safety, location, identifiers, advertising, analytics or diagnostics MUST undergo privacy/security review before addition.

## Release provenance

A production build SHOULD record:

- git commit SHA;
- version name/code;
- build timestamp;
- dependency lock/SBOM identifier;
- signing identity reference;
- migration version;
- Kor Service/API and IK/Profile compatibility range.

## Branch and review policy

Changes affecting mandate cryptography, identity, authorization, EkoH gating, sensitive transport policy, foreground location, deletion/retention, or Play permissions require security/privacy review in addition to ordinary code review.

## Ariane-aligned service gates

For the Kor Python service, mirror the supplied Ariane release-gate shape where applicable:

- Python 3.14 CI target;
- dependency sync/lock with `uv`-compatible workflow;
- `compileall`/static import sanity;
- pytest;
- OpenAPI/schema lock validation;
- frontend TypeScript typecheck/Vitest/Playwright only if a Kor operator web surface is created;
- end-to-end startup readiness checks;
- artifacts/logs retained on CI failure.

Android maintains its own Gradle/lint/unit/instrumented/Compose accessibility gates.


---

<!-- Source: 34_MIGRATION_AND_COMPATIBILITY.md -->

# Migration and Compatibility

## Compatibility principle

Kor 0.4 is an architectural correction of Kor 0.3 around the established Interaction Kernel. Human capabilities remain; duplicated canonical interaction semantics are removed.

Migration MUST preserve evidence/history. Signed historical Korio v1 envelopes are not rewritten as though they had originally been IK interactions.

## 0.3 → 0.4 semantic changes

| Kor 0.3 concept | Kor 0.4 meaning |
|---|---|
| `KorioEnvelope` canonical-ish message | `KorioProjection` of canonical IK interaction/protocol record |
| `korio_id` | legacy source ID; new canonical interaction uses IK `id`; projection uses `projection_id` |
| Korio `kind` | non-canonical `presentation.kind`; use-case semantics come from IK Profile |
| Korio correlation/reply graph | IK `correlation_id` / `causation_id`; email/thread grouping is projection |
| Korio authority fields | IK `authority` claims + receiver/Profile policy |
| Local Command | `PendingInteraction` containing complete IK envelope |
| Korio receipt | split into IK Receipt vs Kor Delivery Receipt vs execution evidence |
| `DispatchOffer` gateway state | owner/Profile interaction + Kor Task Offer projection; Orgo remains assignment authority |
| `MandateCredential` Kor authority object | Kor `MandatePresentation` of authority/credential/artifact material governed by IK/Profile/domain policy |
| Kor Gateway | Kor Service / interaction adapter; no generic business authority |
| Korio signing | projection/package integrity only; not replacement operational authority |

## Legacy identity mapping

For a historical Korio v1 record:

```text
legacy_korio_id
   ↓ migration map
legacy source artifact / migration record
   ├── resulting IK interaction id (if semantically converted)
   └── projection_id(s)
```

Never silently reuse a legacy `korio_id` as an IK `id` unless a controlled migration contract explicitly guarantees uniqueness/format/semantic identity and records the conversion.

## Conversion strategies

### Historical immutable record

If a v1 Korio is historical evidence only, preserve it as a legacy artifact with digest and render it through a compatibility viewer. Do not manufacture new business effects.

### Pending actionable record

If an old offline command is still pending, migrate only when its meaning maps deterministically to a known IK Profile. Build a new IK envelope, retain the legacy artifact/ref, and record the mapping/audit reason.

Ambiguous privileged commands require human/operator review.

### Existing email

Existing email `Message-ID` and thread metadata remain valid transport history. Link them to new IK/projection IDs through explicit migration mappings.

## Orgo compatibility

Kor 0.4 does not assume new Orgo table states. Task/Case/assignment state remains Orgo-owned. Kor uses admitted IK Profiles/boundaries to request effects and observe committed changes.

If an Orgo deployment lacks a required Profile adapter, that integration is incomplete; Kor does not compensate by becoming the canonical owner of Orgo work state.

## Schema evolution

Top-level 0.4 Kor schemas define only Kor-owned projection/transport/local state. Legacy 0.3 schemas are retained under `schemas/legacy/0.3/` for migration.

IK schemas are pinned external dependencies and are not forked under `schemas/`.

## Android database migration

Database migration should:

1. add canonical `interaction_id` and `projection_id` columns/tables;
2. preserve legacy IDs in explicit legacy fields/mapping tables;
3. convert local commands to `PendingInteraction` only when deterministic;
4. split transport receipts from IK protocol receipts;
5. rebuild Korio threads from IK relations/domain context;
6. preserve artifact digests/source references;
7. regenerate projections rather than treating legacy rendered text as canonical semantics.

## Relay compatibility

Relay v2 capability negotiation distinguishes IK records, Korio projections and delivery receipts. Legacy v1 peers may be supported through an explicit compatibility adapter that treats v1 Korio envelopes as opaque legacy artifacts unless deterministic mapping is available.

No downgrade may weaken mandatory authority/security checks.

## QR compatibility

Legacy Kor `MandateCredential` QR payloads remain verifiable only under their original versioned signing/policy contract. New QR generation uses `MandatePresentation` bound to the established authority/domain model.

## Removal policy

Legacy readers/migration code can be removed only after retention/support policy permits and no required historical artifacts depend on them. Migration history itself remains auditable.


## 0.6 → 0.7 adaptive-surface compatibility

The executable 0.7 runtime preserves 1.0/1.1 input compatibility while enabling 1.2.

`kor.surface/1.2` is backward compatible with the existing surface identity/navigation model. Migration principles:

1. existing `1.0`/`1.1` surfaces keep their current minimal rendering;
2. new `blocks[]` are optional and never required to interpret an old surface;
3. owner `revision`/freshness is additive; clients without it fall back to the existing created/expiry behavior without claiming stronger freshness;
4. local timestamp-only seen/dismiss state migrates conservatively — it must not suppress a new owner revision when the mapping is uncertain;
5. new interruption/dismissal policy defaults safe: unknown critical semantics cannot become locally dismissible by migration;
6. unsupported required blocks use explicit fallback or disable the consequential path;
7. navigation keys/owner refs remain stable across the upgrade.

No migration may convert local `dismissed_until` into owner acknowledgement or completed work.


---

<!-- Source: 35_KORIO_PROTOCOL.md -->

# Korio Semantic Projection Contract

## Purpose

A **Korio** is the human-facing semantic projection of a canonical IK interaction or IK protocol record. The ordinary-language phrase “I got a Korio” remains correct: it means a person received a human presentation of an underlying interaction.

Korio is intentionally transport-independent and medium-independent. It can be rendered as Android UI, Markdown, plain text, HTML email, semantic constellation, voice or compact local-relay content.

## Core rule

> **Korio projects canonical meaning; it does not replace canonical meaning.**

A Korio MUST NOT redefine or own:

- IK interaction `id`;
- IK `class`;
- Profile identity/version;
- source/target semantics;
- `correlation_id` / `causation_id`;
- `idempotency_key`;
- cross-system authority semantics;
- owner-domain business state;
- IK protocol Receipt semantics.

## Identity model

```text
IK interaction id             canonical cross-system identity
        │
        ├── projection_id      one Korio projection/version
        ├── Message-ID         one SMTP representation
        ├── delivery_id        one relay/channel delivery
        └── notification_id    one device notification
```

Multiple Korio projections MAY reference one IK interaction when audience, locale, medium or accessibility requirements differ.

A new human action that changes meaning creates a **new IK interaction**, not a mutation of the original interaction.

## Canonical Korio projection

The Kor-owned projection schema is [`../schemas/korio.schema.json`](../schemas/korio.schema.json).

Illustrative form:

```json
{
  "projection_specversion": "korio/2.0",
  "projection_id": "korio_01...",
  "interaction_ref": {
    "id": "01...",
    "specversion": "ik/1.1",
    "class": "event",
    "profile": {
      "id": "orgo.task.offer.published",
      "version": "1.0.0"
    }
  },
  "audience": {
    "subject_ref": "person:...",
    "locale": "fr-CA"
  },
  "presentation": {
    "kind": "task_offer",
    "title": "Besoin de transport",
    "summary": "Transporter le matériel avant 14:50"
  },
  "actions": [
    {
      "action_id": "accept",
      "label": "Accepter",
      "interaction_profile": {
        "id": "orgo.task.offer.respond",
        "version": "1.0.0"
      },
      "requires_confirmation": true
    }
  ],
  "renderings": [
    {"media_type": "text/markdown", "digest": "sha256:..."}
  ],
  "created_at": "2026-09-30T20:00:00-04:00"
}
```

`presentation.kind` exists for human UX/iconography. It is not a protocol class or authority type.

## Human semantics

Kor MUST render enough information for a person to understand:

- what happened or is requested;
- who/what context is involved, subject to disclosure policy;
- what deadlines or validity windows matter;
- what action is available;
- what happens after the action;
- whether the current state is local, delivered, accepted, completed or conflicted;
- where authority/provenance can be inspected when relevant.

## Actions

A Korio action is an affordance that describes how a deliberate human choice maps to a new IK interaction.

An action definition MAY include:

```text
action_id
label
interaction_profile { id, version }
operation?
confirmation policy
required input schema?
offline_allowed
biometric/local-presence requirement?
expiry presentation
```

The actual IK envelope is built at action time with canonical source/target/subject/authority/correlation/causation/idempotency semantics.

GET/navigation operations MUST NOT silently create consequential domain effects.

## Correlation and threading

Korio grouping uses IK relationships as canonical inputs.

A reply can be displayed in the same thread because its new IK interaction carries the relevant `correlation_id` and/or `causation_id`. Email threading headers and Kor UI grouping are projections of that relation, not replacements.

## Renderings

Each Korio can have one or more renderings:

- `text/markdown` low-bandwidth baseline;
- `text/plain` fallback;
- HTML email;
- Android structured UI;
- semantic constellation;
- speech/voice text;
- compact relay representation.

A rendering SHOULD be reproducible from the projection and pinned rendering profile/version where practical.

Security-sensitive or decision-relevant meaning MUST remain available in a non-spatial structured representation.

## Portable packages

For email/relay/offline exchange, a Korio package MAY contain:

```text
Korio projection
+ canonical IK envelope or protocol record when policy permits
+ ArtifactRefs / authorized artifact bytes
+ projection integrity metadata
+ transport metadata
```

A portable package does not create a second authority layer. The embedded IK record remains canonical for interaction semantics.

## Signing and integrity

A Korio projection MAY be signed or content-digested to protect presentation integrity and bind it to an interaction reference. Such a signature proves integrity/origin according to the signing profile; it MUST NOT be interpreted as substituting for IK/Profile/domain authority admission.

High-value actions are authorized against the resulting IK interaction and owner policy, not merely because the visible Korio was signed.

## Projection status

Kor may show status such as:

```text
LOCAL_ONLY
QUEUED
TRANSPORTED
IK_ACCEPTED
IK_REJECTED
OWNER_CONFIRMED
COMPLETED
CONFLICT
FAILED
```

These are UI/projection states. They do not alter the canonical IK envelope or owner-domain lifecycle.

`IK_ACCEPTED` MUST NOT be relabeled as `COMPLETED` unless terminal domain semantics actually support that conclusion.

## Audience and disclosure

Kor projection generation applies reader/permission policy before rendering. Different authorized users may receive different projections of the same underlying interaction.

Projection differences MUST NOT change the canonical effect requested by an action without creating a distinct interaction/Profile semantics.

## Semantic constellation relationship

A Korio may be an entry point into a semantic neighborhood. The constellation can include concepts, owner-domain references, artifacts and related interactions. Spatial layout is presentation state only.

## Email relationship

Email is one rendering/transport of the Korio projection. The same interaction can be opened in Kor without changing canonical identity.

Recommended identity headers:

```text
X-Kor-Interaction-ID: <IK id>
X-Kor-Projection-ID: <projection_id>
X-Kor-Profile: <profile-id>/<version>
```

These headers are convenience metadata; the canonical portable IK record, if included, must be validated independently.

## Compatibility

Korio projection format versions use their own namespace (`korio/2.0`) and can evolve independently of IK Core as long as they continue to reference and preserve canonical IK semantics.

Breaking changes to projection fields do not authorize changes to IK meaning.


---

<!-- Source: 36_LOCAL_RELAY_HOTSPOT.md -->

# Local Kor Relay / Hotspot Mode

## Goal

Allow nearby Kor devices to exchange authorized human projections, canonical IK interactions and artifact packages without Internet.

The relay is transport infrastructure. It does not become an interaction kernel, workflow authority or owner-domain database.

## Network primitive

Android host mode uses Local Only Hotspot where supported, with NSD/local discovery for Kor service presence. Deployment may use equivalent LAN transport when platform constraints require it.

## Topology

```text
            Phone B
               │
Phone C ─── Relay Host ─── Phone D
               │
            Phone E
```

The complete target uses a bounded star relay topology for deterministic discovery, policy, caching and battery behavior. Arbitrary multi-hop mesh routing is not implied.

## Relay responsibilities

A relay may perform:

- authenticated discovery/join;
- secure session establishment;
- capability negotiation;
- payload framing/chunking;
- backpressure;
- cache/dedupe;
- recipient routing within the local session;
- transport delivery receipts;
- temporary artifact transfer permitted by policy;
- later upstream forwarding without changing canonical interaction identity.

A relay may transport payload classes such as:

```text
ik_interaction
ik_receipt
korio_projection
artifact_ref
artifact_chunk
semantic_package
trust_bundle
kor_delivery_receipt
```

## What relay MUST NOT do

- mint replacement IK IDs for existing interactions;
- redefine correlation/causation;
- generate business authority because it is host;
- mark a command succeeded because it was cached;
- resolve Orgo assignment races;
- validate Kristal truth;
- convert a stale offline credential into online-valid authority;
- alter signed/canonical payload content in transit.

## Join

A participant joining a relay establishes device/session identity and negotiated capabilities. Join proves only what the handshake actually authenticates. Organization/role authorization remains separate.

## Local authority

If a participant submits a complete IK command offline, the relay may store/forward it. The target owner later authenticates, validates, authorizes and admits it.

If a deployment permits a command to be acted on locally before the normal owner is reachable, that requires an explicit delegated authority contract under the relevant Profile/domain policy. Relay hosting alone is never that delegation.

## Delivery receipts

Relay transport receipts use Kor's `KorDeliveryReceipt` contract and are labeled as local transport facts.

```text
relay accepted package
≠ target IK participant accepted interaction
≠ owner-domain effect succeeded
```

## Dedupe

Relay dedupe can use:

- payload digest;
- IK interaction `id`;
- projection `projection_id`;
- artifact digest;
- transport `delivery_id`.

Dedupe MUST preserve distinct interactions even when their human renderings are identical.

## Security

The relay session uses authenticated encrypted transport according to [`47_SECURITY_PROTOCOL_PROFILE.md`](47_SECURITY_PROTOCOL_PROFILE.md). Payload-level signatures/digests remain verifiable end-to-end where present.

Relay peers do not receive full credential portfolios by default. Minimum-disclosure presentations and trust bundles are scoped to the session/purpose.

## Disconnect/reconnect

Clients retain their own canonical/pending records. Reconnect may retransmit safely because interaction identity/idempotency remain stable.

## Privacy

The host may learn network-level participant and timing information. UI/policy must make local-host participation visible and minimize exposed payload/routing metadata.


---

<!-- Source: 37_TECHNOLOGY_STACK.md -->

# Technology Stack

**Baseline:** 2026-09-30. Versions are pinned in implementation catalogs/lockfiles, not in prose unless compatibility requires it.

## Android application

### Language: Kotlin

Use Kotlin as the only first-party Android implementation language except generated Java-compatible bindings. Coroutines and `Flow` provide structured concurrency and reactive state.

### UI: Jetpack Compose + Material primitives + owner-surface projection + contextual semantic constellation

Reasons:

- modern Android-native UI;
- accessibility semantics and dynamic layout support;
- clear state-driven rendering for offline/sync states;
- easy adaptive layouts for phones/tablets.

The Kor visual system layers product tokens on Material primitives. Normal owner-surface projections use conventional Compose navigation/lists/cards/detail layouts optimized for sparse phone pages. When a semantic constellation is opened contextually, it uses a custom Compose `Layout` for accessible concept elements and Canvas/draw layers for relations/motion; it is not an opaque WebView.

### Architecture: feature modules + unidirectional data flow

Recommended modules:

```text
:app
:core:model
:core:contracts
:core:crypto
:core:network
:core:database
:core:sync
:core:design
:feature:inbox
:feature:korio
:feature:project
:feature:tasks
:feature:roles
:feature:credentials
:feature:mandates
:feature:scanner
:feature:evidence
:feature:nearby
:feature:availability
:feature:settings
```

UI reads immutable state from ViewModels/use cases and emits intents. Persistence/network code never directly controls UI widgets.

### Local database: Room

Use Room for:

- Korio headers/projections and representation metadata;
- bounded semantic packages/concept neighborhoods;
- EmailArtifact metadata/source references (raw bytes may live in protected file/object storage);
- thread/context projections;
- task bundles;
- delivery/reconciliation state;
- pending IK interaction queue;
- evidence drafts;
- relay cache index;
- trust bundle metadata.

Sensitive fields are encrypted at application level when needed. Android file-based encryption provides device-at-rest baseline; Android Keystore protects wrapping keys.

### Preferences: DataStore

Use DataStore for non-secret application preferences and feature flags cached locally. Never store bearer tokens or private signing keys in plain preferences.

### Key storage: Android Keystore

Use Keystore-backed keys for device signing/key agreement where supported. Private device keys are non-exportable where hardware/device capabilities permit. Server/issuer signing keys belong in server KMS/HSM infrastructure, never in the APK.

### Background/retry: WorkManager

Use WorkManager for persistent synchronization, deferred uploads, receipt flush, trust-bundle refresh and cleanup. Android recommends WorkManager for work that must survive app exit/restart. Coroutines handle foreground/in-process tasks.

### Push: Firebase Cloud Messaging

FCM is an online wake-up/delivery hint. Push bodies should contain minimal sensitive data. On receipt, Kor synchronizes Korio projections, relevant IK records and authoritative owner-domain projections. FCM delivery is not proof of user acceptance or canonical commit.

### QR/barcode: CameraX + bundled ML Kit Barcode Scanning

Use custom CameraX UI with the **bundled** ML Kit barcode model so mandate scanning works immediately offline after installation. Restrict detector formats to QR (and optionally Aztec later) for speed and reduced ambiguity.

Google’s ML Kit documentation states barcode scanning runs on-device/offline; the bundled model avoids a first-use model download.

### Local connectivity: Local Only Hotspot + NSD

Kor Relay baseline:

- `WifiManager.startLocalOnlyHotspot()`;
- `NEARBY_WIFI_DEVICES` on Android 13+;
- NSD/DNS-SD service advertisement/discovery;
- TCP/TLS local application protocol.

Alternative local-transport adapters may be added only behind the same `LocalTransport` contract and must preserve the relay authority/identity invariants.

### Location

Use platform/Fused location through an abstraction. Location sharing is user-started, task-scoped and visible. A foreground service of type `location` is used only while a session is actively sharing and only after foreground user action/permissions.

### Authentication

Protocol: OAuth 2.0 / OpenID Connect Authorization Code with PKCE in system browser/custom tab. Prefer passkeys or strong identity-provider methods where tenant infrastructure supports them. Access tokens are short-lived; refresh/session material is stored using platform-secure facilities and tenant policy.

Do not implement password collection directly in Kor unless there is a separately approved identity architecture.

## Interaction Kernel bindings

Kor MUST generate or consume bindings from the pinned canonical IK schemas/Profile descriptors. The app/service contract layer keeps IK types distinct from Korio projection types. No Kor-owned schema may become a forked envelope definition.

Recommended package boundary:

```text
packages/ik-bindings     generated/pinned external canonical types
packages/korio           Kor projection/rendering types
services/kor/adapters/ik boundary validation/admission/emission
```

## Wire formats

### Cloud APIs

- HTTPS;
- JSON for general APIs;
- OpenAPI 3.1 contract;
- ETag/revision fields for optimistic concurrency;
- IK `idempotency_key`/request fingerprint semantics for retryable logical effects.

### Compact/signed objects

- deterministic/canonical CBOR;
- COSE-style protected signature envelope;
- ES256 (ECDSA P-256 + SHA-256) baseline profile;
- explicit `kid`, issuer and algorithm allowlist;
- Base64url only when embedding binary in text; QR can encode compact bytes through an agreed textual/binary profile.

### Local Kor Relay

- TCP/TLS 1.3-oriented secure channel;
- length-delimited CBOR frames;
- bounded frame size;
- content digests;
- resumable chunk transfer for attachments.

Do not invent canonical interaction serialization per feature; cross-system semantics map to the pinned IK contracts/Profiles, while Kor transports carry Korio projections and authorized artifacts.

## Ariane-aligned service stack

The supplied Ariane reference implementation is the default alignment point for Kor service-side infrastructure. Unless a concrete integration requirement justifies divergence, use:

- Python 3.14 release/CI target with compatibility declared in lockfiles;
- FastAPI HTTP service;
- Pydantic v2 + pydantic-settings contracts/config;
- Uvicorn ASGI runtime;
- httpx for HTTP adapters;
- JSON Schema/OpenAPI contract validation;
- pytest;
- `uv`-compatible dependency workflow;
- ports/adapters / anti-corruption layers;
- content-addressed immutable artifacts where appropriate;
- explicit registry/version/pin concepts for semantic, trust and policy packs;
- fail-closed authority/security checks.

A web operator/control-plane surface, if needed, should align with Ariane's TypeScript + React + Vite + pnpm + Vitest + Playwright + OpenAPI type generation stack rather than introduce an unrelated framework.

### Service persistence requirements

Physical infrastructure remains deployment-specific, but service adapters require durable/idempotent storage semantics for projection delivery, pending interaction emission, source artifacts, transport receipts, devices and reconciliation. Large email/evidence artifacts belong in object/source storage with digests; transactional metadata belongs in a durable relational/transactional store. Queue/outbox processing and KMS/HSM integration remain recommended deployment capabilities.

See [`55_ARIANE_ALIGNMENT.md`](55_ARIANE_ALIGNMENT.md).

## Semantic processing

Heavy SemantiK Architect work remains upstream. Kor receives versioned semantic packages plus human projections. Android adds a lightweight local navigation runtime capable of bounded focus/neighborhood traversal, deterministic ranking/clustering and action/projection lookup. This is sufficient for a native semantic constellation without performing full NLP/LLM processing on-device.

Low-bandwidth human delivery uses `text/markdown; charset=UTF-8; variant=CommonMark`. The same semantic source can generate Markdown, plain text, HTML and app constellation projections.

## Dependency policy

- Prefer AndroidX/Jetpack and well-maintained standards-based libraries.
- Every third-party dependency must have license review, security update path and removal strategy.
- No advertising SDK.
- No SDK whose primary business model requires cross-app behavioral tracking.
- Analytics must be self-hostable or contractually/privacy reviewed and disabled for sensitive content by default.
- Use a Gradle version catalog and dependency verification.

## Build and quality

- Gradle Kotlin DSL;
- Android App Bundle release;
- R8/minification for release after compatibility tests;
- reproducible CI inputs where practical;
- unit, instrumentation and contract tests;
- static analysis (`lint`, Kotlin compiler checks, formatting/lint tool selected by team);
- dependency/SBOM generation;
- signed release through controlled Play Console pipeline.


---

<!-- Source: 38_APP_UX_AND_INFORMATION_ARCHITECTURE.md -->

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


---

<!-- Source: 39_BRAND_AND_IDENTITY.md -->

# Kor Brand and Identity

## Name

**Kor** is the product/network name.  
**Korio** is one human-facing operational projection in Kor; in ordinary product language it can simply be called a message.  
Plural: **Korios**.

Recommended pronunciation:

- French: *Kor* / *ko-ree-o* (Korio)
- English: “core” or short “kor” / “KOR-ee-oh”

The brand does not require one pronunciation to be “correct” as long as product copy remains consistent.

## Brand story

Kor takes inspiration from the **cor**: a horn used to make a signal travel farther than a human voice. A short sequence, a sustained tone or a recognizable variation can encode meaning shared by a group. Visual signals can do the same: a flag, icon, gesture or marker can communicate a known intent at distance.

Kor translates that idea into modern coordination. A Korio is a compact signal with context. It can say, in effect:

- information is needed;
- help is available;
- this role is offered to you;
- act before this time;
- this scoped authority applies to this action;
- this step is complete;
- new evidence changed the situation.

The historical signaling metaphor includes military uses, but **Kor’s brand is not militaristic**. Its product identity is civic, scientific, community, operational and human: people coordinating around a shared purpose.

The name also echoes **core / cœur**: coordination works when the right signal reaches the right people and returns useful information to the shared center.

## Brand essence

**From signal to coordinated action.**

Kor should feel:

- clear rather than noisy;
- capable rather than dramatic;
- trustworthy rather than authoritative-by-appearance;
- fast without being reckless;
- useful offline, not cloud-dependent;
- human, not bureaucratic;
- serious about privacy without making privacy settings incomprehensible.

## Product promise

> **Kor puts the Konnaxion and Orgo context you need in your pocket: the right World, the next action, a clear status, and offline/field capabilities when the situation requires them.**

Korio, email, QR, local relay and semantic exploration support that experience; they are not the product taxonomy.

This is positioning copy, not a guarantee that all server/telephony/data costs are free to every organization. Store copy must accurately describe any paid organizational services if introduced later.

## Tagline candidates

Canonical working line:

> **Kor — From signal to coordinated action.**

Short alternatives for specific surfaces:

- **Signal. Coordinate. Act.**
- **The signal that connects action.**
- **Coordination that keeps working.**
- **A signal people can act on.**

Do not use slogans implying guaranteed rescue, universal trust or perfect connectivity.

## Naming architecture

| Name | Use |
|---|---|
| Kor | application, network/protocol family and user-facing product |
| Korio | human-facing semantic projection/message of a canonical IK interaction |
| Kor Relay | local hotspot/relay mode |
| Kor Service | Ariane-aligned online transport/mobile coordination service (legacy 0.3 material may say Gateway) |
| Kor Join | user-facing flow to enter a local Kor network |
| Kor Mandate | optional user-facing shorthand for a scoped mandate presentation; canonical authority semantics remain IK/Profile/domain-owned; Kor object is MandatePresentation |
| Korios | inbox label / plural |

Avoid “Kor Engine” for Orgo-owned workflow logic.

## Voice

### Clear

Say what happened and what remains uncertain.

Good: “Saved on this phone. Not yet synchronized.”  
Bad: “Done!” when only local state exists.

### Action-oriented

Good: “Accept by 14:05. Deliver by 14:40.”  
Bad: “Urgent action may be required in a timely manner.”

### Non-judgmental

Good: “Credential not available for this role.”  
Bad: “You are not trusted.”

### Precise about validation

Good: “Mandate signature valid; revocation could not be checked offline.”  
Bad: “Verified” without saying what was verified.

### Calm under pressure

Urgency comes from facts, deadlines and system behavior, not panic language.

## Korio as a word

Use as a normal countable noun:

- “You received a Korio.”
- “Send a Korio.”
- “This Korio needs a response.”
- “Three Korios are waiting to sync.”

Do not use Korio as a verb in canonical copy initially. Let natural language evolve before standardizing “to korio” or similar.

## Icon/logo direction

The logo should be abstract enough to avoid looking like a military insignia or literal brass instrument. Recommended concepts:

- a compact **K** whose open side emits two signal arcs;
- a circular core with one directional pulse;
- a horn/bell silhouette reduced to a neutral signal cone;
- two opposing arcs suggesting input/output around a center.

Requirements:

- recognizable at 24×24 dp;
- works monochrome;
- no fine internal lines;
- no shield/badge motif as the primary mark;
- no radio-wave cliché with excessive concentric rings;
- icon must remain distinct from emergency-services marks.

Actual trademark and icon clearance must occur before public branding is frozen.

## Visual palette — working tokens

These are implementation starting points, not legally protected brand assets:

| Token | Hex | Use |
|---|---|---|
| `kor.ink` | `#101820` | primary dark/text/background |
| `kor.signal` | `#FFC857` | signal/accent; use dark text |
| `kor.action` | `#2F6FED` | interactive/action surfaces |
| `kor.paper` | `#F7F8FA` | light background |
| `kor.verified` | `#16794B` | confirmed valid state |
| `kor.critical` | `#B42318` | critical/invalid/destructive state |

Verified contrast examples against intended text colors meet WCAG AA for normal text at the documented combinations; teams must retest after Material tonal transformations.

Status must never rely on color alone.

## Typography

Use platform/system typography through Material 3 by default. Brand recognition should come from mark, spacing, signal motif and copy—not a mandatory custom font that increases APK size or licensing complexity.

## Sound and haptics

The “cor” story can inspire a **short, restrained Kor notification motif**, but:

- system/user notification settings always win;
- no imitation of civil emergency sirens;
- no startling military bugle imitation;
- urgent sounds are opt-in/category-controlled;
- every audio cue has visual/haptic equivalent;
- accessibility and quiet-hours behavior are respected.

A future branded sound can use 2–3 simple tones whose rhythm is recognizable without encoding secret semantic meanings users must memorize.

## Store positioning

Primary category language should emphasize coordination/productivity/community operations, not surveillance or emergency guarantees.

Suggested short description:

> **Your Konnaxion and Orgo context, simplified for action on your phone—even when connectivity is limited.**

Store screenshots should show ordinary scenarios as well as high-pressure ones: museum field project, equipment pickup, local relay, task mandate and offline sync.

## Brand safety

Do not imply:

- credentials make a person morally trustworthy;
- Kor replaces emergency services;
- a local relay guarantees delivery;
- offline validation is identical to live issuer validation;
- Kor can legally authorize an action unless the configured issuer actually has that authority.


---

<!-- Source: 40_VISUAL_AND_INTERACTION_SYSTEM.md -->

# Visual and Interaction System

## Design objective

Kor’s UI must let a user distinguish **signal**, **request**, **commitment**, **authority**, **verification** and **synchronization** at a glance without becoming visually militarized or alarm-heavy.

## Semantic visual tokens

Use shape + text + icon + color:

- information: neutral info icon + label;
- action required: action icon + deadline;
- time critical: timer/clock + explicit remaining time;
- verified online: check + “Online confirmed”;
- verified offline: check-outline + “Offline — revocation not confirmed”;
- invalid/revoked: stop/error icon + reason;
- queued offline: device/queue icon + “On this device”;
- relayed locally: nearby/relay icon + “Sent to local relay”;
- owner confirmation: server/check icon + “Confirmed by owner.”

## Korio presentation kind icons

Icons are secondary to text. Suggested Material-symbol semantics:

- invitation — person/add or event invitation;
- information request — help/search/question;
- contribution — add note/upload;
- alert — notification important;
- task offer — assignment/add task;
- assignment — assignment turned in/person check;
- mandate — verified user/credential;
- receipt — receipt/check;
- status — sync/activity;
- revocation — block/remove.

## Cards

A Korio card has three visual zones:

```text
[context + source/context]      [time / deadline]
[kind icon] Title
summary or requested action
[status chips]                    [primary action]
```

No more than one dominant primary action per card.

## Deadline display

Always show exact time in detail, even if relative time is used in list:

- list: “Accept in 4 min”;
- detail: “Accept by 14:05 (4 min). Complete by 14:40.”

If device time differs materially from trusted server time, display a warning and use server-adjusted countdown.

## Motion

Motion communicates state transition, not urgency theater. Avoid flashing. Critical alerts use persistent layout and clear sound/haptic policy rather than aggressive animation.

## QR

QR presentation:

- quiet zone preserved;
- high contrast;
- no logo obscuring modules unless error-correction tests prove it safe;
- human-readable expiry and purpose adjacent;
- brightness boost optional and reversible;
- screenshot policy determined by mandate sensitivity, not globally disabled.

## Local network screen

Hosting state uses a recognizable “signal center” motif: central Kor mark with participant nodes. This is informational; do not imply exact physical positions.


## Primary page visual grammar

The signature Kor surface is a **quiet, sparse mobile projection** of an owner-domain page.

Recommended order:

```text
context / World
large title
one short state/announcement

large primary action

2–4 compact stats

small relevant/recent content set
secondary “See more” path
```

Visual rules:

- one action is clearly dominant; secondary actions do not compete with it;
- large touch targets and generous spacing matter more than dashboard density;
- statistics are compact, labeled and understandable without decoration;
- the owner context remains visible enough that the user knows where they are;
- information density increases only after the user enters detail;
- avoid grids of equally weighted cards that reproduce desktop complexity on a phone.

## Adaptive block visual grammar — 0.7 runtime

Adaptive detail blocks must feel like one Kor system, not a collection of mini-apps. Shared rules:

- context/World and owner identity remain recoverable;
- one local dominant action at a time;
- block headings describe the human purpose, not protocol internals;
- critical/required state uses persistent text + icon + shape, never color alone;
- freshness is adjacent to the content/action it qualifies when material;
- local/queued/sent/admitted/owner-confirmed states use the same status vocabulary across checklist, capture, evidence and forms;
- maps, graphs and comparisons have accessible non-spatial/non-tabular alternatives;
- optional blocks may collapse; required safety content must not be hidden behind an unlabeled disclosure control.

### Attention slots

Landing-page attention uses visually stable slots rather than an endlessly re-sorted feed. The dominant action does not jump between positions because a low-priority card changed.

### Cross-World critical rail

When policy permits, a cross-World critical pointer is visually distinct from normal cards but remains compact. It shows the minimum safe context, reason and action to open the source World. It does not display a foreign World's full stats/list in the current World.

### Freshness tokens

Use explicit labels such as:

- `Updated 2 min ago`;
- `Aging — verify soon`;
- `Stale — last update 14:37`;
- `Expired — refresh required`;
- `Freshness unknown`.

Color may reinforce but never replace the wording.

## Constellation visual grammar

The constellation is a contextual exploration surface, not the universal Kor home. When used:

- focus is visually dominant but not coded as “more true”;
- relation families use consistent line/icon/label semantics;
- node size may encode bounded salience only when explainable;
- source/verification/sync state uses explicit labels/icons, not proximity alone;
- recentering preserves continuity and supports reduced motion;
- no force-directed jitter after the layout is considered settled;
- users can switch to a structured list/tree with equivalent content/actions;
- a clear route returns to the owner-domain page that opened the constellation.

Concept shapes may differ by semantic family (person, place, resource, task/action, evidence/source, role), but shape is redundant with text/icon for accessibility.

## Email visual principle

Email HTML, when generated, is a progressive enhancement over the same Markdown meaning. No remote image or brand graphic is required to understand the Korio. Minimal mode is intentionally typographic and compact.


---

<!-- Source: 41_COPY_LANGUAGE_AND_LOCALIZATION.md -->

# Copy, Language and Localization

## Languages

Kor should be internationalizable from first implementation. Initial product languages can be selected by release plan; architecture must support at least English and French without structural changes. **All app chrome must use locale resources; hard-coded production UI strings are non-conformant.**

## Canonical terms

Do not translate product names:

- Kor
- Korio / Korios
- Koali
- Orgo
- EkoH
- Kristal
- SemantiK Architect
- Interaction Kernel / IK

Domain terms may be localized.

## French examples

- “Nouveau Korio du Musée X.”
- “Répondre avant 14 h 05.”
- “Tâche confirmée par Orgo.”
- “Enregistré sur ce téléphone — pas encore synchronisé.”
- “Mandat valide hors ligne — la révocation actuelle n’a pas pu être vérifiée.”
- “Démarrer un réseau Kor local.”

## English examples

- “New Korio from Museum X.”
- “Respond by 2:05 PM.”
- “Assignment confirmed by Orgo.”
- “Saved on this phone — not yet synchronized.”
- “Mandate valid offline — current revocation status could not be checked.”
- “Start a local Kor network.”

## Do not collapse distinct concepts

Never use the same localized word for:

- delivered vs accepted;
- task acceptance deadline vs task due time;
- identity verified vs mandate valid;
- credential validated vs person trusted;
- local relay receipt vs IK acceptance vs owner-domain confirmation;
- offline signature valid vs online status current.

## Reading level

Primary instructions should be short and concrete. Advanced cryptographic/audit detail belongs under expandable detail without hiding important limitations.

## Semantic rendering

When text is generated/rendered by SemantiK Architect, Kor must retain:

- content language;
- source semantic/version reference;
- render version;
- timestamp;
- whether text is authoritative instruction, summary or explanatory rendering.

A translation must not silently change deadlines, numbers, legal scope or mandate terms.


## Email and low-bandwidth copy

Markdown Korios use natural prose first. Structured labels appear only when they remove ambiguity around action, timing, authority, quantity, safety or response options.

Preferred email action copy:

- “Open this Korio in Kor” / « Ouvrir ce Korio dans Kor »;
- “Reply before …” / « Répondre avant … »;
- “Complete before …” / « À accomplir avant … »;
- “Delivery reported by mail system” rather than “Read” for DSN;
- “Displayed by mail client” rather than “Read” for MDN `displayed`.

Qualify “accepted” precisely: human choice accepted, IK interaction accepted/admitted, and owner-domain effect confirmed are distinct states. Never use bare “accepted” where the distinction changes the user’s understanding.


## Adaptive attention and freshness copy — 0.7 runtime

Attention reason copy SHOULD use a small stable vocabulary:

- Action required / Action requise
- Safety update / Mise à jour de sécurité
- Due today / À faire aujourd'hui
- Overdue / En retard
- Waiting for you / En attente de vous
- Continue where you left off / Continuer où vous étiez
- Updated since your last visit / Mis à jour depuis votre dernière visite
- Pinned by you / Épinglé par vous

Dismissal verbs must reflect semantics:

- **Dismiss/Hide** only for optional presentation;
- **Snooze until…** only when deferral is allowed;
- **Acknowledge** only when it is an explicit owner/domain action.

Freshness copy SHOULD name time/source state rather than vague colors:

- “Last synchronized 2 min ago.”
- “Stale — last update at 14:37.”
- “Expired — reconnect before executing this action.”
- “Translation is older than the source version.”

Never say “up to date” unless the applicable owner freshness policy supports that claim.


---

<!-- Source: 42_KORIO_TRANSPORTS.md -->

# Korio Transports

## Principle

A Korio is a human semantic projection. Transports carry projections, canonical IK records where required, artifacts and transport metadata. They do not create a second business protocol.

## Email — universal federated transport

SMTP/MIME carries a complete human rendering plus interaction/projection references and, when policy requires, a portable canonical IK record or authorized artifacts.

Email `Message-ID` is transport identity; canonical interaction identity is IK `id`.

## Kor online sync

The Android app synchronizes Korio projections, owner-domain projections, IK Receipts/Events relevant to the user, artifact availability and local pending-interaction state through the Kor Service/IK adapters.

Push is a wake-up hint only.

## Low-bandwidth

`text/markdown` is the complete baseline rendering. HTML and images are enhancements. A low-bandwidth recipient must retain all decision-relevant facts and safe action syntax.

## Local Kor Relay

Local transport exchanges:

- complete IK interactions/protocol records permitted by policy;
- Korio projections/renderings;
- semantic packages;
- `ArtifactRef`s/authorized artifact chunks;
- trust bundles;
- Kor delivery receipts.

Relay receipt proves local transport acceptance only. It is neither IK acceptance nor Orgo/domain completion.

## QR

QR carries a compact Kor mandate presentation or reference. It helps present/verify authority material; it does not define an independent authorization system.

## Voice call

Voice is a human rendering/input channel. A spoken/DTMF response becomes a new Profile-specific IK interaction after deterministic interpretation and required confirmation.

## Transport invariants

Across every transport:

1. canonical IK identity remains stable;
2. projection/transport IDs remain scoped;
3. authority semantics are unchanged;
4. correlation/causation are not reconstructed from transport heuristics when canonical IK data is available;
5. delivery is not success;
6. retries preserve idempotency;
7. human-visible meaning remains complete enough for a safe decision.


---

<!-- Source: 43_LOCAL_AUTHORITY_AND_RECONCILIATION.md -->

# Local Authority and Reconciliation

## Problem

Kor is designed for disconnected field work, but connectivity loss must not create fictitious authority or a second owner-domain state machine.

## Authority sources

Authority for a consequential cross-system interaction comes from the established IK/Profile/receiver policy plus owner-domain rules. Possible inputs include authenticated subject identity, signed/delegated claims, organization policy, credential/artifact references and bounded offline delegations.

The following are never sufficient authority on their own:

- possession of a Korio;
- possession of a phone;
- being Kor Relay host;
- receiving an email;
- knowing a QR payload;
- having cached stale owner state.

## Offline interaction

Kor creates a complete IK envelope locally and labels it pending until a receiver can admit it.

A pending interaction has one canonical IK `id`. Transport retries, relay hops and email gateways do not create new logical interaction identity.

## Delegated offline authority

Where a domain permits local execution before the normal online owner can be reached, the delegation must be explicit and verifiable. It should constrain:

```text
issuer / authority kind
subject/holder
target capability or owner context
allowed Profile/operation/scope
validity interval
resource/location/amount constraints if applicable
revocation freshness policy
delegation depth if any
offline execution/redeem rules
```

Kor can present/verify this material, but the semantics belong to the relevant IK Profile/domain policy.

## Causality and ordering

Canonical interaction relationship uses IK `correlation_id` and `causation_id`. Owner-domain revisions remain canonical for mutable records.

Kor may store local monotonic/logical timestamps for UX and relay ordering, but those values do not supersede IK causality or owner revisions.

## Reconciliation states

```text
LOCAL_ONLY
QUEUED
TRANSPORTED
ACCEPTED
REJECTED
OWNER_CONFIRMED
COMPLETED
CONFLICT
FAILED
```

`ACCEPTED` means the receiver accepted/admitted processing according to the returned protocol semantics; it does not by itself mean business completion.

## Merge strategy

Kor reconciles by object type:

- IK envelope: immutable logical request/fact record;
- Korio projection: regenerate/update from canonical interaction + current authorized context;
- owner projection: replace/reconcile against owner revision/state;
- availability: Kor-owned versioned state if Kor is configured as owner;
- evidence draft: append/upload artifacts; never overwrite immutable captured source silently;
- relay delivery: append transport facts;
- semantic layout: local presentation state may merge independently.

No generic last-write-wins rule applies to owner-domain work state.

## Evidence preservation

When a pending action fails or conflicts, Kor preserves the attempted envelope, human-entered data and artifact digests according to retention/privacy policy so that audit/recovery can explain what happened.


---

<!-- Source: 44_CREDENTIALS_ROLES_AND_FILTERING.md -->

# Credentials, Roles and Contextual Filtering

## Principle

Kor must answer **“appropriate for this role in this context?”**, not **“is this a good/trusted person?”**

## Inputs

A qualification decision may use:

- validated credential references;
- issuer and credential status;
- expiry;
- EkoH contextual expertise signals;
- Orgo/organization policy;
- safeguarding requirements;
- availability window;
- geography/travel feasibility where consent/policy permits;
- conflicts of interest;
- training recency;
- human approval gates;
- task-specific limits.

## Example — hardware pickup

A person can be eligible when:

- voluntarily available;
- within feasible travel range;
- allowed to make/pick up purchases;
- any financial mandate/gate is satisfied;
- can meet the deadline.

No professional credential may be needed.

## Example — transporting a child

Eligibility can require, depending on organization/law/policy:

- appropriate driver credential/status;
- vehicle/insurance requirements;
- safeguarding/background authorization where lawfully applicable;
- explicit guardian/organization mandate;
- role-specific training;
- no relevant restriction/conflict;
- time/location feasibility.

Kor must not infer these requirements universally; configured policy defines them.

## Example — archaeology project

All nearby participants may submit observations. A basic filter can prioritize assignment of a **Review excavation context** role to people with validated archaeology-related credentials and relevant EkoH signals. Uncredentialed observations remain visible to authorized reviewers with their verification status.

## Credential minimization

Role matching should operate on claims such as:

```text
credential_type = archaeology_field_methods
issuer_trusted_for = museum_project_policy_v3
status = valid
expires_at > task_window
```

rather than copying complete documents into Kor.

## Explainability

When safe and privacy-preserving, show:

- “You received this because you opted into local field projects and have a validated archaeology credential relevant to this role.”

Avoid revealing sensitive internal risk flags or third-party data not appropriate to the user.

## No universal score

Forbidden product patterns:

- one 0–100 “trust score” visible across contexts;
- combining unrelated credentials into moral ranking;
- treating EkoH weight in one domain as authority in another;
- silently penalizing people for declining Korios;
- reputation gamification for high-risk roles.


---

<!-- Source: 45_PROTOCOL_VERSIONING.md -->

# Protocol Versioning and Compatibility

## Independent version surfaces

Kor distinguishes:

1. **IK Core/envelope version** — external canonical dependency;
2. **IK Profile versions** — use-case semantics;
3. **Korio projection format** — Kor-owned human projection contract;
4. **rendering profiles** — Markdown/email/voice presentation rules;
5. **Kor Relay transport protocol**;
6. **Kor Service API**;
7. **semantic package format**;
8. **owner mobile surface projection format** (`kor.surface/*`);
9. **Android application/database schema**.

A version change in one surface does not silently redefine another.

## IK baseline

Each Kor release pins/declares a compatible IK baseline. For this specification the referenced envelope semantics are `ik/1.1` / IK Core 1.1 family from the supplied baseline.

Kor MUST consume canonical IK schemas/bindings from the pinned dependency rather than copy/fork them as Kor-owned files.

## Profile rules

Profile compatibility is explicit by `id` + semantic `version`.

A renderer can claim support only when it understands all decision-relevant fields, authority requirements and action semantics required by that version.

Unknown consequential semantics fail closed. Read-only display MAY degrade to a safe generic view when policy permits and required fields can be shown without implying unsupported actions.

## Korio projection rules

Current target projection format: `korio/2.0`.

Projection evolution may add optional presentation metadata without changing the referenced IK interaction. Breaking projection changes bump the Korio projection major version.

## Capability negotiation

Email/relay/API clients MAY advertise supported:

- IK baseline;
- Profile IDs/versions;
- Korio projection versions;
- Markdown/rendering versions;
- relay protocol version;
- cryptographic algorithms;
- semantic package versions.

Negotiation does not allow weakening mandatory authority/security rules.

## Deprecation

Deprecated Profile/rendering/protocol versions remain documented with migration paths. A deployment MUST NOT reinterpret an old payload under a new semantic contract solely because field names look similar.

## Legacy 0.3

Kor 0.3 treated Korio as a canonical-ish message envelope with its own `korio_id`, correlation and authority fields. In 0.4 those contracts are legacy migration inputs only. See [`34_MIGRATION_AND_COMPATIBILITY.md`](34_MIGRATION_AND_COMPATIBILITY.md).


## Owner mobile surface rules

Current executable support: `kor.surface/1.0` and `kor.surface/1.1`.

Kor 0.7 implements `kor.surface/1.2`, adding optional adaptive semantic blocks, owner revision/freshness, interruption/dismissal policy and device capability/fallback metadata while retaining 1.0/1.1 compatibility.

Compatibility rules:

- unknown optional block kinds may degrade only when a declared safe fallback preserves meaning;
- unknown consequential/required block semantics fail closed;
- a client must never reinterpret a newer attention/freshness policy as weaker merely because it supports an older schema;
- surface-version negotiation is independent from IK/Profile versions; upgrading the phone projection does not redefine the underlying business interaction.


---

<!-- Source: 46_ANDROID_PERMISSIONS.md -->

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


---

<!-- Source: 47_SECURITY_PROTOCOL_PROFILE.md -->

# Security Protocol Profile

## Objectives

Kor protects human projections, device identity, local transport and high-value field actions while preserving IK's distinction between identity, authentication, trust, authority, admission and ownership.

## Canonical authority rule

Kor signatures, TLS sessions, email authentication and relay handshakes establish only the claims they actually prove. Consequential cross-system authority is evaluated by the receiver under the relevant IK Profile/domain policy.

## Algorithms

Use current platform/organization cryptographic policy with explicit algorithm/version identifiers. The default Kor compact-object profile may use canonical CBOR/COSE with ES256 where interoperability/policy approves it; deployments may use stronger/alternate approved suites via versioned capability negotiation.

Algorithms are not inferred from untrusted payload content without an allowlist.

## Device keys

Device private keys are generated/stored using Android Keystore where available. Registration binds public key material to a Kor device/subject security record. Device possession does not automatically grant owner-domain authority.

## Korio projection integrity

A projection MAY be signed/digested to bind:

- `projection_id`;
- referenced IK interaction `id`/Profile;
- human rendering digest;
- audience/context;
- projection version;
- expiry if applicable.

Projection signature verification proves projection integrity/origin according to the signing profile. It does not replace validation of the underlying IK interaction or receiver-local authorization.

## Portable IK records

When email/relay packages carry a canonical IK envelope, it is validated under IK schema/Profile/security policy independently of the surrounding Korio package.

## Local relay handshake

Relay sessions provide authenticated encrypted transport, freshness and replay resistance. Session identity is scoped to relay transport. Participant role/organization authorization requires separate claims/policy.

## Replay defense

Layers are distinct:

- transport replay → session nonce/sequence/delivery dedupe;
- repeated IK command → IK `idempotency_key` + request fingerprint semantics where required;
- QR copy/reuse → owner/domain nonce/redeem/expiry policy;
- signed projection replay → projection expiry/audience + underlying action Profile validation.

## Email

TLS/DKIM/SPF/DMARC/ARC/S-MIME/OpenPGP observations are preserved as transport/source evidence according to the mail boundary. They do not automatically establish operational authority.

## Trust bundles

Offline verification bundles include explicit version, issuer/key material, policy and freshness/revocation metadata. Stale/unknown online state results in reduced assurance such as `VALID_OFFLINE_UNCONFIRMED`, not online-valid language.

## Fail closed

Consequential actions fail closed on required:

- unsupported IK/Profile version;
- invalid schema;
- unknown/untrusted signer or authority kind;
- invalid/expired scope;
- artifact integrity failure;
- idempotency conflict;
- unverifiable holder binding where mandatory;
- mandatory policy unavailable.

A read-only human projection may still display safe information with clear degraded-state labeling when policy permits.


---

<!-- Source: 48_REFERENCE_ARCHITECTURE_DIAGRAMS.md -->

# Reference Architecture Diagrams

## Canonical mobile projection boundary

```text
                         HUMAN
                           │
                           ▼
                    KOR PHONE VIEW
       World + projected navigation + minimal pages
                           │
            ┌──────────────┴──────────────┐
            ▼                             ▼
       Konnaxion                       Orgo
   Worlds/navigation/domain       business UI/work state
            │                             │
            └──────────────┬──────────────┘
                           │
                    owner contracts
                    / IK where adopted
                           ▼
                  INTERACTION KERNEL
                           │
             ┌─────────────┼─────────────┐
             ▼             ▼             ▼
           Orgo          Da'at         Others
                           │
                           ▼
                        Kristal

Transversal Kor capabilities: Korio, email, offline,
QR/camera, notifications, relay and semantic exploration.
```


## One owner surface, several presentations

```text
Owner surface/object ref
World = W
           │
     ┌─────┼───────────┬─────────────┐
     ▼     ▼           ▼             ▼
 full web  Kor home   Kor detail   notification/deep link
  view     summary    projection      / Korio context
```

The presentations may differ in density. Owner identity, permissions and business meaning do not.

## One interaction, several projections

```text
IK id = 01ABC...
profile = orgo.task.offer.published/1.0.0
           │
     ┌─────┼──────────┬───────────┐
     ▼     ▼          ▼           ▼
 Android  Markdown   HTML      Constellation
 card      email     email       focus
```

## Human response

```text
Korio [Accept]
      │ explicit action
      ▼
Profile-specific envelope builder
      ▼
IK command orgo.task.offer.respond
      ▼
Orgo admission + transaction
      ▼
Receipt / assignment Event
      ▼
Korio projection update
```

## Offline

```text
Human action
   ▼
complete IK envelope
   ▼
Kor PendingInteraction
   │
   ├── Internet unavailable ──> optional Kor Relay transport
   │
   └── Internet available ────> IK target
                                  │
                                  ▼
                             Receipt/Event
                                  │
                                  ▼
                           owner reconciliation
```

## Email

```text
IK interaction
    ▼
Korio projection
    ▼
MIME: text/plain + text/markdown + HTML
     + interaction ref
     + optional portable IK record
    ▼
Human reply: ACCEPT
    ▼
email ingress parser
    ▼
new IK command with causation/correlation
```

## Relay does not become authority

```text
Phone A ── encrypted local transport ── Relay ── Phone B
  │                                        │
  └──────── canonical IK IDs unchanged ────┘

Relay receipt ≠ IK acceptance ≠ business completion
```

## Artifact/evidence path

```text
field capture
   ▼
local immutable bytes/digest
   ▼
owner storage / ArtifactRef
   ▼
IK interaction referencing artifact
   ▼
owner-domain intake
   └── if epistemic processing required → established Da'at/Kristal path
```


## Adaptive projection pipeline — 0.7 runtime

```text
Konnaxion / Orgo owner surface
  identity + World + permissions + revision
  navigation + attention/freshness/capability policy
  semantic blocks
                     │
                     ▼
             KOR PROJECTION RUNTIME
       ┌─────────────┼────────────────┐
       │             │                │
 stable navigation  attention      context resolver
                    classes/slots   network/device/a11y
       └─────────────┼────────────────┘
                     ▼
             adaptive composition
                     │
      ┌──────────────┼──────────────┐
      ▼              ▼              ▼
  minimal home   field/action    understand/review
                 blocks          blocks
      │              │              │
      └──────────────┴──────────────┘
                     ▼
             explicit owner action
                     ▼
              owner / IK boundary
```

Adaptation occurs only in the human/device projection. It does not change owner identity, permission, authority or business outcome.

## Cross-World critical attention — 0.7 runtime

```text
World A (current)             World B (authorized)
      │                              │
      │                    critical/interruptible item
      │                              │
      └──── minimal attention rail ◄─┘
                    │
                  [Open]
                    │
         switch context to World B
         revalidate auth + revision
                    │
                    ▼
              World B surface
```

No World B navigation/content is merged into World A.


---

<!-- Source: 49_RELEASE_REQUIREMENTS.md -->

# Release Requirements

A public Kor release is not shippable until all applicable items are satisfied.

## Product

- Kor/Korio terminology consistent across UI, docs and schemas.
- Kor phone navigation demonstrably derives from authorized Konnaxion/Orgo navigation/owner references; no fixed Kor-only taxonomy is treated as canonical.
- World switching and projected surface filtering preserve tenant/membership/permission boundaries.
- Main landing surfaces follow the minimal mobile grammar: context, short state, one dominant action, bounded stats and relevant items.
- Primary navigation remains stable under attention/urgency/recency changes; dynamic ranking affects landing/content promotion, not tab identity/order.
- Promoted content has an explainable owner/local reason; temporary dismissal never makes an authorized destination undiscoverable.
- When the 0.7 adaptive model ships, attention precedence is class-based: optional owner/local weighting cannot outrank safety/required/due classes.
- Required/critical attention obeys owner dismissal/snooze policy; local “hide” cannot suppress a forbidden-to-dismiss current revision.
- Seen/dismiss/snooze state is revision-bound; newer owner revisions can re-enter attention.
- Cross-World critical attention is owner-policy-gated, privacy-minimal and switches World before detail/action.
- Adaptive detail blocks have safe unsupported-client fallbacks; critical meaning is not silently discarded.
- Freshness/staleness is visible for operational content and sensitive actions respect stale/expired policy.
- Device capability requirements have required/preferred/optional behavior and permission-safe fallbacks.
- Search/Back/deep-link restoration preserve owner hierarchy and never grant access from a locator alone.
- Offline owner-action queue is tested so button press, transport, admission and owner outcome remain distinct.
- Korio, semantic constellation, relay and QR remain contextual capabilities rather than mandatory top-level product domains.
- No advertising SDK or ad surface.
- Onboarding explains Internet/offline/local-network behavior.
- Task Offer separates acceptance deadline from execution deadline.
- Offline/provisional states are visibly distinct from authoritative commits.
- Credential UI avoids universal trust scores.
- Korio is implemented as a human-facing projection bound to an IK interaction/reference, not a parallel canonical message envelope.
- Canonical interaction identity uses IK `id`; projection and transport IDs remain explicitly non-canonical.
- The release claims the complete applicable Kor contract; capability flags do not redefine a smaller MVP/product architecture.

## Android / Play

- target API meets current Google Play requirement (API 36+ for the 2026-09-30 baseline).
- release as Android App Bundle.
- Data Safety form matches actual SDK/runtime behavior.
- privacy policy published and linked.
- all foreground service types declared in manifest and Play Console when required.
- foreground-service demonstration videos prepared for Play declarations where required.
- notification permission requested contextually.
- Local Only Hotspot permission behavior tested on supported OS range.
- no restricted permissions without approved necessity/policy basis.
- store listing accurately says “free/ad-free” only if commercial policy guarantees that user experience.


## IK/Profile conformance

- supported `ik/1.1` envelope behavior passes the pinned IK conformance/TCK baseline;
- every Kor-produced cross-system interaction validates against the canonical IK envelope and its pinned Profile/payload schema;
- Profile authority/idempotency/response requirements are enforced without Kor-local weakening;
- same `idempotency_key` + same semantic fingerprint replays without a new effect; conflicting fingerprint is rejected/flagged per IK semantics;
- transport delivery, IK acceptance/final receipt and owner-domain outcome remain distinct in API, UI, telemetry and tests;
- relay/email/Android paths preserve the same canonical IK `id` when they are projections/deliveries of the same interaction;
- legacy 0.3 Korio/Local Command/DispatchOffer/MandateCredential contracts cannot enter the current path except through explicit migration adapters;
- owner Profiles take precedence over duplicate Kor-local semantics.

## Security

- independent threat-model review complete;
- issuer/service keys in KMS/HSM;
- no production secrets in app/repo;
- certificate/public-key rotation tested;
- offline QR validation state wording tested;
- local relay impersonation/replay/flood tests pass;
- cross-tenant authorization tests pass;
- SBOM and dependency vulnerability scan generated.

## Reliability

- sync survives process death and reboot;
- duplicate replay is idempotent;
- push loss still recovers through pull sync;
- local relay reconnect resumes safely;
- clock skew tests pass;
- database migration tests pass;
- low storage / low battery / Doze cases tested.

## Accessibility/localization

- TalkBack end-to-end task acceptance and QR scan flows;
- large text/reflow tests;
- no color-only statuses;
- English/French resource completeness if both ship; no hard-coded production app-chrome strings;
- dates/times/time zones localized and unambiguous.
- adaptive block accessibility equivalents pass: map/list, relationship/list, media transcript/captions, comparison reflow, capture controls.

## Operations

- dashboards/alerts defined;
- notification provider failure runbook;
- signing-key compromise runbook;
- relay protocol abuse metrics;
- privacy deletion/export process;
- release rollback strategy.

## Email/semantic release gates

Before release with email support:

- Minimal Markdown fixtures render intelligibly in raw/plain form;
- MIME parser fuzz/bounds tests pass;
- deep-link GET is side-effect free;
- DSN/MDN receipt semantics are tested;
- trusted Authentication-Results boundary is configured/tested;
- provider-specific rich markup can be disabled without breaking Korio readability;
- constellation accessibility/list equivalence passes automated/manual checks;
- cached semantic package offline tests pass;
- Kor Service API/schema locks, IK/Profile conformance locks and Ariane-aligned engineering gates pass.


---

<!-- Source: 50_GOOGLE_PLAY_STORE_LISTING.md -->

# Google Play Store Listing — Working Copy

**Status:** brand/product draft. Final copy must match shipped functionality, pricing, privacy and supported regions.

## App name

**Kor**

Avoid suffixes such as “Emergency”, “Responder” or “Command” unless the actual release and legal positioning require them. Kor is a general mobile access/coordination product.

## Short description — English

> Your Konnaxion and Orgo context, simplified for action on your phone.

## Short description — French

> Votre contexte Konnaxion et Orgo, simplifié pour agir sur votre téléphone.

Character limits must be rechecked in Play Console when publishing.

## Full description — English working draft

Kor gives you a filtered, simplified mobile view of the Konnaxion and Orgo environments you are authorized to access.

Choose your World, see what changed, understand the current status and act from a phone-friendly page built around one clear next action. Kor keeps the same underlying projects, work, consultations and objects while reducing the amount of information shown at once.

Depending on your organization and permissions, Kor can let you:

- open the same authorized World/navigation structure you use in Konnaxion or Orgo;
- continue assigned work and see deadlines/status;
- participate in projects or consultations;
- contribute observations, structured answers or files;
- receive contextual Korio communications and notifications;
- present or scan scoped QR mandates;
- record field checkpoints and evidence;
- optionally share your location during an active task;
- keep selected information and pending actions available when Internet connectivity disappears;
- create or join a local Kor network for supported field scenarios;
- explore semantic relationships when a project exposes a constellation view.

Validated credentials can be used as a contextual filter for roles that require specific expertise or authorization. Kor does not turn credentials into a universal trust score.

Kor does not replace Konnaxion or Orgo authority. It projects their authorized information and actions into a simpler mobile experience. A locally saved or transmitted action is not shown as owner-confirmed until the authoritative system confirms it.

Kor is designed for ordinary coordination as well as field work: community projects, research, museums, logistics, maintenance, events and incident response.

**Free and ad-free** means the Kor app contains no advertising surface in the intended product model. Organization-operated services, connectivity or third-party service costs must be described separately if they ever apply.

Kor does not replace emergency services and cannot guarantee delivery when devices, networks or service providers are unavailable.

## Full description — French working draft

Kor vous donne sur téléphone une vue filtrée et simplifiée des environnements Konnaxion et Orgo auxquels vous êtes autorisé à accéder.

Choisissez votre World, voyez ce qui a changé, comprenez la situation et agissez depuis une page mobile construite autour d'une prochaine action claire. Kor conserve les mêmes projets, tâches, consultations et objets sous-jacents, tout en réduisant la quantité d'information affichée à la fois.

Selon votre organisation et vos permissions, Kor peut notamment vous permettre de :

- retrouver la structure de navigation autorisée de votre World Konnaxion ou Orgo;
- poursuivre votre travail assigné et voir délais/statuts;
- participer à des projets ou consultations;
- contribuer des observations, réponses structurées ou fichiers;
- recevoir des communications Korio et notifications contextuelles;
- présenter ou scanner des mandats QR limités à leur portée;
- enregistrer des étapes et preuves terrain;
- partager volontairement votre position pendant une tâche active;
- conserver certaines informations et actions en attente lorsque l'Internet disparaît;
- créer ou rejoindre un réseau Kor local dans les scénarios terrain pris en charge;
- explorer des relations sémantiques lorsqu'un projet expose une vue constellation.

Des credentials validés peuvent servir de filtre contextuel pour les rôles exigeant une expertise ou une autorisation particulière. Kor ne transforme pas ces credentials en score universel de confiance.

Kor ne remplace pas l'autorité de Konnaxion ou d'Orgo. Il projette leurs informations et actions autorisées dans une expérience mobile plus simple. Une action enregistrée ou transmise localement n'est pas présentée comme confirmée par le système propriétaire avant confirmation réelle.

Kor vise la coordination quotidienne et le travail terrain : projets communautaires, recherche, musées, logistique, maintenance, événements et réponse à des incidents.

**Gratuit et sans publicité** signifie que l'application Kor n'affiche pas de publicité dans le modèle produit prévu. Tout coût éventuel lié à un service d'organisation, à la connectivité ou à un fournisseur tiers devra être décrit séparément s'il existe.

Kor ne remplace pas les services d'urgence et ne peut garantir la livraison lorsqu'un appareil, un réseau ou un fournisseur de service est indisponible.

## Screenshot storyboard

1. **World home** — short announcement, large primary action and 3 general stats.
2. **My work** — next action, deadlines and concise progress.
3. **Project/consultation** — participate/contribute from the same owner-domain context.
4. **Contextual Korio** — communication shown inside the relevant project/task context.
5. **Mandate QR** — purpose/expiry alongside QR.
6. **Offline truth** — clearly distinguish local, queued, synchronized and owner-confirmed states.
7. **Local relay** — contextual field connectivity without making Nearby a permanent product tab.
8. **Semantic detail** — optional constellation opened from a project/context.

## Feature graphic direction

Use the Kor signal motif with a simple phone/context/action composition. Avoid sirens, tactical maps, weapons, military uniforms or disaster imagery as the dominant brand identity.

## Privacy/store claims checklist

Before publishing any copy above verify:

- the app is actually available without user-facing ads;
- projected Konnaxion/Orgo navigation matches real integrations;
- local hotspot mode ships and works on supported devices if advertised;
- credential wording matches real integrations;
- location wording matches permissions and retention;
- offline capabilities are accurately bounded;
- no statement implies guaranteed emergency delivery;
- screenshots contain synthetic/non-sensitive data;
- Data Safety and privacy policy describe every shipped SDK.

## Updated feature claims

Store copy may state, once implemented and verified, that Kor:

- projects authorized Konnaxion/Orgo World/navigation surfaces into a simplified mobile UI;
- can open Korios received by email or in context;
- can keep selected work/context available offline;
- can show project/task context as an interactive semantic constellation when supported;
- can create a nearby local Kor network without Internet;
- can scan/show scoped QR mandates.

Do not imply that installing Kor is required to receive all Korios: email participation is a supported product principle. Do not market email delivery/read reports as guaranteed human acknowledgement.


---

<!-- Source: 51_EMAIL_NATIVE_TRANSPORT.md -->

# Email as a Native Korio Transport

## Architectural principle

Email is a first-class **human transport/rendering** for Korio. It is not the canonical interaction protocol itself.

```text
IK interaction / protocol record
            ↓
      Korio projection
            ↓
       MIME rendering
            ↓
          person
```

The same canonical IK interaction can be rendered in Kor Android, email, Markdown, voice or semantic constellation.

## Required user experiences

### Read entirely in email

A recipient can understand the decision-relevant content without installing Kor when policy permits email participation.

### Open in Kor

A deep link resolves the referenced IK interaction/Korio projection and opens richer authorized context. Opening the link is navigation, not acceptance or other consequential effect.

### Reply by email

Approved deterministic reply syntax (for example `ACCEPT`, `DECLINE`, structured answers or a signed response form) is parsed into a **new IK interaction** under the action's Profile.

## Identity

Recommended metadata:

```text
X-Kor-Interaction-ID: <IK id>
X-Kor-Projection-ID: <projection_id>
X-Kor-Profile: <profile-id>/<version>
```

SMTP `Message-ID` identifies the email representation. It MUST NOT replace the IK `id`.

`In-Reply-To` and `References` preserve email client threading. Canonical causal relation is represented using IK `causation_id`/`correlation_id` in the new interaction.

## MIME delivery profiles

### Minimal

```text
text/markdown; charset=UTF-8
```

Low-bandwidth complete human rendering.

### Compatible

```text
multipart/alternative
  text/plain
  text/markdown
  text/html
```

### Portable rich

```text
multipart/mixed
  multipart/alternative
    text/plain
    text/markdown
    text/html
  application/korio+json            # projection
  application/ik+json?              # canonical IK record when allowed
  artifact parts/references?         # authorized only
```

The precise media type for embedded IK must follow the deployed IK binding/registry; Kor MUST NOT invent an incompatible canonical encoding.

## Human body requirements

A consequential email should include, as applicable:

- clear title/context;
- what is requested or reported;
- important deadlines/validity;
- who/which organization is requesting it when disclosure permits;
- exact safe response syntax;
- explanation that transport delivery is not business completion;
- provenance/authority inspection link where useful;
- safe fallback if Kor is not installed.

## Action safety

- GET/open links are non-mutating.
- Consequential links require explicit confirmation/authentication.
- Reply parsing is allowlisted by Profile and action.
- Free-form mail is never silently interpreted as a privileged command when meaning is ambiguous.
- Expired/revoked/unsupported interactions render a clear non-actionable state.

## Ingress mapping

Example task-offer reply:

```text
email reply: ACCEPT
       ↓
verified ingress + thread lookup
       ↓
resolve original IK interaction/profile
       ↓
build orgo.task.offer.respond command
       ↓
correlation_id / causation_id from canonical interaction
       ↓
idempotency key derived/stored according to Profile
       ↓
IK/Orgo admission
```

Repeated delivery of the same reply must not create repeated logical effects.

## Provenance

Kor preserves source email evidence as an `EmailArtifact` and/or external `ArtifactRef` according to storage/privacy policy:

- raw message or immutable store reference;
- digest;
- received time;
- MIME inventory;
- SMTP `Message-ID`;
- trusted authentication observations;
- relationship to IK interaction/projection.

Authentication metadata proves only what the trusted mail boundary can establish. It does not make message-body claims epistemically true.

## Delivery status

SMTP acceptance, DSN, MDN/read receipt and provider callbacks are transport facts. They are stored as Kor delivery/evidence records and MUST NOT be rendered as IK/business success unless the relevant canonical interaction separately confirms that outcome.

## Attachments

Attachments follow minimum disclosure, malware scanning, type/size policy, digesting and artifact ownership rules. Where an attachment crosses a system boundary, prefer `ArtifactRef` and immutable owner storage rather than embedding uncontrolled mutable files in protocol state.

## Security

Mail transport uses modern TLS/provider security where available. DKIM/SPF/DMARC/ARC and optional message-level crypto are preserved as evidence. High-value actions still undergo IK/Profile/receiver authorization.

## Low bandwidth

`text/markdown` remains the complete baseline. HTML, inline imagery and machine parts are enhancements. A recipient on a constrained client must not lose the core requested action or critical warning.


---

<!-- Source: 52_KORIO_MARKDOWN_PROFILE.md -->

# Korio Markdown Low-Bandwidth Profile

## Goal

Provide a complete, accessible, low-bandwidth human rendering of a Korio projection backed by a canonical IK interaction.

**Media type:** `text/markdown; charset=UTF-8; variant=CommonMark`

## Design rules

1. Human meaning is complete without HTML/images/machine parts.
2. Security/decision-critical facts are explicit in text.
3. Presentation language never upgrades local/transport/IK status.
4. Response deadline and execution deadline are distinct.
5. Exact reply commands are shown only when mapped to a known Profile action.
6. Free-form Markdown is never the source of canonical authority fields.
7. The rendering identifies the canonical interaction/profile through metadata/reference when policy permits.
8. Accessibility remains valid when Markdown formatting is stripped.

## Recommended structure

```markdown
# <short title>

<context in natural language>

## Requested

<what is being asked or what happened>

## Timing

- Reply before: **2026-10-01 14:20 America/Toronto**
- Complete before: **2026-10-01 14:50 America/Toronto**

## Authority / source

<short human explanation when relevant>

## Respond

Reply exactly `ACCEPT` or `DECLINE` if those actions are permitted,
or reply normally when the Profile accepts structured/free-form information.

[Open in Kor](https://...)

Interaction: `<IK id>`
```

Sections are omitted when irrelevant.

## Natural language first

The rendering should read like a clear human message, not serialized protocol. Structured labels are used where ambiguity is operationally harmful: deadlines, quantity, location, mandate scope, action state and authority/provenance.

## Bandwidth tiers

| Tier | Representation |
|---|---|
| `text-critical` | essential plain/Markdown only |
| `markdown` | complete Markdown, no remote assets |
| `compatible` | plain + Markdown + optional HTML |
| `portable-rich` | compatible + Korio projection + optional canonical IK record/artifact parts |

Large resources use metadata/digest/reference with deferred fetch when possible.

## Relationship to semantic model

```text
canonical IK interaction + authorized owner context
                │
        Kor projection planner
                │
      ┌─────────┼─────────┐
      ▼         ▼         ▼
  Markdown   Android   Constellation
```

These are multiple human projections of the same canonical interaction/context.

## Reply grammar

Exact tokens may include:

```text
ACCEPT
DECLINE
ACK
```

Recognition is scoped to the resolved original interaction/Profile. Quoted previous content, signatures and forwarded text are excluded. A recognized token creates a new IK interaction only after identity/policy requirements are met.

## Example

```markdown
# Equipment needed — Sector B

We need someone to pick up two 10 mm masonry drill bits and bring them to Sector B.

## Timing

- Accept before: **14:20 America/Toronto**
- Deliver before: **14:50 America/Toronto**

## Authority / source

If your acceptance is confirmed, the work owner will issue/present the scoped authority required for pickup according to policy.

## Respond

Reply `ACCEPT` or `DECLINE`.

[Open in Kor](https://kor.example/k/...)

Interaction: `01...`
```


---

<!-- Source: 53_EMAIL_STANDARDS_AND_KRISTAL.md -->

# Email Standards, Evidence and Kristal Mapping

## Guiding rule

Email is simultaneously a human transport and a potential source artifact. Mail standards provide useful evidence about routing, authentication and disposition, but they do not replace IK authority semantics or Kristal epistemic validation.

## Identity relations

```text
IK id                  canonical interaction identity
Korio projection_id    human projection identity
SMTP Message-ID        one email representation identity
In-Reply-To/References email threading evidence
```

Kor records the mappings explicitly.

## Trace fields

Received headers, provider trace IDs and delivery reports may be retained under privacy policy for operational diagnosis/provenance. They are untrusted or trust-scoped observations according to their origin.

## MIME as evidence container

Kor can preserve:

- raw RFC message bytes or immutable source-store reference;
- MIME part tree;
- per-part media type/charset/content disposition;
- attachment digests;
- embedded Korio projection;
- embedded IK record when present/allowed;
- authentication observations.

The raw email can be referenced as an owner artifact. Parsing/rendering does not destroy the source.

## Authentication evidence

SPF, DKIM, DMARC, ARC, S/MIME or OpenPGP results are recorded with the authority/trust boundary that produced or verified them.

Kor MUST NOT translate “DKIM passed” into “sender was authorized to perform this Orgo operation.” Operational authority still follows the interaction Profile and receiver policy.

## From email to IK

For ordinary inbound mail that is not already a portable Kor package:

```text
raw email
  ↓ immutable EmailArtifact
classification / explicit user or policy mapping
  ↓
new IK interaction under a specific Profile
  + ArtifactRef to raw source when needed
```

If mapping is ambiguous, Kor retains it as information requiring review rather than fabricating a privileged command.

## From email to Kristal

Kor does not directly assert epistemic truth.

When email content becomes relevant to Kristal:

```text
EmailArtifact / owner ArtifactRef
      ↓
IK interaction/profile to established owner boundary
      ↓
Da'at mapping/admission as established
      ↓
Kristal-native artifact/assertion workflow
```

The exact Kristal/Da'at Profile contract remains authoritative; Kor preserves source identity/digests/provenance so that downstream processing can point back to the exact email/part.

## Statements versus source facts

Examples:

- “message received at 14:22” can be a Kor transport/source observation;
- “DKIM passed for domain X” can be a scoped authentication observation;
- “the blue vehicle left at 14:20” is a claim contained in the email until validated under the appropriate knowledge/operational process;
- “Task completed” is not established merely because those words appear in email.

## Privacy

Raw messages can contain sensitive data beyond the extracted operational facts. Retention, indexing and Kristal handoff must minimize disclosure and respect reader/permission policy.


---

<!-- Source: 54_SEMANTIC_CONSTELLATION.md -->

# Natural Semantic Constellation

**Status:** target interaction architecture.

## Product decision

Kor's primary experience is the **filtered mobile projection of authorized Konnaxion/Orgo Worlds and surfaces**. The semantic constellation is a contextual exploration mode available when relationships between concepts materially help the user understand a project, case, artifact or other owner-domain context.

The constellation MUST NOT replace the owner-domain navigation hierarchy, become the universal home screen, or force every Korio through a graph view. Lists and conventional detail views remain first-class for accessibility, deadlines, audit, dense work queues and deterministic task management.

## Mental model

The user navigates by meaning:

```text
             [equipment]
                  ○
                  │
 [team] ○ ─── [INCIDENT] ─── ○ [transport]
                  │
           ○ [first aid]
                  │
              ○ [site]
```

Tapping **transport** recenters the space around transport. Tapping **equipment** exposes resources, pickup, mandate and delivery. The user does not need to understand nodes, graph theory, triples or query syntax.

## Alignment with the supplied constellation design

Kor adopts the useful invariants demonstrated by the supplied semantic constellation snapshot:

- the constellation is a navigable inspection of a semantic/query context, not a second hidden query language;
- focus is explicit and reversible;
- the neighborhood is bounded;
- salience is deterministic and explainable;
- salience means “useful to show now”, never “more true” or “morally more important”;
- reader/permission policy applies before display;
- graph-free structured navigation remains available for accessibility;
- loading a neighbor is not the same as changing a filter or accepting an action.

## Local semantic navigation runtime

Kor does **not** need the full SemantiK Architect runtime on-device to behave semantically.

The mobile app needs a compact navigation runtime that can operate on synchronized semantic packages:

```text
SemanticSpace
Concept
Relation
Neighborhood
Projection
Salience
ProvenanceRef
Permission
ActionRef
```

Core operations:

```text
focus(concept)
neighbors(concept, context, policy)
rank(neighbors)
cluster(neighbors)
project(language)
availableActions(concept, userContext)
```

It does not perform heavy NLP, knowledge extraction, LLM inference, institutional validation or authoritative workflow transitions.

## Server/phone split

```text
SemantiK Architect / semantic services
    ├── extraction / normalization
    ├── relations / semantic packages
    ├── language rendering
    └── version/provenance
                │
                ▼
          Kor mobile package
    ├── bounded local neighborhood
    ├── cached projections
    ├── local focus/ranking
    ├── permission-aware rendering
    └── offline navigation
```

Critical instructions still include a versioned human-readable projection. The constellation never makes safety-critical meaning depend on an unexplained visual layout.

## Visual encoding rules

Visual variables MAY encode:

- current focus;
- relation family;
- role/action availability;
- recency;
- bounded salience;
- synchronization state;
- verification/provenance state when clearly labeled.

Visual variables MUST NOT silently encode:

- truth;
- moral worth;
- general trustworthiness of a person;
- hidden ranking criteria;
- undisclosed sensitive attributes.

Every non-obvious ranking must have an explainability path such as **Why is this shown?**

## Interaction architecture on Android

Recommended implementation:

- Jetpack Compose custom `Layout` for concept elements;
- Compose `Canvas`/draw layer for relations, halos and motion;
- high-level clickable/focusable semantics on concept elements;
- bounded animation that preserves spatial continuity when recentering;
- keyboard/D-pad/TalkBack equivalent structured navigation;
- reduced-motion setting;
- deterministic layout seed for stable restoration where practical.

Avoid rendering the entire experience inside an opaque WebView. A web constellation implementation may inform algorithms/contracts, but the Android product should remain native for offline integration, accessibility, lifecycle and performance.

## Korio relationship

A Korio may offer an **entry point into a semantic neighborhood** when that view helps explain the surrounding context. The default destination for an owner-linked Korio should remain the relevant projected Konnaxion/Orgo object/action unless the semantic view is the more appropriate explicitly configured surface.

Example:

```text
Korio: Museum archaeology project
             ↓
          [PROJECT]
       /      |       \
   [site]   [roles]  [contributions]
              |
         [documentation]
```

The email/Markdown representation remains linear and complete. Kor adds the spatial semantic projection.

## Offline prefetch

For a current focus Kor SHOULD cache:

- the focus concept;
- first-hop neighborhood;
- likely next-focus neighborhoods within a size budget;
- required labels/rendered summaries;
- permission/version metadata;
- provenance references needed for explanation;
- action metadata needed for currently authorized tasks.

When offline data ends, Kor shows a clear boundary such as **More context requires synchronization** rather than inferring missing edges.

## Data contract guidance

A semantic package should distinguish at least:

```text
concept_id
kind
labels by language
relation_id / relation kind
source/provenance refs
salience inputs or explanation token
policy/visibility tags
action refs
content_version
package_version
```

Coordinates are presentation state, not canonical semantic data.

## IK and owner-domain relationship

The constellation is never a second interaction kernel or owner database. Relations may reference:

- canonical IK interaction IDs and Profile semantics;
- Orgo Task/Case/assignment projections;
- `ArtifactRef`s and provenance;
- Korio projections;
- Kor-owned availability/location-session state;
- authorized person/role/resource concepts.

If the user activates a consequential action from a concept, Kor resolves the action contract to a new Profile-specific IK interaction. Re-centering, filtering or opening a neighbor is navigation and MUST NOT itself create a consequential command.

Canonical causation/correlation remain in IK; visual edges and spatial adjacency are presentation semantics.


---

<!-- Source: 55_ARIANE_ALIGNMENT.md -->

# Ariane Alignment

## Decision

Kor server/platform engineering SHOULD align with useful Ariane conventions for ports/adapters, anti-corruption layers, immutable artifacts, fail-closed safety and release gates.

Ariane alignment is subordinate to the canonical interaction boundary:

> **Ariane shapes implementation engineering; IK defines canonical cross-system interaction semantics where adopted.**

## Adopted engineering principles

1. hexagonal architecture / ports and adapters;
2. provider anti-corruption layers;
3. generated/versioned external contract bindings;
4. immutable/content-addressed artifacts where appropriate;
5. deterministic derived projections where practical;
6. explicit version pins/registries;
7. fail-closed authority/safety ambiguity;
8. explicit approval boundaries for consequential operations;
9. evidence/explainability;
10. CI release gates.

## Important correction from Kor 0.3

Kor no longer treats “Korio/domain contracts” as a canonical cross-system IR parallel to IK.

The service core separates:

```text
external canonical interaction contract: IK
Kor-owned application model: projections / delivery / local UX state
owner-domain contracts: Orgo / Da'at / Kristal / EkoH / others
```

## Reference service stack

Where Python service code is required, the reference direction remains:

```text
Python 3.14 family
FastAPI
Pydantic v2 / settings
Uvicorn
httpx
JSON Schema + OpenAPI
pytest
structured logs + OpenTelemetry-compatible instrumentation
```

Android remains Kotlin/Compose.

## Logical service shape

```text
                    Kor application core
          projection / delivery / local policy
                           │ ports
      ┌────────────────────┼────────────────────┐
      ▼                    ▼                    ▼
 IK binding/adapter     SMTP/MIME           Relay/push/voice
      │
 versioned owner Profiles / participant boundaries
```

The core can depend on generated interfaces/types for the pinned IK baseline but not on a forked Kor copy of the IK schema.

## What alignment does not mean

- Ariane does not own Orgo Tasks/Cases.
- Ariane does not replace IK.
- Ariane does not validate EkoH expertise.
- Ariane does not replace Kristal/Da'at semantics.
- a common Python stack does not justify a monolith.
- Ariane graph/UI concepts do not automatically become Kor semantic-human concepts.

## Artifact registry pattern

Kor may apply immutable registry patterns to:

- semantic packages;
- trust bundles;
- rendering profile releases;
- Kor-owned projection schemas;
- Android/offline policy packages;
- organization presentation policy.

IK Core/Profile dependencies are pinned as external contract dependencies rather than republished as Kor-owned artifacts.

## Fail-closed examples

- unsupported IK/Profile version → no consequential action;
- invalid authority claim → no privileged command;
- expired QR scope → no authorization;
- unknown online revocation state → reduced offline assurance;
- untrusted email authentication observation → preserve as data, not authority;
- semantic policy version unavailable → do not expose restricted content;
- conflicting offline acceptance → show conflict until owner resolves.

## Target layout

```text
services/kor/
  src/kor/
    application/
      projections/
      delivery/
      sync/
      field/
    ports/
    adapters/
      ik/
      email/
      orgo_profile_bindings/
      relay/
      push/
      voice/
      storage/
    api/
    contracts/          # Kor-owned contracts only

packages/ik-bindings/   # generated from pinned canonical IK source
packages/korio/         # projection/rendering codecs
profiles/               # Kor-supported IK Profile descriptors/payloads
```


---

<!-- Source: 56_INTERACTION_KERNEL_ALIGNMENT.md -->

# Interaction Kernel Alignment

## Status

Normative Kor architecture alignment to the established Interaction Kernel baseline.

Kor depends on IK; Kor does not redefine IK Core.

Referenced baseline concepts in the supplied IK snapshot:

- envelope `specversion = ik/1.1`;
- business classes `command`, `query`, `event`;
- protocol records `Receipt` and `QueryResult`;
- `ArtifactRef` / `ExportManifest` boundary objects;
- Profile descriptors carrying payload, authority, delivery and response semantics;
- reliability model: at-least-once delivery + idempotent processing + reconciliation;
- receiver-local authentication, validation, authorization and admission;
- no distributed cross-owner database transaction.

## Alignment law

```text
IK owns meaning and canonical interaction semantics.
Kor owns human experience, projection, delivery experience,
local interaction and field-execution UX.
```

This law resolves overlap in favor of IK.

## Canonical identity

The IK envelope `id` is the canonical cross-system interaction identity.

Kor IDs are scoped identities:

```text
IK id                         canonical interaction
  ├── projection_id           Korio projection/version
  ├── Message-ID              email representation
  ├── delivery_id             relay/channel delivery
  ├── notification_id         device notification
  └── local_queue_id          local persistence record
```

A transport/projection ID MUST NOT be used as canonical correlation or causation when the IK ID is known.

## Class semantics

Kor MUST preserve IK class semantics:

- `command`: asks a receiver to evaluate and possibly mutate receiver-owned state;
- `query`: asks for a projection/read;
- `event`: announces a fact already committed by the publisher.

A human-facing label such as “offer,” “alert,” “instruction,” “response” or “receipt” is presentation/domain vocabulary and does not create a fourth IK business class.

## Profile semantics

Profiles carry use-case semantics. Kor renderers are Profile-aware.

A Kor renderer MAY expose a friendly `presentation_kind` for iconography/copy, but that field is non-canonical and MUST NOT determine authority, idempotency or target mutation semantics independently of the Profile.

Kor-supported profile descriptors conform to the IK Profile schema and are cataloged in [`57_KOR_IK_PROFILE_CATALOG.md`](57_KOR_IK_PROFILE_CATALOG.md).

## Correlation and causation

Korio thread/grouping is derived from:

- IK `correlation_id`;
- IK `causation_id`;
- IK `subject`;
- owner-domain references;
- optional Kor presentation grouping.

Kor MUST NOT establish a competing causal graph with fields such as `reply_to`/`supersedes` as canonical semantics. Email `In-Reply-To` and `References` remain transport/thread hints. Where a human reply creates a new interaction, its canonical causal relationship is represented in IK.

## Idempotency

When a Profile requires idempotency, Kor MUST use IK `idempotency_key` and the IK request-fingerprint semantics supplied by the baseline.

Transport retry IDs are separate.

```text
same idempotency key + same semantic fingerprint
    => replay; no new logical effect

same idempotency key + different fingerprint
    => idempotency conflict
```

Kor MUST surface conflicts rather than silently generating a new effect.

## Authority

Kor never infers authority from possession, display or transport.

The IK model is preserved:

```text
sender transports authority claims
receiver authenticates
receiver validates schema/profile/trust
receiver authorizes locally
receiver admits or rejects
```

A Kor UI may explain authority status, but it does not itself make the decision canonical for another owner.

## Offline actions

IK does not define an `InteractionDraft` business class in the supplied baseline. Kor therefore does not invent one.

Instead Kor may construct a complete IK envelope locally and keep it in a Kor-owned pending queue until a suitable transport becomes available.

```text
PendingInteraction {
  local_queue_id
  envelope: <canonical IK envelope>
  transport_state
  attempts
  next_attempt_at
  last_receipt
  last_error
}
```

The envelope remains stable across retransmission except where an IK/Profile contract explicitly permits replacement. Local queue state is not part of the semantic request fingerprint.

## Receipts

Three different concepts must remain separate:

1. **IK Receipt** — protocol admission/processing record;
2. **Kor Delivery Receipt** — transport/channel delivery fact;
3. **Execution/field evidence** — domain or real-world checkpoint artifact/event.

The Android UI MUST label them distinctly.

## Artifacts and evidence

Kor uses IK `artifact_refs` when cross-system interactions reference files, source email, evidence, semantic packages or immutable owner exports.

`ArtifactRef` does not transfer:

- ownership;
- write permission;
- authority;
- epistemic validation.

Kor MAY cache authorized artifact bytes. Cache presence does not alter ownership.

## Kristal / Da'at

Kor does not directly create Kristal epistemic truth merely by collecting a human statement, email or image.

Where an interaction requires Kristal processing, it follows the established IK/Profile → Da'at → Kristal boundary or another explicitly established owner contract. Kor preserves references/provenance needed by that boundary.

## Owner-domain state

IK transports interactions and references; it does not become the authoritative operational database. Kor follows the same rule.

```text
human action
  → IK command
  → receiver-owned state transition
  → owner commits locally
  → Receipt/Event
  → Kor projection refresh
```

## Durable emission

Kor service boundaries SHOULD use a durable outbox/equivalent when they commit Kor-owned state and emit a cross-system interaction. Cross-owner effects are reconciled asynchronously.

## Compatibility

Kor records the pinned IK compatibility baseline in configuration/release metadata. A Kor release MUST declare which IK claims/profile versions it supports.

Unknown or incompatible required Profile/schema/security semantics fail closed for consequential actions.

## What remains Kor-owned

IK does not dictate:

- semantic constellation layout;
- typography, color, motion or haptics;
- Markdown wording;
- accessibility labels;
- notification cadence;
- local cache budgets;
- local hotspot UX;
- QR camera UX;
- email visual design;
- language selection;
- human action ordering/grouping;
- field capture ergonomics;
- local transport chunking/backpressure;
- projection salience.

Those are Kor responsibilities as long as they do not alter canonical meaning.

## Conformance rules

A Kor implementation is IK-aligned only if:

1. no Kor schema duplicates the IK envelope as a separately evolving canonical contract;
2. every boundary effect uses an admitted Profile or explicit non-IK boundary documented as such;
3. Korio projection identity is distinct from IK interaction identity;
4. local pending state does not imply remote acceptance;
5. authority decisions remain receiver-local;
6. transport receipts are not IK Receipts;
7. `accepted` is not rendered as `succeeded`;
8. owner systems remain authoritative for their state;
9. artifact references preserve owner and integrity semantics;
10. Kor Profile renderers are version-aware and fail closed where required.


---

<!-- Source: 57_KOR_IK_PROFILE_CATALOG.md -->

# Runtime status

Version 1.1.0 payloads are strengthened target proposals. All remain `admitted: false` until actual owner contracts are installed. Original proposals are in `profiles/legacy/0.4/`.

# Kor IK Profile Catalog

## Purpose

Kor is Profile-aware. This catalog defines the cross-system interaction semantics that Kor must be able to render, originate or reconcile at the human boundary.

These names are **Kor repository target Profile contracts** conforming to the established IK Profile model. They do not modify IK Core merely by appearing here. Deployment admission/registration and final owner-specific payload schemas remain explicit contracts.

Where an owner repository already exposes an equivalent IK Profile, that owner Profile takes precedence and Kor maps to it rather than maintaining a duplicate.

## Profile design rules

Each Profile MUST define:

- stable `id` and semantic `version`;
- IK class (`command`, `query`, `event`);
- source/target systems or target capability when constrained;
- payload schema;
- authority requirements;
- artifact requirements;
- delivery durability and idempotency rule;
- ordering rule where needed;
- acceptance/final receipt expectations;
- expected outcome Events where applicable;
- Kor rendering/action contract.

Profile payloads contain domain meaning. Korio projections contain human presentation.

For target command descriptors in this Kor repository, `authority.required = true` may be declared without an `accepted_kinds` list when the owner has not yet published the canonical authority-kind vocabulary. This is intentionally **not** a wildcard authorization: deployment admission MUST pin the owner Profile/policy and fail closed if the authority kind is not accepted. Kor does not invent owner authority kinds merely to complete its own catalog.

## Complete human-boundary catalog

| Profile | Class | Typical direction | Human meaning | Canonical owner/effect |
|---|---|---|---|---|
| `kor.availability.changed/1.1.0` | event | Kor → interested participant | availability window changed | Kor owns declared availability; consumers project it |
| `orgo.contribution.submit/1.1.0` | command | Kor → Orgo | submit observation/answer/resource | Orgo evaluates/owns operational intake |
| `orgo.task.offer.published/1.1.0` | event | Orgo/dispatch owner → Kor | a time-bounded task offer exists | owner offer/task context |
| `orgo.task.offer.respond/1.1.0` | command | Kor → Orgo | accept/decline an offer | Orgo admits assignment effect |
| `orgo.role.proposal.published/1.1.0` | event | Orgo/owner → Kor | role proposed | owner role context |
| `orgo.role.proposal.respond/1.1.0` | command | Kor → Orgo | accept/decline role proposal | owner admits role assignment |
| `orgo.assignment.changed/1.1.0` | event | Orgo → Kor | assignment committed/changed | Orgo assignment state |
| `orgo.work.instruction.published/1.1.0` | event | Orgo → Kor | instruction/resources changed | Orgo/work owner |
| `orgo.work.acknowledge/1.1.0` | command | Kor → Orgo | human acknowledgement | Orgo records if domain requires |
| `orgo.work.status.submit/1.1.0` | command | Kor → Orgo | report progress/checkpoint | Orgo evaluates status/evidence |
| `orgo.evidence.submit/1.1.0` | command | Kor → Orgo | submit evidence artifact refs | Orgo intake; downstream knowledge path remains explicit |
| `kor.location.session.changed/1.1.0` | event | Kor → authorized consumer | user-controlled location session/update | Kor session state unless owner contract says otherwise |
| `kor.human.read/1.1.0` | event | Kor → requesting owner | human read/seen fact where policy permits | Kor observed interaction fact |
| `kor.human.response.submit/1.1.0` | command | Kor → designated owner | generic structured human response when no narrower owner Profile exists | target owner determines effect |

The catalog intentionally avoids a generic “Korio message” Profile. A Korio is a projection of an interaction whose Profile already carries the use-case semantics.

## Task offer pattern

```text
Orgo commits offer state
    ↓
IK event: orgo.task.offer.published
    ↓
Kor renders Korio
    ↓ human presses Accept
IK command: orgo.task.offer.respond
    ↓
Orgo admission + assignment commit/race resolution
    ↓
IK Receipt and/or orgo.assignment.changed Event
    ↓
Kor updates projection
```

The event saying an offer exists MUST follow the IK rule that an Event describes a fact already committed by its publisher.

## Contribution pattern

```text
human observation/file
    ↓
Kor local draft/evidence capture
    ↓
artifact upload/ref creation as policy allows
    ↓
IK command: orgo.contribution.submit
    ↓
Orgo admits/rejects
    ↓
owner state + downstream events
```

An observation does not become validated Kristal knowledge merely because it was submitted.

## Availability pattern

Availability is a human preference/declaration. In the default Kor architecture, Kor owns the availability record. When other systems need that information, Kor emits an Event after committing the change locally.

The event payload SHOULD include only policy-approved fields such as:

```text
availability_id
subject_ref
starts_at
ends_at
categories
coarse_area?
constraints?
version
```

Sensitive details remain minimized.

## Mandate/authority pattern

There is deliberately no universal `kor.mandate.authorize` effect. Consequential commands carry the authority claims required by their actual Profile.

A QR mandate presentation may help a human/device present those claims and proofs, but the target receiver performs authorization according to its Profile/policy.

## Email reply mapping

Email reply tokens are deterministic human syntax for building a new IK interaction.

Example:

```text
ACCEPT
```

for a task-offer email becomes:

```text
profile: orgo.task.offer.respond/1.1.0
class: command
target: Orgo
correlation_id: <offer interaction or domain correlation>
causation_id: <published offer interaction id>
data.decision: accept
```

The email `Message-ID` may be recorded as evidence/transport metadata but is not the canonical causation field.

## Rendering requirements

For each supported Profile, Kor defines:

- title/summary template;
- mandatory human facts;
- timing/deadline presentation;
- action labels and confirmation requirements;
- accessibility text;
- Markdown representation;
- email representation;
- constellation relationships;
- offline behavior;
- failure/degraded presentation;
- authority/provenance explanation affordance.

## Versioning

A renderer declares `(profile.id, supported version range)` and MUST reject or degrade safely when required semantics are unknown.

Minor/patch Profile changes do not authorize Kor to guess new consequential fields. If a new field changes a human decision or authority requirement, the renderer must understand it explicitly before enabling the action.


---

<!-- Source: 58_ADAPTIVE_SURFACE_MODEL.md -->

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


---

<!-- Source: 59_ATTENTION_AND_INTERRUPTION_POLICY.md -->

# Attention and Interruption Policy — Kor 0.7 Runtime

**Status:** normative and implemented in Kor 0.7.  
This chapter replaces the 0.6 additive attention model without changing the rule that primary navigation remains stable and owner-derived.

## Problem statement

Kor must answer “what matters now?” without becoming a black-box recommender, a notification firehose or a second authority system.

The 0.6 additive attention score was sufficient for simple ordering, but the scenario corpus includes safety-critical and cross-World situations where **category must dominate convenience signals**. A pinned or heavily promoted optional item must never outrank a critical obligation merely because its numeric score is larger.

Kor 0.7 therefore uses two distinct mechanisms:

1. **attention class** — owner/domain meaning, lexicographically ordered;
2. **within-class ordering** — bounded owner hints + local UX continuity.

## Attention is not navigation

Primary navigation:

- remains stable;
- follows owner navigation;
- does not reorder from urgency, unread count, visits, due dates or engagement.

Attention placements:

- may change as state changes;
- are bounded in number;
- expose a reason;
- never make the underlying destination undiscoverable.

## Attention classes

Highest first:

```text
A0  safety_critical / emergency
A1  required / blocked / escalation-required
A2  overdue / due-soon
A3  assigned / waiting-for-user
A4  resumable / unfinished
A5  changed / unread / new
A6  pinned / explicitly followed
A7  optional / discovery / informational
```

The owner/domain supplies the semantic class or the facts from which an agreed deterministic policy derives it. Kor MUST NOT classify an item as safety-critical merely from words, color, click frequency or a local heuristic.

### Within-class ordering

Only after class is determined may Kor use bounded signals such as:

- explicit owner order/weight;
- nearest due time;
- current surface/context relevance;
- continuation state;
- local pinning;
- last opened/seen;
- stable deterministic tie-breaker.

Frequency of use may improve convenience inside a low-risk class, but MUST NOT lift an item into a higher obligation class.

## Interruption level is separate from importance

Not every important item should interrupt the user.

Owner signal:

```text
interruption.level
  none
  passive
  notify
  priority_notify
  interruptive

interruption.allowed_cross_world
interruption.requires_acknowledgement
interruption.expires_at?
interruption.reason
```

Examples:

- an overdue routine document may be important but only `notify`;
- a safety instruction may be `interruptive`;
- a high-value optional publication may be `passive`.

Kor respects Android/OS notification controls and user policy where allowed. An owner request for interruption does not override platform permission or legal/privacy requirements.

## Dismissal, snooze and acknowledgement are different

Kor 0.7 MUST NOT treat these as one local “hide” operation.

### Dismiss

Presentation preference: stop showing an optional/low-risk promoted card.

Permitted primarily for:

- informational;
- discovery;
- optional changed/unread content.

Dismissal never deletes the item or hides the destination from navigation/search.

### Snooze

Temporary deferral. Allowed only when owner policy says the obligation may be deferred.

A snooze has:

- `until`;
- reason/policy if required;
- owner/local scope;
- revision binding.

### Acknowledge

Explicit human action meaning “I have seen/received this” under an owner contract or IK Profile.

Acknowledgement is consequential and MUST NOT be simulated by locally opening/dismissing a card.

### Non-dismissible classes

By default Kor MUST NOT locally dismiss/suppress from attention:

- safety-critical;
- `required`;
- `blocked` where the user must act/escalate;
- owner policy `dismissal = forbidden`.

A newer owner revision invalidates prior local dismissal/snooze unless the owner policy explicitly says otherwise.

## Revision-bound attention state

Local attention history binds to the owner revision, not only to `surface.created_at`.

Proposed local state:

```text
surface_id
seen_revision?
dismissed_revision?
snoozed_revision?
snoozed_until?
last_opened_at?
pinned
visit_count
```

If `owner_revision > seen_revision`, changed/new state can reappear. This is essential when a long-lived surface changes without being recreated.

## Home orchestration uses slots, not a flat top-N score

A World landing page SHOULD compose a bounded set of attention slots.

Recommended slots:

```text
PRIMARY NOW       0..1
TO DO / REQUIRED  0..2
CONTINUE          0..1
CHANGED / NEW     0..2
PINNED / FOLLOWED 0..1
```

Slots prevent three near-identical items from crowding out useful context simply because they have adjacent scores.

### Deduplication

Kor SHOULD deduplicate or collapse repeated promotions by an owner-provided grouping key such as:

- case/project;
- task group;
- conversation/thread;
- incident;
- publication/source family.

A safety-critical incident may intentionally occupy more than one slot if distinct actions are genuinely required.

## Cross-World attention

World boundaries remain strict. Kor does **not** merge the content of Worlds.

However, an explicitly interruptible item MAY surface through a minimal global attention rail when all of the following hold:

1. the user is currently authorized for the source World;
2. owner policy permits cross-World interruption;
3. the item is in an eligible high attention class;
4. lock-screen/privacy policy allows the disclosed summary;
5. tapping it switches context to the source World before detail/action.

Example:

```text
1 important item in another World
Emergency operations — action required
[Open]
```

The global rail exposes the minimum safe information. It does not show unrelated statistics, people or content from the other World.

## Attention reason vocabulary

Every promoted item SHOULD expose a concise reason, for example:

- Action required
- Safety update
- Due today
- Overdue
- Waiting for you
- Continue where you left off
- Updated since your last visit
- New response
- Pinned by you

A reason is explanatory copy, not proof of authority. Advanced detail may show the owner signal/revision that produced it.

## Notification policy

Notifications are delivery channels for attention, not a separate truth source.

A notification MUST preserve:

- source World/context;
- owner object/action reference;
- attention/interruption reason;
- privacy-safe content;
- revision/expiry when relevant.

Opening a notification performs navigation only unless the user then executes an explicit action. Inline notification actions use the same owner/IK action contract as in-app actions.

## Anti-patterns

Kor MUST NOT:

- sort the bottom navigation by attention score;
- let `owner_weight` promote an optional item above a critical/required class;
- let visit frequency override a deadline;
- hide a required item for 24 hours merely because the user tapped “dismiss”;
- infer “urgent” from all-caps text, emoji or a red color;
- acknowledge an obligation because the screen was opened;
- disclose sensitive cross-World details in a global attention surface;
- flood the user with one notification per low-level owner event.

## Success criteria

The attention system is successful when a user can answer, within a few seconds:

1. Is anything unsafe or mandatory now?
2. What is the next useful action?
3. What changed since I was here?
4. Can I defer or dismiss this, and what does that mean?
5. Why am I seeing this?

while still being able to find every authorized destination through stable navigation.


---

<!-- Source: 60_CONTEXT_DEVICE_AND_FRESHNESS.md -->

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


---

<!-- Source: 61_SCENARIO_ADAPTATION_MATRIX.md -->

# Scenario Adaptation Matrix — Kor 0.7 Design Input

**Status:** design/acceptance mapping derived from the supplied scenario corpora. Kor 0.7 implements the generic mobile primitives described here; scenario-level success still depends on authorized owner publishers/bindings and deployment validation.

## Purpose

Kor must remain one coherent mobile product across very different situations. The scenario mosaics show that the correct response is **not** to add a top-level app module for every scenario. Instead Kor needs a stable information architecture plus a small set of adaptive surface primitives.

This matrix maps recurring scenario families to the mobile presentation/capabilities Kor should provide.

## 120-scenario mosaic — eight experience bands

The supplied 120-scenario set naturally stresses eight broad experience bands in groups of 15. The labels below are Kor design labels, not new owner-domain taxonomies.

| Scenarios | Experience band | Typical need | Kor composition emphasis | Device/offline needs |
|---|---|---|---|---|
| 001–015 | Find & Understand | move from signal/question to structured understanding | announcement, evidence, timeline, compare, relationship, source links | search/cache, provenance, optional media |
| 016–030 | Learn & Share | capture situated knowledge and carry learning through activity | media, checklist/progress, capture, evidence, discussion | audio/photo/file capture, offline media/transcript |
| 031–045 | Collaborate & Create | connect needs, design, versions, experts and next steps | form, discussion, compare, timeline/version, list | drafts, attachments, resumable work |
| 046–060 | Choose & Govern | compare options, criteria, evidence, legitimacy and decisions | compare, evidence, discussion, status, provenance, decision timeline | accessible comparison, secure acknowledgement/actions |
| 061–075 | Organize & Act | give responsible people context, tracked work and evidence | action, checklist, capture, status, map, evidence | camera/QR/location, offline queue, field readability |
| 076–090 | Respond & Coordinate | qualify signals, act quickly, maintain shared reality, survive disconnection | critical announcement, action, timeline, map, status, assignments | push, offline/relay, freshness, permission-safe location |
| 091–105 | Remember & Improve | connect results, decisions, causes and recurrence | timeline, compare/diff, evidence, relationship, outcome links | durable cache, provenance, revision/change indicators |
| 106–120 | Disseminate & Public | explain/publish knowledge while preserving context and source versions | media, announcement, source/provenance, language/version, discussion where enabled | multilingual rendering, low-bandwidth fallback, supersession |

### Design conclusion

The same Kor shell can cover all eight bands if:

- landing/navigation stays stable;
- detail surfaces can compose appropriate blocks;
- owner meaning is preserved;
- device capability and freshness are explicit;
- Kor can hand off to richer Konnaxion/Orgo views when mobile detail is not sufficient.

## 36 canonical scenarios — problem families

The 36 canonical scenarios stress eight systemic problem families. Kor is not expected to solve these system-wide problems alone; it is the human/device boundary that must preserve the required context and action path.

| Canonical problem family | Count | Kor responsibility |
|---|---:|---|
| coordination breakdown | 5 | current shared state, assigned action, handoff context, escalation visibility, freshness |
| knowledge attrition | 5 | capture, provenance, structured method/media, versioned continuity |
| evidence vs noise | 5 | evidence/source blocks, verification state, uncertainty, compare, provenance |
| action-learning loops | 5 | action → evidence → owner outcome → review timeline/lessons |
| capacity / sovereignty | 5 | offline/local operation, exportable evidence/context, no hidden dependency on one provider |
| distributed intelligence | 4 | contributions, expertise/context links, local capture, explainable routing |
| decision traceability | 4 | criteria/options/evidence, decision record, causation/history links |
| signal/context loss | 3 | preserve source, context, revision and meaning across transport/handoffs |

## Urgency stress

The canonical scenarios include routine, moderate, high, critical and immediate situations. This makes several Kor rules non-optional:

- required/critical attention cannot be treated like dismissible recommendation content;
- stale operational data must look stale;
- cross-World interruptive attention is needed for explicitly eligible critical situations;
- push failure must recover through pull/manual/local paths;
- offline action must never be rendered as owner success;
- safety-critical content needs a safe fallback when an adaptive renderer/capability is unavailable.

## Capability coverage by situation

### Investigation / evidence-heavy work

Needed:

- source/provenance view;
- version/change markers;
- evidence block;
- compare block;
- bounded relationship/constellation view;
- full-owner-detail handoff.

Kor should summarize first and allow deep exploration; it should not attempt to reproduce a full knowledge workstation on a phone.

### Learning / knowledge capture

Needed:

- media + transcript;
- structured method/checklist;
- photo/audio/file capture;
- drafts;
- versioned source references;
- progress/continuation.

### Collective design / governance

Needed:

- options/criteria comparison;
- contribution/discussion;
- disagreement/uncertainty visibility;
- decision/provenance timeline;
- accessible long-form detail.

Kor can be the participation/decision companion while Konnaxion may still provide richer analysis/editing when necessary.

### Field execution

Needed:

- one dominant next action;
- concise instructions;
- checklist;
- QR/camera/file/location capture;
- evidence queue;
- strong offline status;
- large touch targets / outdoor readability.

This is one of Kor's strongest natural fits.

### Emergency coordination

Needed:

- explicit safety/critical interruption class;
- cross-World attention rail where policy permits;
- current revision/freshness;
- timeline/map/current assignments;
- offline/local relay;
- degraded dependency status;
- no hidden “dismiss required” behavior.

Kor is a valuable operational edge, but it cannot be the sole source of authoritative incident truth unless the owner architecture explicitly makes it so.

### Review / institutional memory

Needed:

- immutable/traceable event ordering;
- compare/diff across revisions/incidents;
- evidence and owner outcome links;
- explanation of what was known at the time;
- no hindsight rewriting of historical state.

### Public dissemination

Needed:

- localized/media-rich presentation;
- low-bandwidth fallback;
- source/provenance and uncertainty state;
- version/supersession propagation;
- explicit stale translation state.

## Current Kor 0.7 fit

Kor 0.7 implements the scenario-adaptive shell described by this matrix:

- owner-derived Worlds/navigation and minimal landing grammar;
- adaptive semantic blocks for understand/learn/create/choose/act/coordinate/review/publish detail surfaces;
- revision/freshness/translation state;
- A0–A7 attention policy, bounded home slots and cross-World critical attention;
- encrypted local drafts and photo/audio/file/QR/location capture;
- artifact upload/retry/delete before owner-action submission;
- OIDC/PKCE, Keystore device identity, biometrics, FCM wake-up and periodic recovery sync;
- FR/EN app chrome with owner content locale kept independent.

Scenario support still depends on the owner system publishing the relevant authorized surface content/actions. Kor does not synthesize a map, evidence set, decision rule, assignment or emergency obligation that Konnaxion/Orgo did not supply. Deployment-specific owner publishers/bindings and real field/platform validation therefore remain integration/release responsibilities, not missing Kor presentation primitives.

## Acceptance principle

A scenario is not “supported” merely because Kor can display its title and a button.

For scenario coverage, Kor must demonstrate that it can:

1. preserve the correct owner context and permissions;
2. present the information form needed for the human decision/action;
3. capture the required input/evidence with honest local/offline states;
4. preserve freshness/version/provenance where the scenario depends on them;
5. execute or queue consequential actions through the correct owner/IK boundary;
6. recover safely from capability/network failure;
7. remain accessible and understandable in the target field conditions.

## Reference test archetypes

The implementation test suite should eventually include at least one end-to-end archetype from each experience band and at least one **critical/offline** combination. Recommended stress set:

- urgent multi-agency/incident coordination;
- vulnerable-person field visit with offline checklist/evidence;
- evidence comparison with a changed source revision;
- multilingual urgent instruction updated while offline;
- collective option comparison + contribution;
- situated knowledge capture using audio/photo;
- after-action reconstruction from a timeline;
- public publication superseded after its source changes.

These archetypes test composition capability rather than hard-coding scenario-specific product modules.
