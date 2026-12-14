# The ledger

## What the demo prints

| Case | Rooms | Closed |
| --- | --- | --- |
| lesson | 2 | 2 |
| touching | 1 | 2 |
| apart | 1 | 1 |
| copies | 3 | 3 |
| nested | 2 | 2 |
| empty | 0 | 0 |

The rooms column is the number all three official readings agree on. The closed column is the reading where a shared point needs two rooms, and it differs from the first only on the touching case.

## The busiest moment

The demo also prints the earliest moment at which the most meetings are running: 5 for the lesson, 1 for the touching pair, 2 for the apart pair, 1 for the copies, 2 for the nested list and 0 for the empty list.

## What the practice prints

The two practice readings print their official examples. 373 answers the pairs 1 and 2, 1 and 4, 1 and 6 for the first example and the pair 1 and 1 twice for the second. 502 answers 4 and then 6.

## What is checked rather than printed

Two hundred random lists are checked so that the heap, the sweep and the event pass agree, and the tests check the closed reading against marking every point. Nothing in this ledger is worked out by hand: every number above is what the run printed.

## Where to read next

- [The lesson](../notes/07-meeting-rooms-ii.md)
- [Practice](../problem-sets/rm2-practice.md)

![Diagram: the ledger](../diagrams/rm2-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check the small ones]
    B[The tests check the small ones] --> C[The harness checks the natives]
    C[The harness checks the natives] --> D[Nothing is worked out by hand]
```

</details>
