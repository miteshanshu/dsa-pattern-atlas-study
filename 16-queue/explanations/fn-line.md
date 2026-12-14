[Queue](../README.md) | [Repository root](../../README.md)

# The Line That Is Trimmed at the Front

## Why a line at all

The answer is about order, not about values: it is the oldest character that is still unique. Counts alone cannot say which unique character came first, so the arrivals have to be kept in the order they happened.

A line keeps exactly that order, and the front is the oldest arrival, which is why the answer is read from the front rather than searched for.

## Why the trimming is safe

A character is trimmed only when it reaches the front with a count above one. Two facts make that safe:

- A character with a count above one can never be the answer, at this step or at any later step, because counts only grow.
- Trimming from the front removes characters in arrival order, so the first character left is the oldest one that has not been disqualified.

Characters deeper in the line that have repeated are left alone until they reach the front, which is where the disqualification is applied.

## The four moves

- Bump the count of the arriving character, which may disqualify it.
- Enqueue the arrival behind everything already waiting, which keeps the order.
- Trim the front while its count is above one, which may remove several characters on one arrival.
- Answer the front, or the marker when the line is empty.

## What it costs

- One enqueue per arrival, so `n` over the whole stream.
- At most one dequeue per character over the whole stream, because a character is dequeued once and never returns.
- One array lookup per trim, so the trimming adds nothing beyond the dequeues themselves.

That is why the whole stream is linear, even though a single arrival can trim many characters.

## What the counters show

Six arrivals give six enqueues and three trims, so three characters are still waiting. The peak of three is reached early, when three distinct characters were waiting at once, and the two repeats are the two characters whose count reached two.

## Where it goes wrong

- Reading the front before trimming, which can report a character that has already repeated.
- Trimming only the arriving character, which leaves older repeated characters at the front.
- Dropping characters from the middle when they repeat, which breaks the order the line exists for.
- Answering the last arrival instead of the front, which confuses the newest with the oldest.


![Diagram: take, trim, answer](../diagrams/fn-line.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the front character"]
 A --> B["Trim while its count is high"]
 B --> C["Answer the front"]
```

</details>
