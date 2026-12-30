# Kor → Orgo deployment binding

This is a concrete pinned deployment binding for the E2E qualification path. It admits only `orgo.work.status.submit/1.1.0` and delivers it to the fixed configured Orgo IK endpoint.

Required environment:

```text
KOR_IK_LOCK=/absolute/path/to/deployments/orgo/ik.lock.json
ORGO_BASE_URL=http://127.0.0.1:4000
ORGO_KOR_TOKEN=<Orgo API token with work:read + work:comment>
ORGO_ORGANIZATION_ID=<Orgo organization UUID>
KOR_ALLOW_INSECURE_LOCAL_ORGO=true   # local HTTP only
```

The canonical target URL is configuration-owned; the envelope cannot redirect delivery. The adapter validates the pinned IK envelope schema, the Orgo-owned profile payload and authority, requires the Kor authenticated subject to match `authority.context.subject_ref`, and validates Orgo's returned IK Receipt before reporting owner success.

Re-run `python deployments/orgo/build_lock.py` after any change under this directory; Kor will refuse a tampered dependency set.
