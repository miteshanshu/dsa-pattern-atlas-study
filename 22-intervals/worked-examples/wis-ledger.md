# The ledger

## What the demo prints

| Case | Profit | Count |
| --- | --- | --- |
| lesson | 180 | 3 |
| single | 10 | 1 |
| touching | 90 | 2 |
| apart | 12 | 2 |
| nested | 110 | 2 |
| empty | 0 | 0 |

The profit column is the largest total weight of a set of non-overlapping jobs, and the count column is the largest number of them, which is the same recurrence with every weight set to one.

## The sorted order and the search

On the lesson the sorted order is 1 to 3, 2 to 5, 4 to 6 and 6 to 7, and the last compatible index for each is none, none, 0 and 2. Those four answers are what the recurrence reads.

## What the practice prints

354 prints 3 for the envelopes 5 by 4, 6 by 4, 6 by 7 and 2 by 3, and then 1 for three envelopes that all measure 1 by 1, which is the equal-width rule doing its work. 33 prints 4 for the target 0 in 4 5 6 7 0 1 2 and then -1 for the target 3, which is not in the array.

## What is checked rather than printed

Two hundred random job sets are checked against trying every subset and keeping the non-overlapping one with the largest total, so the recurrence is compared with a reading that shares no code with it. Nothing in this ledger is worked out by hand: every number above is what the run printed.

![Diagram: the ledger](../diagrams/wis-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lesson 180] --> B[Touching 90]
    B[Touching 90] --> C[Nested 110]
    C[Nested 110] --> D[Empty 0]
```

</details>
