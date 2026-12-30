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
