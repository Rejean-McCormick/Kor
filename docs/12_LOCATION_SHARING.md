# Location Sharing

**Status:** target specification.

## Principle

Location sharing is **task-scoped, explicit and time-bounded**. The application is not a general tracker.

The user should understand:

```text
who can see location
why it is needed
which task it relates to
when sharing starts
when it stops
whether precise or approximate location is required
```

## Android approach

Avoid `ACCESS_BACKGROUND_LOCATION` in the complete design. When live task tracking is needed, the user starts a visible **location foreground service** from the task screen while the app is in use. Android then shows an ongoing notification and the user can stop sharing.

Required platform capabilities are expected to include:

```text
ACCESS_COARSE_LOCATION and/or ACCESS_FINE_LOCATION
FOREGROUND_SERVICE
FOREGROUND_SERVICE_LOCATION
```

The exact manifest is implementation authority when source exists.

## Session model

```text
location_session_id
task_id
subject_id
device_id
started_at
stopped_at?
precision_policy       COARSE_ALLOWED | PRECISE_REQUIRED
sampling_policy
viewer_policy
retention_policy
purpose
status                 ACTIVE | STOPPED | EXPIRED | REVOKED
```

Starting a session must be a deliberate UI action. Assignment alone does not start tracking.

## Visibility

Owner/domain policy specifies viewers, typically:

- assigned coordinator/dispatcher;
- explicitly authorized team members;
- no general organization-wide map unless policy grants it.

The app must not expose exact live location through push notification text.

## Precision

Prefer coarse/balanced accuracy when enough. Use high accuracy only when the Task really depends on it, for example a difficult pickup/handoff point. User denial of precise location should degrade gracefully where policy permits.

## Sampling and battery

Sampling is adaptive:

- lower frequency when stationary;
- balanced-power fused location by default;
- higher frequency only during short active transport where operational value justifies it;
- upload batches when safe;
- stop immediately on task/session termination.

The system should communicate stale timestamps clearly; a map point is never assumed current without its observed time.

## Offline

While disconnected, a started session may keep a bounded encrypted local track if the user was told this will happen. On reconnect, policy determines whether to upload:

- all retained samples;
- reduced/derived checkpoints;
- nothing, if the session was configured live-only.

Offline upload must preserve original observation timestamps.

## Derived events

Kor Service MAY derive operational events such as:

- entered pickup geofence;
- arrived near destination;
- stopped sharing.

If published across systems, a derived fact is emitted as an IK Event only after the publisher has committed the observation/session fact locally. It remains evidence/projection, not automatic Task completion.

## Retention

Default target policy:

- raw high-frequency samples: shortest practical period, suggested maximum 24 hours after task completion unless a documented use requires more;
- derived operational checkpoints: may remain with Task evidence according to Work retention policy;
- user can see active session and recent collection status.

Production deployment must set actual retention by law, organization policy and documented purpose.

## Play policy implications

Google Play restricts background location to core use cases. The foreground-service design deliberately avoids permanent background tracking. Any later introduction of `ACCESS_BACKGROUND_LOCATION` requires a new ADR, policy review, prominent disclosure, Play declaration/review and updated Data Safety documentation.


## IK boundary

Location samples remain Kor-owned session data unless an explicit owner contract says otherwise. Cross-system publication uses an admitted Profile such as `kor.location.session.changed/1.0.0` or an owner-specific Profile. Consequential domain effects require their own command; merely sharing location cannot silently complete work.
