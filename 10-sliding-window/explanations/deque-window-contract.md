# Deque Window Contract

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Inputs

`MonotonicWindowMax.maxima(nums, k)` needs a non-null `int[]` and `1 <= k <= nums.length`. A null array throws `NullPointerException`. A bad `k` throws `IllegalArgumentException`, including the empty array, because no `k` fits it. The brute force reference has the same checks, so a failing comparison is never a different rule.

The official 239 statement has `nums.length` up to 100000, values from -10000 to 10000 and `1 <= k <= nums.length`. The core class accepts any `int` value, including `Integer.MIN_VALUE` and `MAX_VALUE`, because it only compares them and never subtracts.

![Diagram: Deque Window Contract](../diagrams/deque-window-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check input"] --> B
 B["Null array: NullPointerException"] --> C
 C["k outside 1 to n: IllegalArgumentException"] --> D
 D["Valid: fresh output of n minus k plus 1"] --> E
 E["Cap limits kept steps, never the scan"]
```

</details>

[Editable diagram](../diagrams/deque-window-contract.mmd).

## Output ownership

`maxima` returns a fresh array of length `n - k + 1`. Changing it cannot change the input, and changing the input later cannot change it. The input is read only. `Trace` copies the array on construction and on every read of `maxima()`, and its step list is immutable. A test changes a returned array and a returned list and checks the trace stays intact.

## Trace and cap

`trace(nums, k, cap)` keeps at most `cap` finished-window steps. Each step records the first index of the window, the winning index and value, how many tail entries were popped since the previous finished window, how many were expired, and a copy of the deque indices. A cap of zero keeps no steps. A cap never stops the scan, so the maxima and the two totals describe the whole input. Memory for steps is O(cap times k). That is why the cap exists.

The pops before the first full window are counted into the first recorded step, so the per-step numbers add up to the totals when the cap keeps everything. That detail is easy to get wrong in a hand ledger, so the worked example shows it.

## Ties

Equal values stay in the deque. The winner index is the earliest maximum. For `5 5 5 2` with `k = 3` the first window winner is index 0 and the deque is `0 1 2`. The next window expires 0, so the winner becomes index 1. The value is 5 both times, only the index differs.

## Contract limits that are not guarantees

The step constructor checks shape, not truth. It confirms the front of the deque equals the winner index, but it cannot tell whether the array actually produced it. Treat hand-built steps as data, not proof. The class also does not promise a particular memory layout. Live space is O(k) now, but the contract only promises the answers and the totals.

## Why k outside the range throws

For `k = 0` every window is empty and has no maximum. For `k > n` there is no complete window. The official problem excludes both. Silently returning `{}` would turn a caller mistake into a normal-looking result. Jump Game VI is different: there `k` can exceed the length, because it bounds how far a jump can go and not the size of a window, and its native handles that with expiry by distance.

## A short list of cases

A null array throws `NullPointerException`. A `k` of 0 or less throws `IllegalArgumentException`. A `k` larger than the length throws `IllegalArgumentException`, and so does any `k` with an empty array. A negative cap on the trace throws `IllegalArgumentException`. With `k = 1` the output is a copy of the input. With `k` equal to the length the output has one value, the maximum of everything. These cases are tested.

## What the caller must do

The class does not clamp `k`. A caller that gets `k` from the outside should check it against the length first, or catch the exception, instead of assuming a sensible answer. The class also does not look at overflow, because it never adds or subtracts values. If a later lesson sums values in a window, that code owns the overflow rule, not this one.

## Memory in plain terms

The live deque is a ring of `k` integers. The output is `n - k + 1` integers. A trace with a cap of `c` adds at most `c` steps, and each step copies a deque of at most `k` indices. So the trace is the only part that can grow past the output, and the cap exists for that reason. Asking for a trace of a million windows with `k` in the thousands would be a large allocation, which is why the default calls use a cap of zero.

## Step and trace records

A `Step` rejects a negative start, a winner before the window start, an empty deque, a front that is not the winner, and negative counts. It cannot prove the numbers came from a real run. A `Trace` rejects a step list longer than the output. The same warning applies: shape checks are not provenance.
