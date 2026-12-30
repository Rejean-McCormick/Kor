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
