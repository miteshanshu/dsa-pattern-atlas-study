# At Most Difference Contract

[Sliding Window](../README.md) | [Repository root](../../README.md)

## What the class promises

`AtMostDifferenceWindow.countAtMost(nums, budget)` returns the number of non-empty subarrays of `nums` whose sum is at most `budget`. `countExactly(nums, target)` returns the number whose sum is exactly `target`. Both return a `long`. `trace(nums, budget, cap)` runs the same scan and also returns the first `cap` right-end records.

![Diagram: At Most Difference Contract](../diagrams/at-most-difference-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check nums is not null"] --> B
 B["Check no value is negative"] --> C
 C["Scan every right end once"] --> D
 D["Return a long total"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-contract.mmd).

## Inputs

- A null array throws `NullPointerException`.
- A negative value in the array throws `IllegalArgumentException`. The window needs every value to be zero or more.
- A negative budget or target is allowed and counts nothing, because no subarray of non-negative values has a negative sum. This is different from the previous lesson, where a negative budget threw.
- An empty array is allowed and gives 0.
- A budget of 0 is allowed and counts the subarrays made only of zeros.
- A budget at least as large as the total of the array gives every subarray, `n(n+1)/2`.
- The array is never changed.

## Counting

Subarrays are counted by position, not by content. In `0 0` with budget 0 the answer is 3: `[0]` at index 0, `[0]` at index 1 and `[0, 0]`. The empty subarray is never counted. The window sum and the total are `long` values, so a sum of several values near the `int` limit does not overflow. The total for 100000 zeros is 5,000,050,000, which does not fit an `int`.

## The exact count

`countExactly` computes `countAtMost(target)` minus `countAtMost(target - 1)`. For a negative target it returns 0 at once. For target 0 the second call has budget -1 and returns 0. It scans the array twice, so it is still O(n) time.

## Trace and cap

`trace(nums, budget, cap)` keeps at most `cap` step records, taken from the first right ends. The cap never limits the scan: the total and the shrink count always cover the whole array. A negative cap throws. A cap of zero keeps no steps. Each `Step` stores the right index, the left index after shrinking, the window sum, the amount added and the running total. The constructor rejects a step whose added amount differs from `right - left + 1`.

The record copies its step list on the way in, so a caller cannot change a stored trace.

## The two oracles in the class

`bruteAtMost` and `bruteExactly` check every start and end and are the oracles in the tests. `countExactlyByPrefix` counts with a map of prefix sums and also accepts negative values, so it answers a case the window refuses. It is there to cross-check the window on non-negative input and to show the limit.

## Contract limits that are not guarantees

The class makes no promise about arrays that another thread changes during the call. It does not count subarrays by content, so it does not remove duplicates. It does not handle a rule other than the sum.

## A short list of cases

- `1 0 1 0 1`, target 2: 4. Budget 2 gives 14, budget 1 gives 10, budget 0 gives 2.
- `0 0 0 0 0`, target 0: 15.
- `1 1 1`, budget 0: 0.
- `2 0 3 1`, target 3: 2.
- Any array, target -1: 0.
- An empty array: 0.

## What the caller must do

Keep the values non-negative and the array unchanged while the call runs. Keep the result in a `long`. If the answer is going into a smaller type, check the size first.

## The practice classes

`VowelSubstringsWindow`, `BoundedMaximumWindow` and `VowelConsonantWindow` are standalone classes whose method names follow the problem titles. They were not run against an online judge. They do not use the trace record or the core class. Each one builds its own count as a difference of two window counts, in the form that its rule needs.
