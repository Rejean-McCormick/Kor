# Korio Markdown Low-Bandwidth Profile

## Goal

Provide a complete, accessible, low-bandwidth human rendering of a Korio projection backed by a canonical IK interaction.

**Media type:** `text/markdown; charset=UTF-8; variant=CommonMark`

## Design rules

1. Human meaning is complete without HTML/images/machine parts.
2. Security/decision-critical facts are explicit in text.
3. Presentation language never upgrades local/transport/IK status.
4. Response deadline and execution deadline are distinct.
5. Exact reply commands are shown only when mapped to a known Profile action.
6. Free-form Markdown is never the source of canonical authority fields.
7. The rendering identifies the canonical interaction/profile through metadata/reference when policy permits.
8. Accessibility remains valid when Markdown formatting is stripped.

## Recommended structure

```markdown
# <short title>

<context in natural language>

## Requested

<what is being asked or what happened>

## Timing

- Reply before: **2026-10-01 14:20 America/Toronto**
- Complete before: **2026-10-01 14:50 America/Toronto**

## Authority / source

<short human explanation when relevant>

## Respond

Reply exactly `ACCEPT` or `DECLINE` if those actions are permitted,
or reply normally when the Profile accepts structured/free-form information.

[Open in Kor](https://...)

Interaction: `<IK id>`
```

Sections are omitted when irrelevant.

## Natural language first

The rendering should read like a clear human message, not serialized protocol. Structured labels are used where ambiguity is operationally harmful: deadlines, quantity, location, mandate scope, action state and authority/provenance.

## Bandwidth tiers

| Tier | Representation |
|---|---|
| `text-critical` | essential plain/Markdown only |
| `markdown` | complete Markdown, no remote assets |
| `compatible` | plain + Markdown + optional HTML |
| `portable-rich` | compatible + Korio projection + optional canonical IK record/artifact parts |

Large resources use metadata/digest/reference with deferred fetch when possible.

## Relationship to semantic model

```text
canonical IK interaction + authorized owner context
                │
        Kor projection planner
                │
      ┌─────────┼─────────┐
      ▼         ▼         ▼
  Markdown   Android   Constellation
```

These are multiple human projections of the same canonical interaction/context.

## Reply grammar

Exact tokens may include:

```text
ACCEPT
DECLINE
ACK
```

Recognition is scoped to the resolved original interaction/Profile. Quoted previous content, signatures and forwarded text are excluded. A recognized token creates a new IK interaction only after identity/policy requirements are met.

## Example

```markdown
# Equipment needed — Sector B

We need someone to pick up two 10 mm masonry drill bits and bring them to Sector B.

## Timing

- Accept before: **14:20 America/Toronto**
- Deliver before: **14:50 America/Toronto**

## Authority / source

If your acceptance is confirmed, the work owner will issue/present the scoped authority required for pickup according to policy.

## Respond

Reply `ACCEPT` or `DECLINE`.

[Open in Kor](https://kor.example/k/...)

Interaction: `01...`
```
