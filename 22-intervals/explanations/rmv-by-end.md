# Why the earliest end wins

## The rule

Sort on the right end and keep an interval when it starts past the last kept end. The first interval in that order is the one that frees the room soonest, so keeping it cannot cost a later choice anything.

The exchange argument is what turns that into a proof. Take any best answer and let its first interval be A. The interval the rule takes, B, ends no later than A does, so replacing A with B keeps every later interval of that answer valid and keeps the count the same. Repeating the argument on what is left shows that some best answer is exactly the rule's answer.

## Why the start order does not work

The interval that starts first may end last. In the lesson, 1 to 3 starts first and blocks 1 to 2, 2 to 3 and 3 to 4 from being kept together with it, so a start-order reading that kept it would keep one where two are possible.

## The boundary

The row uses closed intervals, so the test is `interval[0] > lastEnd` and two intervals that meet at one point cannot both stay. With half-open intervals the same rule reads `interval[0] >= lastEnd`, which is exactly the boundary the taxi practice problem uses.

## Why removal is the same count

The intervals that stay and the intervals that go are a partition of the list, so the fewest removals is the length minus the most kept. Nothing has to be counted twice, and the row's tests check that the two add up on random collections.

## What the row checks

The rule is compared with a search over every subset on every triple drawn from a small pool, on two hundred random collections in the tests, and on three hundred in the harness.

![Diagram: why the earliest end wins](../diagrams/rmv-by-end.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The end frees the room] --> B[Sort on the right end]
    B --> C[Keep what starts past the last end]
    C --> D[The exchange argument holds]
```

</details>
