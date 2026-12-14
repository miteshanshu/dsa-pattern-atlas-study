[Queue](../README.md) | [Repository root](../../README.md)

# Two Ways to Answer a Stream

## A recount on every arrival

- Keep the whole stream and rebuild the counts from it after each arrival.
- Scan the stream from the start for the first character whose count is one.
- No line and no trimming, so the code is short and obviously correct.
- Each arrival costs a full pass, so the stream costs a square of its length.

## Counts plus a line

- Keep the counts permanently and the arrivals in a line.
- Bump, enqueue and trim the front, then read the front.
- Each character is enqueued once and dequeued at most once, so the stream is linear.
- The state is two structures, so the code has one more moving part.

## Which is which

- The recount is the definition written out, which makes it the right oracle for tests.
- The line is the version that scales, because it never looks at a character twice.
- The recount needs the whole stream in memory, while the line needs only the arrivals that are still candidates.
- On a stream of a few characters the two are indistinguishable, and the difference appears only when the stream grows.

## What both keep

Both answer the same character at every step, and the tests compare them on hundreds of random streams. Neither needs the alphabet to be sorted, and neither looks ahead: the answer at each step uses only the characters that have already arrived.


![Diagram: recount or trim](../diagrams/fn-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recount each step"]
 A --> B["Counts plus a line"]
 B --> C["One pass either way"]
```

</details>
