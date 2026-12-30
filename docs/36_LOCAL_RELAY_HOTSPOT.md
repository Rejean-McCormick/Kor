# Local Kor Relay / Hotspot Mode

## Goal

Allow nearby Kor devices to exchange authorized human projections, canonical IK interactions and artifact packages without Internet.

The relay is transport infrastructure. It does not become an interaction kernel, workflow authority or owner-domain database.

## Network primitive

Android host mode uses Local Only Hotspot where supported, with NSD/local discovery for Kor service presence. Deployment may use equivalent LAN transport when platform constraints require it.

## Topology

```text
            Phone B
               │
Phone C ─── Relay Host ─── Phone D
               │
            Phone E
```

The complete target uses a bounded star relay topology for deterministic discovery, policy, caching and battery behavior. Arbitrary multi-hop mesh routing is not implied.

## Relay responsibilities

A relay may perform:

- authenticated discovery/join;
- secure session establishment;
- capability negotiation;
- payload framing/chunking;
- backpressure;
- cache/dedupe;
- recipient routing within the local session;
- transport delivery receipts;
- temporary artifact transfer permitted by policy;
- later upstream forwarding without changing canonical interaction identity.

A relay may transport payload classes such as:

```text
ik_interaction
ik_receipt
korio_projection
artifact_ref
artifact_chunk
semantic_package
trust_bundle
kor_delivery_receipt
```

## What relay MUST NOT do

- mint replacement IK IDs for existing interactions;
- redefine correlation/causation;
- generate business authority because it is host;
- mark a command succeeded because it was cached;
- resolve Orgo assignment races;
- validate Kristal truth;
- convert a stale offline credential into online-valid authority;
- alter signed/canonical payload content in transit.

## Join

A participant joining a relay establishes device/session identity and negotiated capabilities. Join proves only what the handshake actually authenticates. Organization/role authorization remains separate.

## Local authority

If a participant submits a complete IK command offline, the relay may store/forward it. The target owner later authenticates, validates, authorizes and admits it.

If a deployment permits a command to be acted on locally before the normal owner is reachable, that requires an explicit delegated authority contract under the relevant Profile/domain policy. Relay hosting alone is never that delegation.

## Delivery receipts

Relay transport receipts use Kor's `KorDeliveryReceipt` contract and are labeled as local transport facts.

```text
relay accepted package
≠ target IK participant accepted interaction
≠ owner-domain effect succeeded
```

## Dedupe

Relay dedupe can use:

- payload digest;
- IK interaction `id`;
- projection `projection_id`;
- artifact digest;
- transport `delivery_id`.

Dedupe MUST preserve distinct interactions even when their human renderings are identical.

## Security

The relay session uses authenticated encrypted transport according to [`47_SECURITY_PROTOCOL_PROFILE.md`](47_SECURITY_PROTOCOL_PROFILE.md). Payload-level signatures/digests remain verifiable end-to-end where present.

Relay peers do not receive full credential portfolios by default. Minimum-disclosure presentations and trust bundles are scoped to the session/purpose.

## Disconnect/reconnect

Clients retain their own canonical/pending records. Reconnect may retransmit safely because interaction identity/idempotency remain stable.

## Privacy

The host may learn network-level participant and timing information. UI/policy must make local-host participation visible and minimize exposed payload/routing metadata.
