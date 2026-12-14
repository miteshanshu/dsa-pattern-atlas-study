# At Most K Odd Proof

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The invariant

Let `odds(s, r)` be the number of odd values in `nums[s..r]`. After the loop finishes index `r`, the variable `left` is the smallest start `s` in `[0, r + 1]` with `odds(s, r) <= k`, where `s = r + 1` stands for the empty window. The variable `odds` holds `odds(left, r)`. Claim: the loop adds exactly the number of valid subarrays that end at `r`.

![Diagram: At Most K Odd Proof](../diagrams/at-most-odd-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before r: left is the smallest valid start"] --> B
 B["Add r: odds can rise by one"] --> C
 C["Shrink until odds is at most k"] --> D
 D["Valid starts are left up to r"] --> E
 E["Added amount is r minus left plus one"]
```

</details>

[Editable diagram](../diagrams/at-most-odd-invariant.mmd).

## Monotone starts

Fix `r`. If `s <= t <= r + 1`, then `nums[t..r]` is a part of `nums[s..r]`, so `odds(t, r) <= odds(s, r)`. So if start `s` is valid, every start between `s` and `r + 1` is valid. The valid starts for `r` are therefore one unbroken run from the smallest valid start up to `r`, and the run has `r - left + 1` members. The empty window has zero members, which is why the formula still holds at `left = r + 1`.

## Maintenance

Assume the invariant held after `r - 1`, with start `L` and `odds(L, r - 1)`. Index `r` arrives and `odds(L, r)` is that count plus one if `nums[r]` is odd.

The smallest valid start for `r` is not smaller than `L`. For any start `s < L`, `odds(s, r) >= odds(s, r - 1) > k`, because `s` was invalid for `r - 1`. So no start below `L` becomes valid by adding `r`.

If `odds(L, r) <= k`, then `L` is valid and nothing smaller is, so `left = L` is right. Otherwise the loop removes `nums[L]`, which lowers the count by one if it is odd, and checks `L + 1`. The loop stops at the first start that is valid. It must stop, because the empty window at `r + 1` has no odd values and `k >= 0`. So `left` is the smallest valid start, and `odds` equals `odds(left, r)` since every removal updated it.

## Why the first right end works

Before any element is read, `left = 0` and `odds = 0`. For `r = 0` the argument above applies with `L = 0`. The window has one element, so the added amount is 1 when that element is even or when `k >= 1`, and 0 when it is odd and `k = 0`.

## Counting work

Each pass of the shrink loop moves `left` forward by one. `left` never exceeds `n`, so all shrinks together are at most `n`. The outer loop runs `n` times. The whole scan is at most `2n` steps, which is O(n), and the added amounts sum to the answer. The number of shrinks equals the final value of `left`.

On the sample `1 1 2 1 1` with `k = 2`, the loop shrinks 2 times and the final window starts at index 2. The added amounts are 1, 2, 3, 3, 3.

## Why the subtraction gives exactly k

Let `A(k)` be the set of subarrays with at most `k` odd values. For `k >= 1`, `A(k - 1)` is contained in `A(k)`, and the difference is the set with exactly `k` odd values. So `|A(k)| - |A(k - 1)|` is the exact count, and for `k = 0` the exact count is `|A(0)|`. On `1 1 2 1 1` this gives `12 - 7 = 5` for `k = 2` and `7 - 1 = 6` for `k = 1`.

## What fails when the rule is not monotone

The proof needs `odds(t, r) <= odds(s, r)` for `s <= t`. A sum over values that can be negative does not have it. Take `3 -4 5`, a limit of 4, and `r = 2`. Start 0 has sum 4 and is valid. Start 1 has sum 1 and is valid. Start 2 has sum 5 and is invalid. So a valid start is followed by an invalid start, and the valid starts do not form a run that reaches `r`. A scan that assumes such a run would count the wrong set.

## Two checks that catch most mistakes

After every right end, `odds` is at most `k` and equals the number of odd values in `[left, right]`. And the added amount equals `right - left + 1`, which is never negative. The trace record rejects a step whose added amount differs from that formula, and the tests exercise it.
