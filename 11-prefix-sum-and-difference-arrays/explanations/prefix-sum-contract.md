# Prefix Sum Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `PrefixSum` has these entry points. `build` takes an `int` array and returns the `long` array of sums with one extra cell. `trace` returns the same cells together with the smallest and the largest cell. `rangeSum` takes a built array and a half-open range and returns the difference of two cells. `minStartValue`, `waysToSplit` and `maxTwoNonOverlapping` answer the three practice questions. The class `PrefixSumOracle` computes each answer with plain loops and is the reference in the tests.

![Diagram: Prefix Sum Contract](../diagrams/prefix-sum-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the array is not null"] --> B
 B["Check the range or lengths are valid"] --> C
 C["Build long sums in one pass"] --> D
 D["Answer by subtraction or by a running scan"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-contract.mmd).

## Inputs

- A null array passed to `build`, `trace` or `rangeSum` throws `NullPointerException`.
- `rangeSum` throws `IllegalArgumentException` when `from < 0`, when `to < from`, or when `to` is past the last cell. A built array for `n` values has cells 0 to `n`, so the largest allowed `to` is `n`.
- `waysToSplit` throws `IllegalArgumentException` for fewer than two values, since a cut needs a non-empty part on each side.
- `maxTwoNonOverlapping` throws `IllegalArgumentException` when a length is below 1, when the two lengths add up to more than the array length, or when any value is negative. The method starts its best-so-far at 0, which is only the right start for non-negative values, so it refuses negative values.
- `minStartValue` accepts an empty array, and the answer is then 1.

## Outputs

- `build` returns a new array of length `n + 1`, and `pre[0]` is 0. An empty input gives the one-cell array `0`.
- `trace` returns an immutable record. The record copies the array when it is made and when `prefix()` is read, so changing the returned array does not change the record. The smallest and largest cells count the cell 0, so for an array of positive values the smallest is 0.
- `rangeSum(pre, from, to)` returns `pre[to] - pre[from]`, and 0 when `from == to`.
- `minStartValue` returns `max(1, 1 - min(pre))` as an `int`. The method casts, so it is meant for inputs where that value fits in an `int`, such as the official limits of at most 100 values with each at most 100 in size.
- `waysToSplit` counts the cuts before positions 1 to `n - 1` whose left sum is at least the right sum.
- `maxTwoNonOverlapping` returns the largest sum of two non-overlapping subarrays of the two given lengths, in either order. It tries the first length before the second and the second before the first, and takes the larger.

## What stays untouched

The input array is never changed by `PrefixSum`, and a test compares the array before and after every entry point. The record never exposes its own array.

## Sums and overflow

All sums are `long`. The one `int` cast is in the final answers of `minStartValue` and `maxTwoNonOverlapping`. The test over 100000 values of 100000 checks the build and the split count for `long` totals.

## What the contract does not cover

The class does not support updates. It does not support two-dimensional arrays or difference arrays, which belong to later rows of this chapter. It does not check that the difference of two cells stays inside the `long` range, because a sum of `int` values cannot reach it for any array that fits in memory.
