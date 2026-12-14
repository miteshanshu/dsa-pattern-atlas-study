# Suffix Sum Versus Prefix Sum

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three ways to see the right side

The task is to know something about everything after a point. Three forms exist as code in this repository. I did not time them. The costs below come from the loops.

![Diagram: Suffix Sum Versus Prefix Sum](../diagrams/suffix-sum-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Something about the part after a point"] --> B
 B["Loop per point: O of n each"] --> C
 C["Suffix array: O of n once, O of 1 each"] --> D
 D["Total minus a prefix: same cells"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-methods.mmd).

## The forms side by side

| form | time for q points | extra space | where it lives |
| --- | --- | --- | --- |
| loop per point | O(n q) | O(1) | `SuffixSumOracle` |
| suffix array | O(n + q) | O(n) | `SuffixSum.build` and `countFlags` |
| total minus a running left count | O(n + q) | O(1) | `ScoreAfterSplit` |

The loop per point is the easiest to get right and is the oracle in the tests. The suffix array pays O(n) once and then reads any tail from one cell.

The third form uses the relation `suf[i] = total - pre[i]`. If the points are visited in order from the left, the tail after the current point is the total minus what has been counted so far, so one running variable replaces the array. The class `ScoreAfterSplit` does that for problem 1422: it counts the ones once, and each step either adds a zero to the left or removes a one from the right.

## What each practice problem uses

Problem 1422 has two readings. `SuffixSum.maxSplitScore` builds the suffix counts of ones and a running count of zeros. `ScoreAfterSplit` is the standalone form with one variable for the ones still on the right. Both give the same score, and a test checks them against the oracle.

Problem 2483 asks for the closing hour. `ShopClosing` builds the suffix counts of busy hours and keeps a running count of quiet hours. The total could replace the array in the same way, because the hours are visited from the left. The class keeps the array so the penalty reads as a plain sum of two named parts.

Problem 123 needs the best trade after each day, which is a maximum from the right and not a sum. `StockTwoTrades` builds that array from the right, then walks from the left with the best trade so far, and adds the two. A running variable cannot replace the array here, because the best trade after a day is not the total minus the best trade before it.

## When to pick which

- If the points are visited in order from the left and the right side is a sum or a count of a fixed array, a total minus a running left count is enough.
- If the right side is needed at arbitrary points, or it is not a sum, build the array from the right.
- If the right side is a maximum or minimum, build the array from the right with that operation. The cells are then not sums, and no subtraction of two cells is meaningful.
- If the array changes between questions, none of these is right, and a later chapter handles that case.

## Memory and size

For `n = 100000` the cells of `long` hold 100001 values, about 800 KB, and the `int` counts about 400 KB. Both are small.

## A test that ties them together

`SuffixSumTest` checks every range of 2000 random arrays against the oracle, and checks `suf[i] = total - pre[i]` against the prefix array of the previous row. `SuffixSumPracticeTest` runs each practice problem against its oracle and the standalone class on 3000 random cases. So the suffix cells, the running variable and the plain loop agree on the same inputs.
