# Attention and Interruption Policy — Kor 0.7 Runtime

**Status:** normative and implemented in Kor 0.7.  
This chapter replaces the 0.6 additive attention model without changing the rule that primary navigation remains stable and owner-derived.

## Problem statement

Kor must answer “what matters now?” without becoming a black-box recommender, a notification firehose or a second authority system.

The 0.6 additive attention score was sufficient for simple ordering, but the scenario corpus includes safety-critical and cross-World situations where **category must dominate convenience signals**. A pinned or heavily promoted optional item must never outrank a critical obligation merely because its numeric score is larger.

Kor 0.7 therefore uses two distinct mechanisms:

1. **attention class** — owner/domain meaning, lexicographically ordered;
2. **within-class ordering** — bounded owner hints + local UX continuity.

## Attention is not navigation

Primary navigation:

- remains stable;
- follows owner navigation;
- does not reorder from urgency, unread count, visits, due dates or engagement.

Attention placements:

- may change as state changes;
- are bounded in number;
- expose a reason;
- never make the underlying destination undiscoverable.

## Attention classes

Highest first:

```text
A0  safety_critical / emergency
A1  required / blocked / escalation-required
A2  overdue / due-soon
A3  assigned / waiting-for-user
A4  resumable / unfinished
A5  changed / unread / new
A6  pinned / explicitly followed
A7  optional / discovery / informational
```

The owner/domain supplies the semantic class or the facts from which an agreed deterministic policy derives it. Kor MUST NOT classify an item as safety-critical merely from words, color, click frequency or a local heuristic.

### Within-class ordering

Only after class is determined may Kor use bounded signals such as:

- explicit owner order/weight;
- nearest due time;
- current surface/context relevance;
- continuation state;
- local pinning;
- last opened/seen;
- stable deterministic tie-breaker.

Frequency of use may improve convenience inside a low-risk class, but MUST NOT lift an item into a higher obligation class.

## Interruption level is separate from importance

Not every important item should interrupt the user.

Owner signal:

```text
interruption.level
  none
  passive
  notify
  priority_notify
  interruptive

interruption.allowed_cross_world
interruption.requires_acknowledgement
interruption.expires_at?
interruption.reason
```

Examples:

- an overdue routine document may be important but only `notify`;
- a safety instruction may be `interruptive`;
- a high-value optional publication may be `passive`.

Kor respects Android/OS notification controls and user policy where allowed. An owner request for interruption does not override platform permission or legal/privacy requirements.

## Dismissal, snooze and acknowledgement are different

Kor 0.7 MUST NOT treat these as one local “hide” operation.

### Dismiss

Presentation preference: stop showing an optional/low-risk promoted card.

Permitted primarily for:

- informational;
- discovery;
- optional changed/unread content.

Dismissal never deletes the item or hides the destination from navigation/search.

### Snooze

Temporary deferral. Allowed only when owner policy says the obligation may be deferred.

A snooze has:

- `until`;
- reason/policy if required;
- owner/local scope;
- revision binding.

### Acknowledge

Explicit human action meaning “I have seen/received this” under an owner contract or IK Profile.

Acknowledgement is consequential and MUST NOT be simulated by locally opening/dismissing a card.

### Non-dismissible classes

By default Kor MUST NOT locally dismiss/suppress from attention:

- safety-critical;
- `required`;
- `blocked` where the user must act/escalate;
- owner policy `dismissal = forbidden`.

A newer owner revision invalidates prior local dismissal/snooze unless the owner policy explicitly says otherwise.

## Revision-bound attention state

Local attention history binds to the owner revision, not only to `surface.created_at`.

Proposed local state:

```text
surface_id
seen_revision?
dismissed_revision?
snoozed_revision?
snoozed_until?
last_opened_at?
pinned
visit_count
```

If `owner_revision > seen_revision`, changed/new state can reappear. This is essential when a long-lived surface changes without being recreated.

## Home orchestration uses slots, not a flat top-N score

A World landing page SHOULD compose a bounded set of attention slots.

Recommended slots:

```text
PRIMARY NOW       0..1
TO DO / REQUIRED  0..2
CONTINUE          0..1
CHANGED / NEW     0..2
PINNED / FOLLOWED 0..1
```

Slots prevent three near-identical items from crowding out useful context simply because they have adjacent scores.

### Deduplication

Kor SHOULD deduplicate or collapse repeated promotions by an owner-provided grouping key such as:

- case/project;
- task group;
- conversation/thread;
- incident;
- publication/source family.

A safety-critical incident may intentionally occupy more than one slot if distinct actions are genuinely required.

## Cross-World attention

World boundaries remain strict. Kor does **not** merge the content of Worlds.

However, an explicitly interruptible item MAY surface through a minimal global attention rail when all of the following hold:

1. the user is currently authorized for the source World;
2. owner policy permits cross-World interruption;
3. the item is in an eligible high attention class;
4. lock-screen/privacy policy allows the disclosed summary;
5. tapping it switches context to the source World before detail/action.

Example:

```text
1 important item in another World
Emergency operations — action required
[Open]
```

The global rail exposes the minimum safe information. It does not show unrelated statistics, people or content from the other World.

## Attention reason vocabulary

Every promoted item SHOULD expose a concise reason, for example:

- Action required
- Safety update
- Due today
- Overdue
- Waiting for you
- Continue where you left off
- Updated since your last visit
- New response
- Pinned by you

A reason is explanatory copy, not proof of authority. Advanced detail may show the owner signal/revision that produced it.

## Notification policy

Notifications are delivery channels for attention, not a separate truth source.

A notification MUST preserve:

- source World/context;
- owner object/action reference;
- attention/interruption reason;
- privacy-safe content;
- revision/expiry when relevant.

Opening a notification performs navigation only unless the user then executes an explicit action. Inline notification actions use the same owner/IK action contract as in-app actions.

## Anti-patterns

Kor MUST NOT:

- sort the bottom navigation by attention score;
- let `owner_weight` promote an optional item above a critical/required class;
- let visit frequency override a deadline;
- hide a required item for 24 hours merely because the user tapped “dismiss”;
- infer “urgent” from all-caps text, emoji or a red color;
- acknowledge an obligation because the screen was opened;
- disclose sensitive cross-World details in a global attention surface;
- flood the user with one notification per low-level owner event.

## Success criteria

The attention system is successful when a user can answer, within a few seconds:

1. Is anything unsafe or mandatory now?
2. What is the next useful action?
3. What changed since I was here?
4. Can I defer or dismiss this, and what does that mean?
5. Why am I seeing this?

while still being able to find every authorized destination through stable navigation.
