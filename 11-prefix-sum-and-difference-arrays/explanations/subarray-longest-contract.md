# Longest Subarray Sum Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `LongestSubarraySum` has these entry points. `longestWithSum` returns the length of the longest non-empty run whose sum is a `long` target, or 0 when there is none. `answerLimitedSumQueries` returns, for each query, the largest number of values of `nums` whose sum is at most the query. `longestWellPerforming` returns the length of the longest interval where more-than-8-hour days are strictly more than the rest, or 0. `countMedianK` returns the number of non-empty runs whose left-middle median is `k`, or 0 when `k` is absent. The class `LongestSubarrayOracle` recomputes each answer by looking at every window or every subset, and it is the reference in the tests.

![Diagram: Longest Subarray Sum Contract](../diagrams/subarray-longest-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the array is not null"] --> B
 B["Seed the map with the empty prefix"] --> C
 C["Walk: look up earliest, keep the best"] --> D
 D["Record new prefixes only, return a length"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-contract.mmd).

## Inputs

- A null array throws `NullPointerException` in every method of the class, and so does a null query array.
- An empty array is accepted. `longestWithSum` and `longestWellPerforming` return 0, `answerLimitedSumQueries` returns 0 for every query, and `countMedianK` returns 0.
- Values of `longestWithSum` may be negative or zero, and the target may be negative, zero or positive. The official problems add their own limits, such as hours from 0 to 16 in problem 1124.
- `countMedianK` assumes the values are distinct, as the official problem says. With repeated values the median rule does not hold, and the answer is not promised.

## Outputs

- `longestWithSum` is between 0 and `n`. A single value equal to the target gives 1.
- `answerLimitedSumQueries` gives values between 0 and `n`, one per query, in the order of the queries.
- `longestWellPerforming` is between 0 and `n`, and it is 0 when no day is tiring.
- `countMedianK` is between 0 and `n * (n + 1) / 2`, and it is 1 for a single value equal to `k`.

## What stays untouched

The input arrays are never changed; `answerLimitedSumQueries` sorts a copy. A test compares arrays before and after the calls.

## Sums and overflow

Prefixes are `long`. A test uses values of `Integer.MAX_VALUE` and targets of two and three times that value, which pass the `int` range.

## The standalone classes

`LimitedSumQueries.answerQueries`, `WellPerformingIntervals.longestWPI` and `MedianKSubarrays.countSubarrays` follow the official signatures. They keep the same walks as the main class.

## What the contract does not cover

The classes do not support updates to the array. `longestWithSum` does not return the run itself, only its length. `countMedianK` does not handle repeated values. `answerLimitedSumQueries` assumes non-negative values, as the official problem says; with negative values the sorted prefix sums stop being the right tool. A map has no worst-case lookup bound, and the contract promises the answers, not a time bound.
