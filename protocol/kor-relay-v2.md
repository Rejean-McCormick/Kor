# Kor Relay Protocol v2

## Purpose

Authenticated local transport of Kor/IK packages without Internet.

## Discovery and join

Peers discover a relay, authenticate the local session and negotiate protocol/security capabilities. Join grants transport participation only.

## Payload frame types

```text
ik_interaction
ik_protocol_record
korio_projection
artifact_ref
artifact_chunk
semantic_package
trust_bundle
kor_delivery_receipt
```

## Identity

Frames have transport IDs. Existing IK interactions retain their canonical IK `id`; Korio projections retain `projection_id`.

## Integrity

Frames carry length/type/digest and session replay protection. End-to-end payload signatures/digests remain intact.

## Backpressure

Receivers advertise bounded windows/storage. Relay may delay/refuse low-priority transfer under resource pressure without rewriting payload semantics.

## Reconnect/dedupe

Dedupe uses transport ID, payload digest, IK `id`, projection ID and artifact digest as appropriate.

## Authority invariant

Relay acceptance/forwarding is a Kor transport event. It is not IK admission and not business success.
