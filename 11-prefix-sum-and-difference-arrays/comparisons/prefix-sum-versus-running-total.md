# Prefix Sum Versus a Running Total

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three ways to get sums

The task is to answer sums over parts of one array. Three methods exist as code in this repository. I did not time them. The costs below come from the loops.

![Diagram: Prefix Sum Versus a Running Total](../diagrams/prefix-sum-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sums over parts of one array"] --> B
 B["Loop per question: O of n each"] --> C
 C["Prefix array: O of n once, then O of 1"] --> D
 D["Running total: O of n once, O of 1 space"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-methods.mmd).

## The methods side by side

| method | time for q questions | extra space | where it lives |
| --- | --- | --- | --- |
| loop per question | O(n q) | O(1) | `PrefixSumOracle.rangeSum` |
| prefix array | O(n + q) | O(n) | `PrefixSum.build` and `rangeSum` |
| running total | O(n) for one pass | O(1) | `StepByStepSum`, `SplitArrayWays` |

The loop per question has no setup and is the easiest to get right. It is the oracle in the tests for that reason. It is also the slowest when there are many questions on a long array.

The prefix array pays O(n) once and O(n) memory, and then every question is one subtraction. It wins when the questions are many, or when they are not known in advance.

The running total keeps one number while walking. It fits when every question is about a prefix of the array, in the order of the walk, such as "is the total still at least 1?" or "is the left sum at least the rest?". No array is needed, because each question is answered at the moment the walk passes the cell.

## What each practice problem uses

Problem 1413 asks for the lowest running total, so one variable for the total and one for the lowest is enough. The class `StepByStepSum` does that. The array form in `PrefixSum.minStartValue` gives the same answer, and a test checks that both agree with a loop that tries every start.

Problem 2270 asks about each cut. The left sum is the running total and the right sum is the whole total minus it, so one pass with one variable works. The class `SplitArrayWays` does that. The array form `PrefixSum.waysToSplit` gives the same count.

Problem 1031 needs the sum of a window that ends at one position and the best window that ends before another. That is a question about ranges that start in the middle, so the array is the natural form. The class `TwoSubarraysSum` builds the array and reads two cells per window.

## When to pick which

- If the questions are about the front part of the array, in order, use a running total.
- If the questions are about ranges that start anywhere, use the array.
- If there are only a few questions and the array is short, a loop is fine and is easier to read.
- If the array changes between questions, none of these is right, and a later chapter handles that case.

## Memory and size

For `n = 100000` the prefix array of `long` holds 100001 cells, which is about 800 KB. That is small. The reason to prefer a running total on a large input is clarity of intent, not memory.

## A test that ties them together

One test in `PrefixSumPracticeTest` runs the three standalone classes against the oracle on 3000 random arrays. Another runs `PrefixSum` against the oracle on 3000 arrays. So the array form, the running form and the plain loop agree on the same inputs, and no method is trusted because another method says so.
