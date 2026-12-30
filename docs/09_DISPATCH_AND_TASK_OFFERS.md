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
