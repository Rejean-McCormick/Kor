# Credentials, Roles and Contextual Filtering

## Principle

Kor must answer **“appropriate for this role in this context?”**, not **“is this a good/trusted person?”**

## Inputs

A qualification decision may use:

- validated credential references;
- issuer and credential status;
- expiry;
- EkoH contextual expertise signals;
- Orgo/organization policy;
- safeguarding requirements;
- availability window;
- geography/travel feasibility where consent/policy permits;
- conflicts of interest;
- training recency;
- human approval gates;
- task-specific limits.

## Example — hardware pickup

A person can be eligible when:

- voluntarily available;
- within feasible travel range;
- allowed to make/pick up purchases;
- any financial mandate/gate is satisfied;
- can meet the deadline.

No professional credential may be needed.

## Example — transporting a child

Eligibility can require, depending on organization/law/policy:

- appropriate driver credential/status;
- vehicle/insurance requirements;
- safeguarding/background authorization where lawfully applicable;
- explicit guardian/organization mandate;
- role-specific training;
- no relevant restriction/conflict;
- time/location feasibility.

Kor must not infer these requirements universally; configured policy defines them.

## Example — archaeology project

All nearby participants may submit observations. A basic filter can prioritize assignment of a **Review excavation context** role to people with validated archaeology-related credentials and relevant EkoH signals. Uncredentialed observations remain visible to authorized reviewers with their verification status.

## Credential minimization

Role matching should operate on claims such as:

```text
credential_type = archaeology_field_methods
issuer_trusted_for = museum_project_policy_v3
status = valid
expires_at > task_window
```

rather than copying complete documents into Kor.

## Explainability

When safe and privacy-preserving, show:

- “You received this because you opted into local field projects and have a validated archaeology credential relevant to this role.”

Avoid revealing sensitive internal risk flags or third-party data not appropriate to the user.

## No universal score

Forbidden product patterns:

- one 0–100 “trust score” visible across contexts;
- combining unrelated credentials into moral ranking;
- treating EkoH weight in one domain as authority in another;
- silently penalizing people for declining Korios;
- reputation gamification for high-risk roles.
