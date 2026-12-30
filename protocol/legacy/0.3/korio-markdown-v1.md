# Korio Markdown Profile v1

Canonical media type:

```text
text/markdown; charset=UTF-8; variant=CommonMark
```

The profile uses a conservative CommonMark subset: headings, paragraphs, emphasis, bullets, inline/fenced code and ordinary links. Critical meaning must remain understandable if Markdown punctuation is shown literally.

Required generation properties:

- concise natural language;
- explicit response/execution deadlines when relevant;
- no dependency on remote assets;
- no hidden HTML-only content;
- no action acceptance through link GET;
- stable Korio reference visible in body/footer;
- optional exact reply commands only where policy permits.

See `docs/52_KORIO_MARKDOWN_PROFILE.md` for the full specification.
