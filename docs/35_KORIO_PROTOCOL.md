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
