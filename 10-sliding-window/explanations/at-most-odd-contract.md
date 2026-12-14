# At Most K Odd Contract

[Sliding Window](../README.md) | [Repository root](../../README.md)

## What the class promises

`AtMostOddWindow.countAtMost(nums, k)` returns the number of non-empty subarrays of `nums` that hold at most `k` odd values. `countExactly(nums, k)` returns the number that hold exactly `k`. Both return a `long`. `trace(nums, k, cap)` runs the same scan and also returns the first `cap` right-end records.

![Diagram: At Most K Odd Contract](../diagrams/at-most-odd-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check nums is not null"] --> B
 B["Check k is not negative"] --> C
 C["Scan every right end once"] --> D
 D["Return a long total"]
```

</details>

[Editable diagram](../diagrams/at-most-odd-contract.mmd).

## Inputs

- A null array throws `NullPointerException`.
- A negative `k` throws `IllegalArgumentException`. A budget below zero has no meaning for a count.
- An empty array is allowed and gives 0.
- `k = 0` is allowed and counts the subarrays made only of even values.
- A `k` larger than the number of odd values is allowed and gives every subarray, `n(n+1)/2`.
- Values may be negative or zero. Zero is even. A negative odd value such as -3 is odd, because the class tests the lowest bit.
- The array is never changed.

## Counting

Subarrays are counted by position, not by content. In `2 2` with `k = 0` the answer is 3: `[2]` at index 0, `[2]` at index 1 and `[2, 2]`. The empty subarray is never counted. The total is a `long`, because 100000 even values give 5,000,050,000 subarrays, which does not fit an `int`.

## The exact count

`countExactly` computes `countAtMost(k)` minus `countAtMost(k - 1)` and uses 0 for the second term when `k = 0`. It scans the array twice, so it is still O(n) time. For `k = 0` it scans once.

## Trace and cap

`trace(nums, k, cap)` keeps at most `cap` step records, taken from the first right ends. The cap never limits the scan: the total and the shrink count always cover the whole array. A negative cap throws. A cap of zero keeps no steps. Each `Step` stores the right index, the left index after shrinking, the odd count in the window, the amount added and the running total. The constructor rejects a step whose added amount differs from `right - left + 1`.

The record copies its step list on the way in, so a caller cannot change a stored trace.

## Contract limits that are not guarantees

The class makes no promise about arrays that another thread changes during the call. It does not count subarrays by content, so it does not remove duplicates. It does not handle a rule other than the parity of a value.

## A short list of cases

- `1 1 2 1 1`, `k = 2`: 12. With `k = 1`: 7. With `k = 0`: 1.
- `2 4 6`, `k = 0`: 6.
- `3 2 4`, `k = 0`: 3. The first right end adds nothing.
- `1 3 5`, `k = 5`: 6.
- `-3 -2 4 -1`, `k = 1`: 9.
- An empty array: 0.

## What the caller must do

Pass a non-negative `k` and keep the array unchanged while the call runs. Keep the result in a `long`. If the answer is going into a smaller type, check the size first.

## Memory in plain terms

The scan holds a few counters. A trace with a cap holds at most `cap` small records. Nothing in the scan depends on the size of `k`.

## The practice classes

`KConstraintWindow`, `CompleteSubarraysWindow` and `GoodSubarraysWindow` are standalone classes with the official method shapes. They do not use the trace record. The first uses the same shrink-while-invalid loop with a rule built from two counts. The other two use a shrink-while-valid loop that adds the number of right ends that can still extend the window.
