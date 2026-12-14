# The ledger

## What the demo prints

| Case | Pieces | Length |
| --- | --- | --- |
| lesson | 3 | 10 |
| nested | 1 | 9 |
| touching | 1 | 4 |
| apart | 2 | 2 |
| copies | 1 | 2 |
| empty | 0 | 0 |

The pieces column is how many disjoint pieces the union has. The length column is the covered length under the half-open convention, and the pairing reading prints the same number for every case.

## The lesson pieces

The lesson merges into 1 to 6, 8 to 10 and 15 to 18. Their lengths are 5, 2 and 3, which is the 10 the demo prints.

## What the practice prints

2570 answers the pairs 1 and 5, 2 and 3, 3 and 4, 4 and 6 for its first case, and 1 and 3, 2 and 4, 3 and 6, 4 and 3, 5 and 5 for its second. 26 keeps two values from 1, 1, 2 and five from 0, 0, 1, 1, 1, 2, 2, 3, 3, 4.

## What is checked rather than printed

Two hundred random lists are checked so that the merge and the pairing agree, the pieces are checked to be sorted and disjoint, and the length is checked against marking every covered point. Nothing in this ledger is worked out by hand: every number above is what the run printed.

## Where to read next

- [The lesson](../notes/10-interval-union-length.md)
- [Practice](../problem-sets/uni-practice.md)

![Diagram: the ledger](../diagrams/uni-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check the small ones]
    B[The tests check the small ones] --> C[The harness checks the natives]
    C[The harness checks the natives] --> D[Nothing is worked out by hand]
```

</details>
