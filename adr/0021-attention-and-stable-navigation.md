# ADR-0021 — Attention orchestration with stable owner-derived navigation

**Status:** Accepted / normative  
**Date:** 2026-10-02

## Context

ADR-0020 makes Kor a filtered mobile projection of Konnaxion and Orgo. A phone still needs to answer a different question from a desktop: among all authorized surfaces, what deserves attention now?

Using urgency or recency to constantly reorder the bottom navigation would make the interface unpredictable and would turn local recommendation behavior into a competing information architecture. Conversely, rendering owner surfaces exactly as received leaves Kor as a passive renderer and does not provide a fluid mobile experience.

## Decision

Kor separates **navigation stability** from **attention promotion**.

- Primary navigation is derived from owner-provided navigation metadata and remains stable. Attention score does not move tabs.
- `More` keeps every authorized root destination discoverable and adds local search. User pinning may order the `More` list but never removes destinations.
- `kor.surface/1.1` adds explicit owner-authored `attention`, `promotion`, `continuation`, stable navigation metadata and bounded secondary actions.
- Kor may combine these owner signals with local-only UX state such as last opened/seen, visit count, pinning, temporary dismissal and interrupted/resumable context.
- The attention engine is deterministic and explainable. It favors required work, deadlines, assigned work, unread/changed context, continuation and explicit user pinning. It produces a human reason such as “Action requise”, “À faire aujourd’hui”, “Nouveau” or “Continuer où vous étiez”.
- Local “seen” state may suppress repeated unread/changed promotion after the current projection was viewed, but cannot suppress owner obligations, deadlines, permissions or business state.
- A World landing surface may promote one dominant action and a small number of attention cards. It must not become a desktop dashboard.
- Detail navigation follows `parent_surface_ref` so Back reconstructs the owner hierarchy. Last-opened local state restores useful context after restart.
- Internal `kor://surface/<surface_id>` links are navigation-only and resolve only to an already-authorized cached surface.

## Owner actions

An `owner_action_ref` is not executable authority by itself. Kor queues only the local request `{surface_id, owner_action_ref}`. The trusted deployment binding must build a complete canonical IK interaction from the current owner surface and authenticated principal. The service validates that interaction through the canonical binding before queueing transport.

UI states keep transport, admission and owner outcome distinct. A button press or successful upload never means business success.

## Consequences

Kor becomes more useful without inventing a new domain model. Owners remain responsible for the semantic meaning and eligibility of attention signals. Kor owns only presentation/ranking policy and local UX history. Ranking must remain inspectable, bounded and replaceable; it is not a hidden person score or authority mechanism.
