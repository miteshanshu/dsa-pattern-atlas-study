[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Kept | Removed |
| --- | --- | --- |
| the lesson intervals | 3 | 1 |
| a touching pair | 2 | 0 |
| three copies of one interval | 1 | 2 |
| a nested pair | 1 | 1 |
| a thousand intervals | 355 | 645 |

| Case | Steps |
| --- | --- |
| the lesson intervals | 4 |
| a touching pair | 2 |
| three copies of one interval | 3 |
| a nested pair | 2 |
| a thousand intervals | 1000 |

A step is one interval the reading looked at, so the steps are the intervals in the list, and the removal count is always the list minus the kept.

## The points

| Case | Points |
| --- | --- |
| the lesson balloons | 2 |
| four apart | 4 |
| four in a chain | 2 |
| a thousand intervals | 340 |

The lesson balloons are `[10, 16]`, `[2, 8]`, `[1, 6]` and `[7, 12]`: one point at 6 serves `[1, 6]` and `[2, 8]`, one point at 12 serves `[7, 12]` and `[10, 16]`, so the answer is 2. Four balloons that do not touch need one each, and four that chain end to start need two, because each shared endpoint is inside both of its neighbours.

The thousand intervals are drawn from a fixed seed, so the numbers are the same on every run: 355 kept, 645 removed, and 340 points, each reading taking one look per interval.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 435 | 1, 2, 0 |
| 452 | 2, 4, 2 |

Both are checked against a search rather than against the reading they are supposed to agree with: 435 against every subset of the intervals, which is the largest set that does not clash, and 452 against every subset of the endpoints as the points to shoot. The touching pair is where the two readings disagree on purpose, and both searches agree with the reading on their own problem.

## What the ledger is for

Every number here is a print from the compiled code, not a value worked out by hand, so a change to the reading that moves an answer shows up as a different number in this table. The three shapes that matter are the touching pair, which separates the two comparisons, the nested pair, which shows that the interval kept is the one that ends earliest rather than the one that starts earliest, and the copies, which show that only one of three equal intervals can stay.

![Diagram: The demo cases and the counts behind them](../diagrams/mno-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The kept count and the removals agree]
  B[The kept count and the removals agree] --> C[Except on the touching pair]
  C[Except on the touching pair] --> D[Where the two comparisons part]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/03-maximum-non-overlapping-intervals.md)
- [The three questions and the boundary](../comparisons/mno-forms.md)
- [Practice route: removals and arrows](../problem-sets/mno-practice.md)
- [The removal count as a subtraction](../explanations/mno-removals.md)
