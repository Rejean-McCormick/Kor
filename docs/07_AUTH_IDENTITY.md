# Authentication, Identity and Device Trust

**Status:** target specification.

## Identity layers

Keep these questions distinct:

```text
Authentication: who controls this session?
Organization membership: which Orgo tenant may this subject enter?
Authorization: what may the subject do in Orgo?
Device trust: what registered device/key is making this request?
Mandate holder binding: who/what may present this specific mandate?
Suitability: is the subject appropriate for this task in this context?
```

No one layer replaces the others.

## Native authentication

Preferred native flow is standards-based OIDC Authorization Code with PKCE through a system browser/custom tab. The Android app is a public client and MUST NOT contain a client secret.

The Kor Service may exchange/validate tokens only through documented identity contracts. A Koali identity/session is not automatically an Orgo-authorized session; explicit subject/organization mapping remains required.

For upstream Orgo deployments that currently expose only cookie-oriented web sessions, the mobile integration requires an explicit native-token boundary rather than scraping web cookies.

## Session design

- short-lived access token;
- refresh credential rotated/revocable when supported;
- tokens never stored in pending interaction queue metadata;
- logout revokes server session where possible and destroys local secure token material;
- cached work may remain only according to retention/offline policy;
- organization disablement must block next online authorization even if offline data remains readable according to local policy.

## Device registration

On first successful enrollment, the app creates a non-exportable signing key in Android Keystore and registers the public key with Kor Service.

Device record includes:

```text
device_id
subject_id
organization_id
public_key
key_algorithm
app_instance_id
app_version
platform_version
push_registration_ref
created_at
last_seen_at
revoked_at
```

Do not use IMEI, IMSI, SIM serial or other persistent hardware identifiers.

## Device-bound high-value actions

Selected actions MAY require a device signature over a server challenge, for example:

- accepting a sensitive Task Offer;
- presenting a holder-bound mandate;
- redeeming a high-value mandate;
- changing high-impact notification/escalation preferences.

Play Integrity may be used as an additional risk signal online. It MUST NOT replace user authentication, authorization, mandate signature verification or organization policy.

## Biometrics

The app MAY require Android biometric/device-credential confirmation before displaying or using a sensitive mandate. Biometric data never leaves the OS biometric subsystem and is not collected by the app.

## Lost/stolen device

Server-side device revocation stops new online tokens/mandates and marks the device untrusted. Remote deletion is best-effort on next connectivity; documentation MUST NOT promise immediate deletion from a device that remains offline.

Short mandate expirations, holder binding and limited local retention reduce offline exposure.

## IK authority alignment

Device/session authentication is an input to IK receiver admission, not a substitute for it. A human action crossing a system boundary carries the authority claims required by the target Profile; the receiver validates those claims and authorizes locally.

Kor MUST NOT infer that a device registered to a user is authorized for every Profile, Orgo organization or mandate scope.
