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
