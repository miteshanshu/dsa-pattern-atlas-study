# The ledger

## What the demo prints

| Case | Values |
| --- | --- |
| lesson | 1, 3, 6, 5, 3 |
| single | 5, 5, 5 |
| none | 0, 0, 0, 0 |
| edge | 0, 7 |
| negative | -3, -3, 4, 4 |

The lesson is three overlapping updates on five positions, the single is one update over the whole array, the empty case has no updates, the edge case updates only the last position of a two-cell array, and the negative case has two updates that do not touch.

## The coverage readings

Three ranges, 0 to 2, 1 to 3 and 2 to 4, give coverage 1, 2, 3, 2 and 1, a largest coverage of 3, the first position covered twice at 1, and no position covered four times, which the run prints as -1.

## What the practice prints

1674 answers 1 and then 2. 995 answers 2, then -1, then 3.

## What is checked rather than printed

Two hundred random batches are checked against applying every update cell by cell, and a hundred random range sets are checked the same way for coverage, so the marks are compared with a reading that shares no code with them. Nothing in this ledger is worked out by hand: every number above is what the run printed.

![Diagram: the ledger](../diagrams/rng-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lesson 1 3 6 5 3] --> B[Coverage 1 2 3 2 1]
    B[Coverage 1 2 3 2 1] --> C[Max coverage 3]
    C[Max coverage 3] --> D[Negative deltas cancel]
```

</details>
