# Notifications, Alerts and Calls

## User choice

Kor respects notification preferences, quiet modes and organization policy while allowing explicitly configured urgent escalation. Channel selection never changes canonical interaction meaning.

## Channels

- in-app surfaces;
- Android notifications;
- email;
- local relay indication;
- server/provider voice call where policy allows.

FCM or provider push is a wake-up/delivery hint, never canonical state.

## Notification identity

Notification IDs are device delivery identities. They reference `projection_id`/IK `id`; they do not replace them.

## Actions

Inline notification actions map through the same Profile-specific action builder as in-app actions. A button cannot directly mutate Orgo or other owner state through provider callback semantics.

## Calls

Voice escalation may render a Korio summary and collect a narrowly defined response. Provider DTMF/speech results are transport input that must be deterministically mapped to a new IK interaction before any domain effect.

## Escalation

Escalation policy can consider urgency, delivery failures, response deadline and explicit preferences. It MUST NOT infer that someone declined merely because one channel failed.

## Delivery facts

Push delivered/opened, call answered and email accepted are Kor transport facts. None is equivalent to Task Offer acceptance or owner-domain completion.


## Attention and interruption — 0.7 runtime

Notification delivery is derived from explicit attention/interruption policy, not from a generic numeric engagement score. Importance and interruption are distinct. An owner item may be `required` but only `notify`, or `safety_critical` + `interruptive` where policy permits.

Cross-World notification/attention must reveal only the minimum safe context until the app switches to the source World and revalidates authorization/revision.

Repeated low-level updates from the same owner incident/project SHOULD be coalesced by grouping/revision so Kor does not create alert fatigue. Coalescing must preserve the highest active attention class, acknowledgement requirement and expiry/deadline.

Opening a notification marks only presentation/open state. It never acknowledges or completes an owner obligation unless the user executes an explicit mapped action.
