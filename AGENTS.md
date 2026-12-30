<!-- koa-multilingual-v6-20261129:begin -->
> **Référence de développement multilingue :** [Architecture multilingue du dépôt](docs/MULTILINGUE_ARCHITECTURE.md). Elle décrit le fonctionnement cible achevé et prévaut sur les anciennes orientations linguistiques. Les [adaptations et vérifications du code](docs/CODE_A_METTRE_A_JOUR_MULTILINGUE.md) sont suivies séparément. Les états de version, preuves historiques, verrous et contrats d’exécution propriétaires restent inchangés.
<!-- koa-multilingual-v6-20261129:end -->

# AI / automation repository rules

## Where to start

- Use the [development guide](docs/33_DEVELOPMENT_AND_CI.md) for standalone Windows and service checks. Use the [Koali manifest](koali.integration.json) for the integrated launcher, ports and health probes.
- Read the [Orgo deployment profile](deployments/orgo/README.md) before changing the binding. Record service readiness, authenticated Orgo readiness, owner transaction results and Android qualification as separate observations in [Validation](VALIDATION.md).
- Keep local runtime files, credentials, private reports and backups out of source control and AI exports. Run an owner transaction only against an explicitly designated test target because the transaction writes to Orgo.

## Canonical names

- **Kor** = personal mobile access/projection layer for authorized Konnaxion and Orgo surfaces, plus human delivery and field-execution capabilities.
- **Korio** = human-facing semantic projection of an IK interaction/protocol record; it is a contextual capability, not Kor's primary navigation model.
- **Interaction Kernel / IK** = canonical cross-system envelope/Profile semantics where adopted.
- **Konnaxion** = owner/source of its domain surfaces, World context and navigation metadata exposed to Kor.
- **Orgo** = operational work owner and source of its projected operational surfaces/navigation.
- **Da'at/Kristal** = established knowledge boundary/epistemic ownership.
- **EkoH** = contextual expertise input.

## Authority

Never grant authority merely because a message, QR, email, relay package or projection is signed/delivered. Preserve the IK rule: sender transports claims; receiver authenticates, validates, authorizes and admits locally.

## Do not drift

Automation MUST NOT:

- reintroduce `korio_id` as canonical cross-system identity;
- redefine Korio as an independent message envelope;
- create a Kor-specific causal/idempotency/authority model parallel to IK;
- treat a relay host as business authority;
- equate transport delivery with IK acceptance or domain success;
- equate `accepted` with `succeeded`;
- make Kor a second Orgo work engine;
- create a Kor-only canonical navigation hierarchy that competes with Konnaxion/Orgo navigation;
- make `Explore / Work / Nearby / Me` or any other fixed Kor tab set the product's canonical information architecture;
- dynamically reorder primary navigation from urgency/recency/engagement signals; attention belongs on landing/content promotion, while owner-derived navigation remains stable;
- infer owner-domain urgency, obligations, permissions or success from text, clicks, frequency, transport state or local ranking; use explicit owner signals and canonical observations;
- bypass Da'at/Kristal ownership for epistemic claims;
- convert EkoH into a universal person score;
- introduce MVP/phased scope language as product architecture.

Use IK `id`, Profile, correlation, causation, idempotency, authority and artifact semantics through the pinned canonical dependency. Kor-owned schemas cover projection, transport and local UX state only.
