# ADR-0020 — Kor is the mobile projection of Konnaxion and Orgo

**Status:** accepted / normative for product information architecture.

## Context

The earlier Kor UX evolved toward a Kor-specific mental model with fixed top-level surfaces such as `Explore`, `Work`, `Nearby` and `Me`, and treated the semantic constellation as a primary exploration surface.

That model creates unnecessary duplication. A person using Kor should not need to learn a second taxonomy beside the Konnaxion/Orgo World they already belong to.

## Decision

Kor is the **personal mobile access/projection layer for authorized Konnaxion and Orgo surfaces**.

1. The current World/context is the root of the mobile experience where Worlds are exposed by the owner environment.
2. Kor derives visible navigation from the authorized Konnaxion/Orgo navigation rather than maintaining a fixed canonical Kor tab hierarchy.
3. A phone may surface the 3–5 most useful authorized destinations directly and place remaining destinations behind `More` or an equivalent full-navigation surface.
4. Main pages are minimal: context/title, short announcement/current state, one dominant action, a few general stats and a small relevant/recent content set.
5. Detail is progressively disclosed through the same logical owner-domain structure.
6. Korio, semantic constellation, QR/camera, notifications, local relay, email and offline sync are contextual/transversal capabilities rather than mandatory top-level product domains.
7. Kor may filter, rank, summarize and cache presentation material using explicit authorized context, but it does not mint new owner-domain identity, permissions, hierarchy, workflow state or business truth.
8. Consequential actions continue to use owner contracts/IK Profiles and remain subject to receiver authentication, validation, authorization and admission.

## Consequences

- `Explore / Work / Nearby / Me` is no longer the canonical phone navigation model.
- Konnaxion/Orgo should expose stable surface/object references, navigation metadata, summaries, stats and available actions sufficient for a deterministic mobile projection.
- Deep links and notifications should prefer the relevant owner-domain surface/object/action instead of routing through a generic Korio inbox when possible.
- The semantic constellation remains supported but is opened from context as an optional exploration/detail mode.
- Local relay remains supported but appears as connectivity/context capability rather than a permanent primary destination.
- Identity, Worlds, preferences, credentials and sync state are generally accessible from avatar/profile/settings rather than requiring a permanent `Me` tab.

## Invariants

- Presentation simplification does not change owner-domain semantics.
- Mobile ranking does not grant authorization.
- Cached data does not become authoritative merely because it is available offline.
- Transport/delivery does not imply IK acceptance or business success.
- `accepted` does not mean `succeeded`.
