# Subarray Sum Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `SubarraySumCounts` has these entry points. `countWithSum` returns the number of non-empty runs whose sum is a `long` target, as a `long`. `oddSumSubarrays` returns the number of runs with an odd sum modulo 1,000,000,007. `maxNonOverlapping` returns the largest number of non-empty runs with the target sum that do not overlap. `minTwoLengths` returns the smallest total length of two runs with the target sum that do not overlap, or -1. The class `SubarraySumOracle` recomputes each answer by adding every window again, by a dynamic program or by trying every pair of runs, and it is the reference in the tests.

![Diagram: Subarray Sum Contract](../diagrams/subarray-sum-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the array is not null"] --> B
 B["Seed the map with the empty prefix"] --> C
 C["Walk: look up, then record"] --> D
 D["Return a count or a length"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-contract.mmd).

## Inputs

- A null array throws `NullPointerException` in every method of the class.
- An empty array is accepted. There is no non-empty run, so `countWithSum`, `oddSumSubarrays` and `maxNonOverlapping` return 0, and `minTwoLengths` returns -1.
- Values may be negative or zero, and the target may be negative, zero or positive. The official problems add their own limits, such as values from 1 to 100 in problem 1524.
- The two runs of `minTwoLengths` must not share a position, and each must be non-empty.

## Outputs

- `countWithSum` is never negative and is at most `n * (n + 1) / 2`.
- `oddSumSubarrays` is in `0` to 1,000,000,006.
- `maxNonOverlapping` is at most `n`, and it is 3 for `0 0 0` with the target 0, since each single zero is a run.
- `minTwoLengths` is at least 2 when it is not -1, since each run has at least one value.

## What stays untouched

The input arrays are never changed. A test compares an array before and after the calls.

## Sums and overflow

Prefixes are `long`. A test uses three values of `Integer.MAX_VALUE` and checks the counts for the targets twice and three times that value, which pass the `int` range.

## The standalone classes

`OddSumSubarrays.numOfSubarrays`, `NonOverlappingSums.maxNonOverlapping` and `TwoTargetWindows.minSumOfLengths` follow the official signatures with `int` targets. They keep the same walks as the main class. The target of the standalone classes is an `int` as the official problems say, and the prefixes inside them are `long`.

## What the contract does not cover

The classes do not support updates to the array. They do not count runs whose sum lies in a range, and they do not handle sums modulo a number other than the one in problem 1524. A map has no worst-case guarantee on its lookups, and the contract only promises the answers, not a time bound.
