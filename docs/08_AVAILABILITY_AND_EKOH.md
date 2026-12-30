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
