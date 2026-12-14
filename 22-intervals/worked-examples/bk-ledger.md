# The ledger

## What the demo prints

| Case | Answer |
| --- | --- |
| 15 to 25 | refused |
| 20 to 30 | accepted |
| 25 to 35 | refused |
| 0 to 10 | accepted |
| 40 to 50 | accepted |

The calendar holds 10 to 20 and 30 to 40, so the first request collides with the earlier booking, the second fits exactly between them, the third collides with the later one, and the last two fit before and after.

## The overlap counts

Three bookings 1 to 3, 2 to 4 and 3 to 5 put 2 in force at once by the sweep and 2 by the tree. Three copies of 2 to 4 put 3 in force both ways. Two bookings apart put 1 in force both ways, and an empty calendar puts none both ways.

## What the practice prints

1893 answers true for ranges 1 to 2, 3 to 4 and 5 to 6 over the question 2 to 5, and false for ranges 1 to 2 and 3 to 4 over the same question. 315 answers 2, 1, 1 and 0 for the array 5, 2, 6, 1, and 0 and 0 for two equal values.

## What is checked rather than printed

Two hundred random calendars are counted day by day and compared with both the sweep and the tree, so the two readings are checked against a third that shares no code with either. Nothing in this ledger is worked out by hand: every number above is what the run printed.

![Diagram: the ledger](../diagrams/bk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Overlap refused] --> B[Touching accepted]
    B[Touching accepted] --> C[Two in force at once]
    C[Two in force at once] --> D[Tree agrees with the sweep]
```

</details>
