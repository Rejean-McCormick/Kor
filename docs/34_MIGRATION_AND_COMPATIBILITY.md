# Migration and Compatibility

## Compatibility principle

Kor 0.4 is an architectural correction of Kor 0.3 around the established Interaction Kernel. Human capabilities remain; duplicated canonical interaction semantics are removed.

Migration MUST preserve evidence/history. Signed historical Korio v1 envelopes are not rewritten as though they had originally been IK interactions.

## 0.3 → 0.4 semantic changes

| Kor 0.3 concept | Kor 0.4 meaning |
|---|---|
| `KorioEnvelope` canonical-ish message | `KorioProjection` of canonical IK interaction/protocol record |
| `korio_id` | legacy source ID; new canonical interaction uses IK `id`; projection uses `projection_id` |
| Korio `kind` | non-canonical `presentation.kind`; use-case semantics come from IK Profile |
| Korio correlation/reply graph | IK `correlation_id` / `causation_id`; email/thread grouping is projection |
| Korio authority fields | IK `authority` claims + receiver/Profile policy |
| Local Command | `PendingInteraction` containing complete IK envelope |
| Korio receipt | split into IK Receipt vs Kor Delivery Receipt vs execution evidence |
| `DispatchOffer` gateway state | owner/Profile interaction + Kor Task Offer projection; Orgo remains assignment authority |
| `MandateCredential` Kor authority object | Kor `MandatePresentation` of authority/credential/artifact material governed by IK/Profile/domain policy |
| Kor Gateway | Kor Service / interaction adapter; no generic business authority |
| Korio signing | projection/package integrity only; not replacement operational authority |

## Legacy identity mapping

For a historical Korio v1 record:

```text
legacy_korio_id
   ↓ migration map
legacy source artifact / migration record
   ├── resulting IK interaction id (if semantically converted)
   └── projection_id(s)
```

Never silently reuse a legacy `korio_id` as an IK `id` unless a controlled migration contract explicitly guarantees uniqueness/format/semantic identity and records the conversion.

## Conversion strategies

### Historical immutable record

If a v1 Korio is historical evidence only, preserve it as a legacy artifact with digest and render it through a compatibility viewer. Do not manufacture new business effects.

### Pending actionable record

If an old offline command is still pending, migrate only when its meaning maps deterministically to a known IK Profile. Build a new IK envelope, retain the legacy artifact/ref, and record the mapping/audit reason.

Ambiguous privileged commands require human/operator review.

### Existing email

Existing email `Message-ID` and thread metadata remain valid transport history. Link them to new IK/projection IDs through explicit migration mappings.

## Orgo compatibility

Kor 0.4 does not assume new Orgo table states. Task/Case/assignment state remains Orgo-owned. Kor uses admitted IK Profiles/boundaries to request effects and observe committed changes.

If an Orgo deployment lacks a required Profile adapter, that integration is incomplete; Kor does not compensate by becoming the canonical owner of Orgo work state.

## Schema evolution

Top-level 0.4 Kor schemas define only Kor-owned projection/transport/local state. Legacy 0.3 schemas are retained under `schemas/legacy/0.3/` for migration.

IK schemas are pinned external dependencies and are not forked under `schemas/`.

## Android database migration

Database migration should:

1. add canonical `interaction_id` and `projection_id` columns/tables;
2. preserve legacy IDs in explicit legacy fields/mapping tables;
3. convert local commands to `PendingInteraction` only when deterministic;
4. split transport receipts from IK protocol receipts;
5. rebuild Korio threads from IK relations/domain context;
6. preserve artifact digests/source references;
7. regenerate projections rather than treating legacy rendered text as canonical semantics.

## Relay compatibility

Relay v2 capability negotiation distinguishes IK records, Korio projections and delivery receipts. Legacy v1 peers may be supported through an explicit compatibility adapter that treats v1 Korio envelopes as opaque legacy artifacts unless deterministic mapping is available.

No downgrade may weaken mandatory authority/security checks.

## QR compatibility

Legacy Kor `MandateCredential` QR payloads remain verifiable only under their original versioned signing/policy contract. New QR generation uses `MandatePresentation` bound to the established authority/domain model.

## Removal policy

Legacy readers/migration code can be removed only after retention/support policy permits and no required historical artifacts depend on them. Migration history itself remains auditable.


## 0.6 → 0.7 adaptive-surface compatibility

The executable 0.7 runtime preserves 1.0/1.1 input compatibility while enabling 1.2.

`kor.surface/1.2` is backward compatible with the existing surface identity/navigation model. Migration principles:

1. existing `1.0`/`1.1` surfaces keep their current minimal rendering;
2. new `blocks[]` are optional and never required to interpret an old surface;
3. owner `revision`/freshness is additive; clients without it fall back to the existing created/expiry behavior without claiming stronger freshness;
4. local timestamp-only seen/dismiss state migrates conservatively — it must not suppress a new owner revision when the mapping is uncertain;
5. new interruption/dismissal policy defaults safe: unknown critical semantics cannot become locally dismissible by migration;
6. unsupported required blocks use explicit fallback or disable the consequential path;
7. navigation keys/owner refs remain stable across the upgrade.

No migration may convert local `dismissed_until` into owner acknowledgement or completed work.
