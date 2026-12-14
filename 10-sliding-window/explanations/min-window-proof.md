# Minimum Window Proof

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The invariant

After processing index `i`, the deque holds indices `q1 < q2 < ... < qm`, all in the range `[i - k + 1, i]` (or `[0, i]` before the first full window), and `nums[q1] <= nums[q2] <= ... <= nums[qm]`. The last index is always `i`. Claim: `q1` is a position of the smallest value in that range.

![Diagram: Minimum Window Proof](../diagrams/min-window-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before i: indices in window, values non-decreasing"] --> B
 B["Expire front only if it equals i minus k"] --> C
 C["Pop strictly larger tail values"] --> D
 D["Append i as last index"] --> E
 E["Same invariant holds; front is a window minimum"]
```

</details>

[Editable diagram](../diagrams/min-window-invariant.mmd).

## Maintenance

Assume the invariant held after `i - 1`. Now index `i` arrives.

Expiry removes `q1` only if `q1 = i - k`. All other indices are larger, so they are still inside `[i - k + 1, i]`. The range invariant holds.

Popping removes tail entries with value greater than `nums[i]`. Because values never decrease from front to back, the removed entries are a suffix. After removal, the new tail has value at most `nums[i]` (or the deque is empty), so appending `i` keeps the order non-decreasing. The last index is `i`.

## Why the front is a minimum

Let `p` be any position in the window `[i - k + 1, i]`. Either `p` is in the deque, or it was popped by a later index `r` with `p < r <= i` and `nums[p] > nums[r]`. Follow `r`: it is in the deque, or popped by a later one with a smaller value. The chain ends because indices increase and stop at `i`, which is never popped before it is appended. So some deque entry has value at most `nums[p]`. The front has the smallest value among deque entries, so it is at most `nums[p]` for every `p`. It is a real position in the window, so it is the minimum.

A popped position can leave the window earlier than its popper, never later, since the popper has a bigger index. If the popper were older than the popped one the argument would break.

## What the equal-value rule changes

The pop condition is strict. If `nums[back] == nums[i]` the back stays. The front is then the earliest index among equal minima in the window, because an earlier equal minimum is never popped by a later equal value. Popping on `>=` would make the front the latest. The proof only needs a value at most `nums[p]`, so it works for either rule.

## Counting work

Charge each pop and each expiry to the index it removes. An index is appended once and leaves at most once. So pops plus expiries are at most `n`, and each step does one expiry check, one append and one lookup. Total time is O(n). One step can pop `k - 1` entries, and that is paid for by earlier appends. The deque never holds more than `k` indices.

On the sample `1 3 -1 -3 5 3 6 7` with `k = 3`, the run has 4 pops and 1 expiry, and the final deque holds 3 indices: 8 = 4 + 1 + 3.

## Strict against non-strict, concretely

On `2 2 1 2 2` with `k = 2`, popping on strictly larger values gives winner indices 0, 2, 2 and 3 and answers `2 1 1 2`. The test suite compares answers with a brute force on every array up to length 7 over the values -1 to 2, and pins the earliest-minimum rule.

## What the deque shape tells you

A deque of length `k` means the whole window is non-decreasing. A deque of length one means the newest value is the window minimum. A deque longer than `k`, or one not ordered by index, is a bug.

## Two checks that catch most mistakes

After every step, every stored index is at least `i - k + 1`. And the stored values never fall. The trace snapshots in the tests exercise both.
