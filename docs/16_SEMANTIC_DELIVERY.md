# Semantic Delivery and SemantiK Architect

## Decision

Kor is **semantic-first but not heavy-runtime-first**.

Human semantic context is derived from canonical IK interactions, authorized owner-domain projections and semantic services. Kor does not create a second canonical operational graph.

Complementary Kor-owned outputs include:

1. **semantic package** — bounded concepts, relations, provenance/artifact refs, policy tags, action refs and salience inputs;
2. **Markdown/text rendering** — complete low-bandwidth human meaning;
3. **optional HTML rendering**;
4. **Korio projection package** — structured human projection referencing the canonical IK interaction.

SemantiK Architect remains upstream/server-side by default for heavy semantic/language realization. Kor Android contains the complete lightweight navigation/runtime needed by the product.

## Why

- natural navigation without heavy NLP on every device;
- predictable offline/battery behavior;
- complete human-readable email/Markdown path;
- one canonical interaction/context can project to multiple human surfaces;
- provenance/versioning remains attached to projections;
- no visual graph becomes a hidden authority or query language.

## Mobile semantic package

Illustrative fields:

```json
{
  "package_id": "sha256:...",
  "interaction_refs": ["ik:01..."],
  "owner_refs": ["orgo:task/..."],
  "content_version": "...",
  "policy_version": "...",
  "language": "fr-CA",
  "focus": "concept:delivery",
  "concepts": [
    {"id":"concept:delivery","labels":{"fr-CA":"livraison"},"kind":"action"}
  ],
  "relations": [
    {"from":"concept:pickup","kind":"before","to":"concept:delivery","artifact_refs":["..."]}
  ],
  "salience": [
    {"concept_id":"concept:pickup","score":0.82,"explain_ref":"..."}
  ],
  "renderings": {
    "markdown_ref":"sha256:...",
    "plain_ref":"sha256:..."
  }
}
```

Coordinates are absent because layout is local presentation state.

## Natural constellation

The user navigates by focus and authorized neighborhood. Salience means useful-to-display, not truth, authority or moral worth. Reader/permission policy applies before display.

## Critical instructions

Decision/safety-sensitive interactions retain a complete versioned structured/text rendering. The user must not need to reconstruct critical meaning from spatial layout.

A rendering change that affects human meaning creates a new projection/content version and may invalidate stale cached renderings; it does not mutate the underlying IK interaction.

## Email relationship

The same Korio projection can produce concise `text/markdown` email. Low-bandwidth recipients receive sufficient human meaning without the whole semantic neighborhood.

## Kristal distinction

Kor semantic packages are presentation/navigation material. They are not Kristal assertions. Provenance uses explicit `ArtifactRef`/owner references and the established Da'at/Kristal boundary when epistemic processing is needed.

## On-device boundary

The complete Kor product does not require the full SemantiK Architect implementation on every phone. This is an architectural separation, not a deferred product phase: Android contains all local semantic navigation, caching, accessibility and rendering capabilities required by Kor, while heavy upstream semantic compilation remains owned by its service boundary.
