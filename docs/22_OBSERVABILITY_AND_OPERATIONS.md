# Observability and Operations

## Goal

Operators must distinguish **human delivery**, **IK admission/reliability** and **owner-domain outcome** without logging sensitive payloads.

Key questions include:

```text
Are Korio projections being rendered and delivered?
Are pending IK interactions leaving devices/relays?
Are IK interactions accepted/rejected/conflicted?
Are owner-domain outcomes reconciling?
Are Task Offer responses reaching Orgo exactly once logically?
Are QR verifications/redeems and trust bundles healthy?
Are location sessions ending correctly?
Are email/provider callbacks trustworthy and processing?
Is any tenant/reader boundary leaking data?
```

## Metrics

Suggested metric families:

### Projection / delivery

- projection render latency/failure by Profile/rendering version;
- email/push/relay/voice delivery state;
- Android sync freshness;
- relay backlog/storage/backpressure;
- semantic package render/cache failure.

### IK boundary

- interactions emitted/received by Profile/class;
- admission accepted/rejected;
- idempotent replay counts;
- idempotency conflicts;
- Receipt latency;
- pending queue age/attempt distribution;
- unsupported Profile/version errors.

### Owner reconciliation

- assignment outcome latency/conflict;
- contribution/evidence intake result;
- artifact upload/reference failure;
- owner-state refresh lag;
- orphaned reconciliation count.

### Security / trust

- authority rejection reasons in broad categories;
- invalid projection/package signatures;
- QR verification states/replay attempts;
- trust-bundle staleness;
- webhook/transport authentication failures.

Do not use user IDs, exact location, full Task IDs, email subjects/bodies or credential values as general metric labels.

## Tracing

Trace cross-boundary work with redacted identifiers:

```text
human action
→ projection/action id
→ IK interaction id / correlation
→ Kor Service adapter
→ target participant
→ IK Receipt/Event
→ owner reconciliation
→ projection refresh
```

IK `correlation_id` is semantic/cross-system correlation. W3C trace context, when used, remains technical tracing and is not interchangeable with IK causality.

## Audit

Audit consequential facts such as:

- device registration/revocation;
- availability/critical preference changes;
- human response submitted with interaction/Profile reference;
- authority/mandate verification and exercise attempt;
- location session start/stop;
- evidence submission;
- policy/admin changes;
- relay session security events.

Audit records distinguish transport observation, IK admission and owner-domain result.

## Health/readiness

The Koali local launcher exposes `GET /health/orgo`. It uses the active Kor
binding to read the configured loopback Orgo identity and checks that it belongs
to the intended organization. The endpoint returns HTTP 200 with
`orgo_ready: true`, or HTTP 503 with `orgo_ready: false`. Koali requires this
probe alongside the service checks. The existing `/health/ready` reports
SQLite, IK binding availability and optional push configuration.

Kor Service exposes dependency-aware readiness/degraded status for:

- IK/Profile contract registry/bindings;
- owner participants required by deployment;
- email/push/voice providers;
- artifact storage;
- EkoH/SemantiK adapters;
- trust/revocation services.

An optional voice outage should not mark unrelated cached read flows unavailable.

## Reconciliation jobs

Durable jobs cover:

- pending interaction sent but Receipt missing;
- provider delivery callback missing;
- owner effect committed but projection refresh missing;
- artifact uploaded but interaction submission interrupted;
- location session orphaned after process/device failure;
- QR exercise timeout with unknown owner outcome.

Reconciliation uses canonical IDs/idempotency and owner contracts, never ad-hoc cross-database writes.

## Email observability

Track typed states such as render version, SMTP acceptance, DSN/MDN when available, parse/quarantine state, trusted authentication observations, App Link resolution and reply-to-IK mapping outcome.

Remote tracking pixels are not the primary read signal.

## Runbook

See [`30_RUNBOOK.md`](30_RUNBOOK.md).
