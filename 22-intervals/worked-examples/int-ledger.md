# The ledger

## What the demo prints

| Case | Stretches | Length |
| --- | --- | --- |
| lesson | 6 | 11 |
| apart | 0 | 0 |
| touching | 1 | 0 |
| nested | 2 | 2 |
| empty | 0 | 0 |

The stretches column is the closed reading. The half-open reading reports 3 for the lesson, 0 for the touching pair, 2 for the nested pair and 0 elsewhere.

## The lesson stretches

The six stretches are 1 to 2, 5 to 5, 8 to 10, 15 to 23, 24 to 24 and 25 to 25. Three of them are single points, which is why the half-open count is three and the total length is 11 rather than 14.

## What the practice prints

15 answers the triples -1, -1, 2 and -1, 0, 1 for its first case, nothing for 0, 1, 1, and the triple 0, 0, 0 for three zeros. 392 answers true for abc in ahbgdc and false for axc in ahbgdc.

## What is checked rather than printed

Two hundred random pairs of lists are checked against a search over every pair of intervals, and the count and the length are checked against the list the walk builds. Nothing in this ledger is worked out by hand: every number above is what the run printed.

## Where to read next

- [The lesson](../notes/09-interval-intersection.md)
- [Practice](../problem-sets/int-practice.md)

![Diagram: the ledger](../diagrams/int-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check the small ones]
    B[The tests check the small ones] --> C[The harness checks the natives]
    C[The harness checks the natives] --> D[Nothing is worked out by hand]
```

</details>
