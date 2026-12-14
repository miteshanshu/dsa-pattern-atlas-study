# At Most Difference Proof

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The invariant

Let `sum(s, r)` be the sum of `nums[s..r]`, with every value zero or more. After the loop finishes index `r`, the variable `left` is the smallest start `s` in `[0, r + 1]` with `sum(s, r) <= b`, where `s = r + 1` stands for the empty window. The variable `sum` holds `sum(left, r)`. Claim: the loop adds exactly the number of subarrays that end at `r` and have sum at most `b`.

![Diagram: At Most Difference Proof](../diagrams/at-most-difference-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before r: left is the smallest valid start"] --> B
 B["Add r: the sum cannot fall"] --> C
 C["Shrink until the sum is at most b"] --> D
 D["Valid starts are left up to r"] --> E
 E["Added amount is r minus left plus one"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-invariant.mmd).

## Monotone starts

Fix `r`. If `s <= t <= r + 1`, then `nums[t..r]` is a part of `nums[s..r]`, so `sum(t, r) <= sum(s, r)`, because the values left out are not negative. So if start `s` is valid, every start between `s` and `r + 1` is valid. The valid starts are one unbroken run from the smallest valid start up to `r`, and the run has `r - left + 1` members.

## Maintenance

Assume the invariant held after `r - 1`, with start `L`. Index `r` arrives, and `sum(L, r) = sum(L, r - 1) + nums[r]`.

The smallest valid start for `r` is not smaller than `L`. For any `s < L`, `sum(s, r) >= sum(s, r - 1) > b`, because `s` was invalid for `r - 1` and `nums[r] >= 0`. So no start below `L` becomes valid.

If `sum(L, r) <= b`, `L` is valid and nothing smaller is. Otherwise the loop removes `nums[L]` and checks `L + 1`. It stops at the first valid start. It must stop, because the empty window at `r + 1` has sum 0 and `b >= 0`. The class returns before the loop for `b < 0`, since then no start is valid and every added amount would be wrong.

## Why the subtraction gives exactly S

Let `A(b)` be the set of subarrays with sum at most `b`. For `b >= 0`, `A(b - 1)` is contained in `A(b)`, and the difference is the set with sum exactly `b`, because the sums are whole numbers. So `|A(S)| - |A(S - 1)|` is the exact count. For `S = 0`, `A(-1)` is empty, and the exact count is `|A(0)|`.

On `1 0 1 0 1` this gives `14 - 10 = 4` for `S = 2`, `10 - 2 = 8` for `S = 1` and `2 - 0 = 2` for `S = 0`.

## Counting work

Each pass of the shrink loop moves `left` forward by one. `left` never exceeds `n`, so all shrinks together are at most `n`. The outer loop runs `n` times, so each call is O(n). The number of shrinks equals the final value of `left`.

## What fails with a negative value

The proof needs `sum(t, r) <= sum(s, r)` for `s <= t`. Take `3 -4 5`, a budget of 4 and `r = 2`. Start 0 has sum 4 and is valid. Start 1 has sum 1 and is valid. Start 2 has sum 5 and is invalid. A valid start is followed by an invalid start, so the valid starts do not form a run that reaches `r`. The window would count the wrong set, and the class refuses such input.

## Two checks that catch most mistakes

After every right end, `sum` is at most the budget and equals the sum of `[left, right]`. And the added amount equals `right - left + 1`, which is never negative. The trace record rejects a step whose added amount differs from that formula, and the tests exercise it. A third check is the cross-check with the prefix-sum count on non-negative input, which the tests run on 3000 random arrays.
