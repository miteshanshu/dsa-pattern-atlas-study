[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Values | k | Sorted |
| --- | --- | --- |
| 3,4,2,6,5,8 | 2 | 2,3,4,5,6,8 |
| 6,5,3,2,8,10,9 | 3 | 2,3,5,6,8,9,10 |
| 2,1,4,3 | 1 | 1,2,3,4 |
| 1,2,3,4,5 | 2 | 1,2,3,4,5 |
| 7 | 0 | 7 |

| Values | Window | Pops | Comparisons |
| --- | --- | --- | --- |
| 3,4,2,6,5,8 | 3 | 6 | 7 |
| 6,5,3,2,8,10,9 | 4 | 7 | 10 |
| 2,1,4,3 | 2 | 4 | 3 |
| 1,2,3,4,5 | 3 | 5 | 4 |
| 7 | 1 | 1 | 0 |

The window is k plus one on every row, which is the size the assumption allows and no more. The pops equal the number of values, because every value leaves the heap exactly once.

## The thousand value run

A thousand values with a k of fifty, built by rotating blocks of fifty one so that no value sits more than fifty places from home, came out sorted under both readings. The heap never held more than 51 values, made 1000 pops and 1000 pushes, and the insertion reading made 9864 comparisons and 8868 swaps. The check on the input confirmed it was k-sorted before either reading ran.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 264 | 12 and 1 |
| 1353 | 3 and 4 |

Both are checked against an independent reference: a three-pointer program for the ugly numbers up to the problem's largest index, and an exhaustive day assignment for the events problem.

![Diagram: the lesson cases and the counts behind them](../diagrams/ksa-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Lesson cases from the demo] --> B[The window is k plus one]
  B[The window is k plus one] --> C[Pops equal the values]
  C[Pops equal the values] --> D[Both readings give the same order]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/18-sort-k-sorted-array.md)
- [Heap, insertion or a full sort](../comparisons/ksa-forms.md)
- [Practice route](../problem-sets/ksa-practice.md)
