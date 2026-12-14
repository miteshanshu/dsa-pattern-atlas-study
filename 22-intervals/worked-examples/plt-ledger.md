# The ledger

## What the demo prints

| Case | Platforms | Arrival first |
| --- | --- | --- |
| lesson | 3 | 3 |
| touching | 1 | 2 |
| apart | 1 | 1 |
| copies | 3 | 3 |
| empty | 0 | 0 |

The platforms column is the handover reading, which the event list and the pointer walk both give. The arrival-first column differs only on the touching case, where a train leaves at the instant another arrives.

## The busiest instant

The demo prints the earliest instant at which the most trains are standing: 1100 for the lesson, 1000 for the touching pair, 900 for the pair that never meets, 800 for the three copies and 0 for the empty timetable.

## What the practice prints

88 answers the merged array 1, 2, 2, 3, 5, 6 and then 1 on its own. 977 answers 0, 1, 9, 16, 100 and then 4, 9, 9, 49, 121.

## What is checked rather than printed

Two hundred random timetables are checked so that the event list and the pointer walk agree, and the closed reading is checked against marking every instant. Nothing in this ledger is worked out by hand: every number above is what the run printed.

## Where to read next

- [The lesson](../notes/08-minimum-platforms.md)
- [Practice](../problem-sets/plt-practice.md)

![Diagram: the ledger](../diagrams/plt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check the small ones]
    B[The tests check the small ones] --> C[The harness checks the natives]
    C[The harness checks the natives] --> D[Nothing is worked out by hand]
```

</details>
