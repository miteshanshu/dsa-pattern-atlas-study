[Queue](../README.md) | [Repository root](../../README.md)

# First Non-Repeating Character in Stream

## The row and what it asks

Every row so far was given its whole input at once. This row is handed one character at a time, and after each one it must answer with the first character seen so far that has not repeated.

The difficulty is that the answer can change twice on one arrival. A new character that is unique becomes the answer only if nothing older is still unique, and a character that repeats can remove itself from the answer even if it was the answer a moment ago.

## The guide this row creates

The technique had no guide, so this row creates [Queue + Frequency Array](../../patterns/queue-plus-frequency-array.md): the page, its diagram and a template implementation taken from the row's own engine.

## The two structures

- A frequency array of twenty-six slots counts every character that has arrived, and never forgets.
- A line holds the characters in arrival order, including the ones that have already repeated.
- After each arrival, the front of the line is trimmed while its count is above one, because a character that has repeated can never be the answer again.
- What is left at the front is the oldest character that has appeared exactly once, which is the answer, and an empty line answers with a marker.

## The lesson

The stream is `a a b c b d`, fed into a line of two cells.

- The first `a` is new, so the counts hold one `a`, the line holds `a` and the answer is `a`.
- The second `a` makes the count two, and the line is trimmed twice, which empties it, so the answer is `#`.
- The `b` is new and the answer is `b`; the `c` arrives and the answer is still `b`, because `b` is older and still unique.
- The second `b` makes its count two, so the front is trimmed and the answer becomes `c`.
- The `d` arrives last, and the answer stays `c`, because `c` is still the oldest unique character.

The answers read `a # b b c c`, and the counters read six fed, three trims, three still waiting, a peak of three and two characters that reached a count of two.

## What the answer has to keep true

- The answer is always the first character of the stream so far whose count is exactly one, or the marker when there is none.
- The counters add up: every arrival is one enqueue, and every enqueue is either trimmed or still waiting.
- A character that has repeated is never reported again, however many times it arrives afterwards.
- The recounting oracle, which rebuilds the counts from the whole stream on every step, gives the same answers on hundreds of random streams.

## Where this goes next

The next row keeps the line but makes it a double-ended one, so a sliding window can drop values from both ends: the largest value in every window of a fixed width.


![Diagram: count, enqueue, trim, answer](../diagrams/10-first-non-repeating-character-in-stream.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each character arrives once"]
 A --> B["Its count goes up"]
 B --> C["The front is trimmed"]
```

</details>
