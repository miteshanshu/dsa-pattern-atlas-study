# Minimum Window Contract

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Inputs

`MonotonicWindowMin.minima(nums, k)` takes an `int[]` and a window length. A null array throws `NullPointerException`. A `k` below 1 or above `nums.length` throws `IllegalArgumentException`. Values may be any `int`, negative included, and nothing is added or subtracted, so there is no overflow in the core class.

![Diagram: Minimum Window Contract](../diagrams/min-window-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Null array or k outside 1..n: throw"] --> B
 B["Scan once with a ring of size k"] --> C
 C["Return n minus k plus 1 minima"] --> D
 D["Input array is never changed"]
```

</details>

[Editable diagram](../diagrams/min-window-contract.mmd).

## Output ownership

The result is a fresh array of length `n - k + 1`. The trace record clones it on the way in and on the way out, so a caller cannot reach into a stored trace and change it.

## Trace and cap

`trace(nums, k, cap)` keeps at most `cap` step records, taken from the first windows. The cap never limits the scan: the minima array and the totals always cover every window. A negative cap throws. Each `Step` stores the first index of its window, the winner index and value, how many entries were popped and expired since the previous window, and a copy of the deque indices.

## Ties

Only strictly larger tail values are popped, so equal values stay and the front is the earliest minimum. For `5 5 5 9` with `k = 3` the first winner is index 0 and the second window's winner is index 1.

## Contract limits that are not guarantees

The class does not promise anything about ties in the answer values, since equal values give the same numbers. It does not accept `k` larger than the array. It is not thread safe for shared mutable input, because the caller owns the array.

## Why k outside the range throws

An empty answer for `k = 0` or `k > n` would look like a valid result and hide a caller bug. A thrown error shows up in a test run immediately.

## A short list of cases

- `1 3 -1 -3 5 3 6 7`, `k = 3`: `-1 -3 -3 -3 3 3`.
- `4 1 3`, `k = 1`: `4 1 3`.
- `4 1 3`, `k = 3`: `1`.
- `2 2 1 2 2`, `k = 2`: `2 1 1 2`.
- `-3 -5 -1 -1 -7`, `k = 2`: `-5 -5 -1 -7`.

## What the caller must do

Pass a window length that fits the array and keep the array unchanged while the call runs. Check the length of the result against `n - k + 1` when wiring it into other code.

## Memory in plain terms

The ring holds at most `k` indices. The output holds `n - k + 1` values. A trace with a cap holds at most `cap` steps, each with at most `k` indices.

## The practice classes

`ContinuousSubarraysWindow`, `RobotBudgetWindow` and `PointEquationWindow` are standalone classes with the official signatures. They use plain index arrays instead of a ring, because their windows do not have a fixed size. They are not wrapped in the trace contract.
