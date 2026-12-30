# ADR-0010 — A Kor Relay transports; it does not gain authority

**Status:** Accepted target

## Decision

A phone may host a local Kor network using Android Local Only Hotspot and NSD. The relay role grants transport/cache responsibility only. Business/role authority requires a separate signed delegation/credential/policy.

## Consequences

- Nearby operation works without Internet.
- Malicious/accidental hotspot hosts cannot assign roles merely by hosting.
- Offline authority is explicit and reconcilable.
