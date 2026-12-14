# Deque Window Proof

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The invariant

After processing index `i`, the deque holds indices `q1 < q2 < ... < qm`, all in the range `[i - k + 1, i]` (or `[0, i]` before the first full window), and `nums[q1] >= nums[q2] >= ... >= nums[qm]`. The last index is always `i`. Claim: `q1` is a position of the largest value in that range.

![Diagram: Deque Window Proof](../diagrams/deque-window-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before i: indices in window, values non-increasing"] --> B
 B["Expire front only if it equals i minus k"] --> C
 C["Pop strictly smaller tail values"] --> D
 D["Append i as last index"] --> E
 E["Same invariant holds; front is a window maximum"]
```

</details>

[Editable diagram](../diagrams/deque-window-invariant.mmd).

## Maintenance

Assume the invariant held after `i - 1`. Now index `i` arrives.

Expiry removes `q1` only if `q1 = i - k`. All other indices are larger, so they are still inside `[i - k + 1, i]`. The range invariant holds.

Popping removes tail entries with value less than `nums[i]`. Because values never increase from front to back, the removed entries are a suffix. After removal, the new tail has value at least `nums[i]` (or the deque is empty), so appending `i` keeps the order non-increasing. The last index is `i`. The order and range invariants hold.

## Why the front is a maximum

Let `p` be any position in the window `[i - k + 1, i]`. Either `p` is in the deque, or it was popped by a later index `r` with `p < r <= i` and `nums[p] < nums[r]`. In the second case follow `r`: it is in the deque, or popped by a later one with a larger value. The chain ends because indices increase and stop at `i`, which is never popped before it is appended. So there is a deque entry with value at least `nums[p]`. The front has the largest value among deque entries, so it is at least `nums[p]` for every `p`. It is also a real position in the window, so it is the maximum.

A popped position can leave the window earlier than its popper, never later. The popper has a bigger index, so it stays in every window that holds the popped one and reaches it. That is the part people skip. If the popper were older than the popped one, the argument would break.

## What the equal-value rule changes

The pop condition is strict. If `nums[back] == nums[i]` the back stays. The deque is non-increasing, and the front is the earliest index among equal maxima in the window, because an earlier equal maximum is never popped by a later equal value. If I popped on `<=`, the front would be the latest. The proof above works either way, since it only needs value at least `nums[p]`.

## Counting work

Charge each pop to the index it removes and each expiry to the index it removes. An index is appended once. It can leave at most once. So pops plus expiries are at most `n`, and every step does one expiry check, one append and one answer lookup. Total time is O(n). One step can pop `k - 1` entries, and that is fine because it pays for earlier appends. The deque never holds more than `k` indices, which is the live space bound.

On the sample `1 3 -1 -3 5 3 6 7` with `k = 3` the trace totals are 6 pops and 1 expiry for the 8 indices, so 7 removals out of at most 8. The test suite compares the answers with a brute force over every array up to length 7 with values `-1..2`.

## What the proof does not cover

It does not say anything about the order of equal values beyond the rule above. It does not cover `k` larger than the array, which the contract rejects. It also does not extend to minimum. The mirror pops the other direction and is its own row, 10.16 in the PDF, so I leave it for that lesson.

## A tighter count with two extreme arrays

Every index is appended once and then leaves by pop, by expiry, or stays in the final deque. So `n = pops + expiries + final size`. For falling values `5 4 3 2 1` with `k = 3` the run has 0 pops, 2 expiries and a final deque of 3, which adds up to 5. For rising values `1 2 3 4 5` it has 4 pops, 0 expiries and a final deque of 1, again 5. The first array keeps the deque as long as it can get. The second never lets it exceed one. Neither case breaks the linear bound, and the identity gives a quick check on a hand trace.

## Strict against non-strict, concretely

On `2 2 1 2 2` with `k = 2`, popping on strictly smaller values gives winner indices 0, 1, 3 and 3. Popping on smaller-or-equal gives 1, 1, 3 and 4. Both give the values `2 2 2 2`. The proof above only needs the front to hold a value at least as large as every position in the window, and both rules give that. What changes is the answer to "which index won". If a caller needs the earliest maximum, the strict rule is the one that guarantees it, and the tests pin that rule.

## What the invariant says about the deque shape

Because values never increase from front to back, a long deque means the recent values fell or stayed level. A deque of length `k` means the whole window is non-increasing. A deque of length one means the newest value is the window maximum. Reading the shape this way helps when a trace looks odd: a deque that is longer than `k` is a bug, and one that is not ordered by index is a bug.

## Two checks that catch most mistakes

Check one: after every step, every stored index is at least `i - k + 1`. Check two: the stored values never rise. The tests exercise both through the trace snapshots and compare every answer with a brute force over each array up to length 7 on a small value range, which covers all the tie shapes at that size.
