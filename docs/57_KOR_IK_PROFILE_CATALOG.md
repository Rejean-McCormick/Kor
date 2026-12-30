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
