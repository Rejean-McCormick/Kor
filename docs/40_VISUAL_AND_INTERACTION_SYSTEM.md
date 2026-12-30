# Visual and Interaction System

## Design objective

Kor’s UI must let a user distinguish **signal**, **request**, **commitment**, **authority**, **verification** and **synchronization** at a glance without becoming visually militarized or alarm-heavy.

## Semantic visual tokens

Use shape + text + icon + color:

- information: neutral info icon + label;
- action required: action icon + deadline;
- time critical: timer/clock + explicit remaining time;
- verified online: check + “Online confirmed”;
- verified offline: check-outline + “Offline — revocation not confirmed”;
- invalid/revoked: stop/error icon + reason;
- queued offline: device/queue icon + “On this device”;
- relayed locally: nearby/relay icon + “Sent to local relay”;
- owner confirmation: server/check icon + “Confirmed by owner.”

## Korio presentation kind icons

Icons are secondary to text. Suggested Material-symbol semantics:

- invitation — person/add or event invitation;
- information request — help/search/question;
- contribution — add note/upload;
- alert — notification important;
- task offer — assignment/add task;
- assignment — assignment turned in/person check;
- mandate — verified user/credential;
- receipt — receipt/check;
- status — sync/activity;
- revocation — block/remove.

## Cards

A Korio card has three visual zones:

```text
[context + source/context]      [time / deadline]
[kind icon] Title
summary or requested action
[status chips]                    [primary action]
```

No more than one dominant primary action per card.

## Deadline display

Always show exact time in detail, even if relative time is used in list:

- list: “Accept in 4 min”;
- detail: “Accept by 14:05 (4 min). Complete by 14:40.”

If device time differs materially from trusted server time, display a warning and use server-adjusted countdown.

## Motion

Motion communicates state transition, not urgency theater. Avoid flashing. Critical alerts use persistent layout and clear sound/haptic policy rather than aggressive animation.

## QR

QR presentation:

- quiet zone preserved;
- high contrast;
- no logo obscuring modules unless error-correction tests prove it safe;
- human-readable expiry and purpose adjacent;
- brightness boost optional and reversible;
- screenshot policy determined by mandate sensitivity, not globally disabled.

## Local network screen

Hosting state uses a recognizable “signal center” motif: central Kor mark with participant nodes. This is informational; do not imply exact physical positions.


## Primary page visual grammar

The signature Kor surface is a **quiet, sparse mobile projection** of an owner-domain page.

Recommended order:

```text
context / World
large title
one short state/announcement

large primary action

2–4 compact stats

small relevant/recent content set
secondary “See more” path
```

Visual rules:

- one action is clearly dominant; secondary actions do not compete with it;
- large touch targets and generous spacing matter more than dashboard density;
- statistics are compact, labeled and understandable without decoration;
- the owner context remains visible enough that the user knows where they are;
- information density increases only after the user enters detail;
- avoid grids of equally weighted cards that reproduce desktop complexity on a phone.

## Adaptive block visual grammar — 0.7 runtime

Adaptive detail blocks must feel like one Kor system, not a collection of mini-apps. Shared rules:

- context/World and owner identity remain recoverable;
- one local dominant action at a time;
- block headings describe the human purpose, not protocol internals;
- critical/required state uses persistent text + icon + shape, never color alone;
- freshness is adjacent to the content/action it qualifies when material;
- local/queued/sent/admitted/owner-confirmed states use the same status vocabulary across checklist, capture, evidence and forms;
- maps, graphs and comparisons have accessible non-spatial/non-tabular alternatives;
- optional blocks may collapse; required safety content must not be hidden behind an unlabeled disclosure control.

### Attention slots

Landing-page attention uses visually stable slots rather than an endlessly re-sorted feed. The dominant action does not jump between positions because a low-priority card changed.

### Cross-World critical rail

When policy permits, a cross-World critical pointer is visually distinct from normal cards but remains compact. It shows the minimum safe context, reason and action to open the source World. It does not display a foreign World's full stats/list in the current World.

### Freshness tokens

Use explicit labels such as:

- `Updated 2 min ago`;
- `Aging — verify soon`;
- `Stale — last update 14:37`;
- `Expired — refresh required`;
- `Freshness unknown`.

Color may reinforce but never replace the wording.

## Constellation visual grammar

The constellation is a contextual exploration surface, not the universal Kor home. When used:

- focus is visually dominant but not coded as “more true”;
- relation families use consistent line/icon/label semantics;
- node size may encode bounded salience only when explainable;
- source/verification/sync state uses explicit labels/icons, not proximity alone;
- recentering preserves continuity and supports reduced motion;
- no force-directed jitter after the layout is considered settled;
- users can switch to a structured list/tree with equivalent content/actions;
- a clear route returns to the owner-domain page that opened the constellation.

Concept shapes may differ by semantic family (person, place, resource, task/action, evidence/source, role), but shape is redundant with text/icon for accessibility.

## Email visual principle

Email HTML, when generated, is a progressive enhancement over the same Markdown meaning. No remote image or brand graphic is required to understand the Korio. Minimal mode is intentionally typographic and compact.
