# The ledger

## What the demo prints

| Case | Max | Busiest at |
| --- | --- | --- |
| lesson | 2 | 2 |
| touching | 1 | 1 |
| apart | 1 | 1 |
| copies | 3 | 2 |
| nested | 2 | 2 |
| empty | 0 | 0 |

The max column is how many events run at once at the busiest moment, and the second column is the earliest moment that count is reached. The empty list prints 0 for the moment because the run prints what it prints; the number carries no meaning there, since nothing ever runs.

## The profiles

The lesson profile is 1, 2, 2, 1, 2, 1, 2, 1, 1 and 0 from instant 1 to instant 10. The touching pair is 1, 1, 1, 1 and 0, because the second event starts as the first ends. The apart pair is 1, 0, 0, 1 and 0. The three copies are 3, 3 and 0. The nested list is 1, 2, 1, 2, 1, 1, 1, 1, 1 and 0. The empty list has no profile at all.

## The first moment a target is reached

The demo asks for the first moment two run at once: 2 for the lesson, none for the touching pair, none for the apart pair, 2 for the copies and 2 for the nested list.

## What the practice prints

121 answers 5 and then 0, and 53 answers 6 and then 1.

## What is checked rather than printed

Two hundred random lists are checked against marking every instant, the profile is checked instant by instant, and the busiest moment is checked to carry the maximum. Nothing in this ledger is worked out by hand: every number above is what the run printed.

## Where to read next

- [The lesson](../notes/11-maximum-concurrent-events.md)
- [Practice](../problem-sets/cnc-practice.md)

![Diagram: the ledger](../diagrams/cnc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check the small ones]
    B[The tests check the small ones] --> C[The harness checks the natives]
    C[The harness checks the natives] --> D[Nothing is worked out by hand]
```

</details>
