# Protocol Versioning and Compatibility

## Independent version surfaces

Kor distinguishes:

1. **IK Core/envelope version** — external canonical dependency;
2. **IK Profile versions** — use-case semantics;
3. **Korio projection format** — Kor-owned human projection contract;
4. **rendering profiles** — Markdown/email/voice presentation rules;
5. **Kor Relay transport protocol**;
6. **Kor Service API**;
7. **semantic package format**;
8. **owner mobile surface projection format** (`kor.surface/*`);
9. **Android application/database schema**.

A version change in one surface does not silently redefine another.

## IK baseline

Each Kor release pins/declares a compatible IK baseline. For this specification the referenced envelope semantics are `ik/1.1` / IK Core 1.1 family from the supplied baseline.

Kor MUST consume canonical IK schemas/bindings from the pinned dependency rather than copy/fork them as Kor-owned files.

## Profile rules

Profile compatibility is explicit by `id` + semantic `version`.

A renderer can claim support only when it understands all decision-relevant fields, authority requirements and action semantics required by that version.

Unknown consequential semantics fail closed. Read-only display MAY degrade to a safe generic view when policy permits and required fields can be shown without implying unsupported actions.

## Korio projection rules

Current target projection format: `korio/2.0`.

Projection evolution may add optional presentation metadata without changing the referenced IK interaction. Breaking projection changes bump the Korio projection major version.

## Capability negotiation

Email/relay/API clients MAY advertise supported:

- IK baseline;
- Profile IDs/versions;
- Korio projection versions;
- Markdown/rendering versions;
- relay protocol version;
- cryptographic algorithms;
- semantic package versions.

Negotiation does not allow weakening mandatory authority/security rules.

## Deprecation

Deprecated Profile/rendering/protocol versions remain documented with migration paths. A deployment MUST NOT reinterpret an old payload under a new semantic contract solely because field names look similar.

## Legacy 0.3

Kor 0.3 treated Korio as a canonical-ish message envelope with its own `korio_id`, correlation and authority fields. In 0.4 those contracts are legacy migration inputs only. See [`34_MIGRATION_AND_COMPATIBILITY.md`](34_MIGRATION_AND_COMPATIBILITY.md).


## Owner mobile surface rules

Current executable support: `kor.surface/1.0` and `kor.surface/1.1`.

Kor 0.7 implements `kor.surface/1.2`, adding optional adaptive semantic blocks, owner revision/freshness, interruption/dismissal policy and device capability/fallback metadata while retaining 1.0/1.1 compatibility.

Compatibility rules:

- unknown optional block kinds may degrade only when a declared safe fallback preserves meaning;
- unknown consequential/required block semantics fail closed;
- a client must never reinterpret a newer attention/freshness policy as weaker merely because it supports an older schema;
- surface-version negotiation is independent from IK/Profile versions; upgrading the phone projection does not redefine the underlying business interaction.
