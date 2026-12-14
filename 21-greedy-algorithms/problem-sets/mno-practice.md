[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: removals and arrows

## The two problems

| Problem | Asks |
| --- | --- |
| 435 Non-overlapping Intervals | the fewest removals |
| 452 Minimum Number of Arrows | the fewest points |

Both are free on LeetCode, one Medium and one Medium, and both are the sort-by-end reading with a different question on top. Neither had a page in the atlas before this row.

## The order to try them

1. Read [why the removal count is a subtraction](../explanations/mno-removals.md) and write the keep pass from memory, with the comparison written as at or after.
2. Solve 435, then say out loud why the touching pair removes nothing.
3. Read [the fewest points that touch every interval](../explanations/mno-stabbing.md) and rewrite the same pass with the strict comparison.
4. Solve 452, then say why the same touching pair takes one point there.
5. Come back to [the comparison](../comparisons/mno-forms.md) and say which of the two comparisons belongs to which question.

## On the official examples

435 gives `[1, 2]`, `[2, 3]`, `[3, 4]` and `[1, 3]`, where `[1, 3]` goes and the answer is 1; three copies of `[1, 2]`, where two go and the answer is 2; and the touching pair alone, where nothing goes and the answer is 0.

452 gives `[10, 16]`, `[2, 8]`, `[1, 6]` and `[7, 12]`, which takes two arrows; four balloons that do not touch, which take four; and `[1, 2]`, `[2, 3]`, `[3, 4]` and `[4, 5]`, which take two.

## What to watch for

Sorting by the start rather than the end is the first mistake to expect, because the statement's first example has an interval that starts first and ends last. Writing the comparison the wrong way round is the second, and the touching pair is the smallest input that shows it: on 435 a strict keep answers 1 where the answer is 0, and on 452 a non-strict point reading answers 1 where the answer is 2.

The third is overflow. The arrow problem's coordinates reach the ends of the integer range, so a sentinel written as the smallest integer can collide with a real start; the reading keeps its last point in a wider type for that reason.

![Diagram: The order to try the practice in](../diagrams/mno-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the keep pass] --> B[Solve 435]
  B[Solve 435] --> C[Rewrite it with the strict comparison]
  C[Rewrite it with the strict comparison] --> D[Solve 452]
  D[Solve 452] --> E[Say which comparison belongs to which question]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/03-maximum-non-overlapping-intervals.md)
- [435 Non-overlapping Intervals](../solutions/non-overlapping-intervals-435.md)
- [452 Minimum Number of Arrows to Burst Balloons](../solutions/minimum-number-of-arrows-to-burst-balloons-452.md)
- [The ledger of this row](../worked-examples/mno-ledger.md)
