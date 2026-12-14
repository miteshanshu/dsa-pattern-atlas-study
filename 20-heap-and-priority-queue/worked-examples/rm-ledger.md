[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Ropes | Cost | Plan |
| --- | --- | --- |
| 4, 3, 2, 6 | 29 | 2+3, 4+5, 6+9 |
| 1, 2, 3, 4, 5 | 33 | 1+2, 3+3, 4+5, 6+9 |
| 8, 4, 6, 12 | 58 | 4+6, 8+10, 12+18 |
| 5, 5 | 10 | 5+5 |
| 10 | 0 | none |

| Ropes | Merges | Pops | Pushes |
| --- | --- | --- | --- |
| 4, 3, 2, 6 | 3 | 6 | 2 |
| 1, 2, 3, 4, 5 | 4 | 8 | 3 |
| 8, 4, 6, 12 | 3 | 6 | 2 |
| 5, 5 | 1 | 2 | 0 |

The plan column shows the joins in order, each written as the two lengths and their sum. Both readings charge the same total on every row of the table, and every total matches an exhaustive search over every order of joins.

## The thousand rope run

A thousand ropes between one and a hundred long cost 484711, with 999 joins, 1998 pops and 998 pushes, and the two-queue reading charged the same. The cost is at least the total length of the ropes, because every rope is paid for at least once, and it is at most the total length times the number of joins, because no rope is paid for more often than that.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 3066 | 2 and 4 |
| 2233 | 20, 216 and 8 |

The first number of each row is the first official example, and the rest follow in the order the problem lists them. Both are checked against an exhaustive search over the same inputs, not against the reading they are supposed to agree with.

![Diagram: the lesson cases and the counts behind them](../diagrams/rm-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Lesson cases from the demo] --> B[The plan shows the joins]
  B[The plan shows the joins] --> C[The cost is their sum]
  C[The cost is their sum] --> D[Both readings agree on every case]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/17-minimum-cost-to-connect-ropes.md)
- [Heap, two queues or a re-sort](../comparisons/rm-forms.md)
- [Practice route](../problem-sets/rm-practice.md)
