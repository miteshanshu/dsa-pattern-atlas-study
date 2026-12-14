# Sliding Median Contract

[Sliding Window](../README.md) | [Repository root](../../README.md)

## What the classes promise

`TwoHeapsLazyMedian.medians(nums, k)` and `OrderedMultisetMedian.medians(nums, k)` return a `double[]` of length `nums.length - k + 1`. Entry `i` is the median of `nums[i..i + k - 1]`. Each class also has `trace(nums, k)`, which returns the same medians in a list and counters for the work done. `SlidingMedianOracle.medians` sorts every window and is the reference in the tests.

![Diagram: Sliding Median Contract](../diagrams/sliding-median-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check nums is not null"] --> B
 B["Check k is between 1 and n"] --> C
 C["Slide once: add, remove, balance"] --> D
 D["Return one double per window"]
```

</details>

[Editable diagram](../diagrams/sliding-median-contract.mmd).

## Inputs

- A null array throws `NullPointerException`.
- A `k` below 1 or above `nums.length` throws `IllegalArgumentException`. An empty array has no valid `k`, so it throws too.
- Values may be negative, zero or any `int`, including `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.
- `k = 1` returns the array itself as doubles. `k = nums.length` returns one median.
- The array is never changed.

## The median

For an odd `k` the median is the middle value of the sorted window. For an even `k` it is the mean of the two middle values. The two values are added as `long` and then divided by 2.0, so the sum cannot overflow and the result is exact, because a sum of two `int` values fits well inside the 53 bits of a `double`. For `Integer.MAX_VALUE` and `Integer.MIN_VALUE` the median is -0.5.

## Duplicates

Equal values are separate elements. In the window `2 2 2 2` with `k = 4` the median is 2.0. Copies of the same value may sit in both halves at the edge. The two halves are always split by count, so every copy has a clear place.

## The trace counters

For the heap class the trace holds the medians, the number of stale entries discarded, the number of values moved across the edge, and the largest number of entries held in both heaps at once, stale ones included. For the ordered-set class it holds the medians, the moves, and the largest number of distinct keys held in both maps. A `Trace` copies its list on the way in, so a caller cannot change it. The constructors reject negative counters.

## What the counters are for

They make the cost visible. On `1 3 -1 -3 5 3 6 7` with `k = 3` the heap class discards 4 entries, moves 4 values and holds at most 5 entries, although a window has only 3 values. The ordered-set class moves 4 values and holds at most 4 distinct keys. The counters never feed back into the result.

## Contract limits that are not guarantees

The classes make no promise about arrays that another thread changes during the call. They do not return a median for a window that has fewer than `k` values, so there is no partial window at the end. They answer a whole array in one call and do not keep a stream open. The median of a window of floating-point numbers is not covered.

## A short list of cases

- `1 3 -1 -3 5 3 6 7`, `k = 3`: 1, -1, -1, 3, 5, 6.
- `1 2 3 4 2 3 1 4 2`, `k = 3`: 2, 3, 3, 3, 2, 3, 2.
- `1 4 2 3`, `k = 2`: 2.5, 3.0, 2.5.
- `5 -2 5`, `k = 1`: 5, -2, 5.
- `Integer.MAX_VALUE Integer.MAX_VALUE`, `k = 2`: 2147483647.0.

## What the caller must do

Pass a window size in range and keep the array unchanged while the call runs. Compare the results with a tolerance if they will be compared with computed values, as the official page does.

## The practice classes

`XSumWindow`, `XSumLargeWindow` and `MKAverageWindow` are standalone classes whose method names follow the problem titles. They were not run against an online judge. They do not use the trace records or the classes above. `XSumWindow` recounts each window. `XSumLargeWindow` and `MKAverageWindow` keep ordered sets, as the second technique of this row does.
