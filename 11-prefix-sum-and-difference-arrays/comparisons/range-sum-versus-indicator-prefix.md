# Range Sum Versus Indicator Prefix

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three ways to answer range questions

The task is to answer many range questions on one fixed array. Three forms exist as code in this repository. I did not time them. The costs below come from the loops.

![Diagram: Range Sum Versus Indicator Prefix](../diagrams/range-sum-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Many range questions, one array"] --> B
 B["Loop per query: O of n each"] --> C
 C["Prefix of values: O of 1 per query"] --> D
 D["Prefix of flags: counts in O of 1"]
```

</details>

[Editable diagram](../diagrams/range-sum-methods.mmd).

## The forms side by side

| form | time for q queries | extra space | where it lives |
| --- | --- | --- | --- |
| loop per query | O(n q) | O(1) | `RangeSumOracle` |
| prefix of the values | O(n + q) | O(n) | `RangeSum.build` and `inclusive` |
| prefix of 0 and 1 flags | O(n + q) | O(n) | `RangeSum.countFlags` |

The loop per query is the easiest to get right and is the oracle in the tests. With 100000 values and 100000 queries it does up to 10 billion steps in the worst case, which is the reason the other two exist.

The prefix of the values answers a sum. The prefix of flags answers a count. They are the same array code. The only difference is what number each position is turned into before the cells are built: its value, or a 1 for a position with the property and a 0 for the rest.

## What each practice problem uses

Problem 1588 sums windows of odd length. `OddLengthTotal` builds the prefix of the values and reads two cells per window. That is O(n squared) windows for `n` values, which is fine for the official limit of 100 values. The follow-up asks for O(n), and `RangeSum.sumOddLengthLinear` does that with the counting formula from the [proof page](../explanations/range-sum-proof.md) instead of the cells.

Problem 2559 counts words that start and end with a vowel in many ranges. `VowelStringRanges` makes a flag per word and builds the prefix counts.

Problem 3152 asks whether a range has any adjacent pair with the same parity. `SpecialArrayQueries` makes a flag per adjacent pair and builds the prefix counts. The query is special when the count of flags in its pairs is 0.

## When to pick which

- If every question is a sum or count on a range of a fixed array, build the cells.
- If a question is about a property, first write the property as a 0 or 1 per position.
- If there are only a few queries on a short array, a loop is fine and is easier to read.
- If a closed form exists, as in problem 1588, the formula can beat the cells, but it needs a proof, and the oracle test is what makes it safe to use.
- If the array changes between queries, none of these is right, and a later chapter handles that case.

## Memory and size

For `n = 100000` the cells of `long` hold 100001 values, about 800 KB. The flag counts of `int` hold the same number of cells in about 400 KB. Both are small.

## A test that ties them together

One test in `RangeSumTest` runs `inclusive` against the oracle on every range of 2000 random arrays. Two tests in `RangeSumPracticeTest` run the vowel and the special queries against the oracle and the standalone classes on 1500 random cases each. So the cells, the flags and the plain loop agree on the same inputs, and no form is trusted because another form says so.
