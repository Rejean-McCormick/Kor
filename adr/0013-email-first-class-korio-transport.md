# ADR-0013 — Email is a first-class Korio transport

**Status:** accepted for target specification.

## Decision

Email is a native Korio transport, not merely a fallback notification bridge. A recipient may consume and respond to eligible Korios entirely by email, open them in Kor, or opt for app-only delivery.

## Consequences

- raw email preservation/provenance becomes a core integration concern;
- threading, DSN/MDN and authentication results are normalized as evidence;
- email transport never creates business authority by itself;
- all consequential actions preserve explicit authorization/idempotency rules.
