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
