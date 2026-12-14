# Longest Subarray Sum Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values, let `pre[j]` be the sum of the first `j` values with `pre[0] = 0`, and let `k` be the target. The length of the longest non-empty run with sum `k` is the largest `j - i` over pairs with `0 <= i < j <= n` and `pre[i] = pre[j] - k`, or 0 when there is no pair. The first-occurrence walk finds exactly that largest length.

![Diagram: Longest Subarray Sum Proof](../diagrams/subarray-longest-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: map holds the first boundary of each prefix"] --> B
 B["Longest run ends late and starts early"] --> C
 C["Earliest earlier prefix gives the longest run at j"] --> D
 D["A repeated prefix keeps its first boundary"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-invariant.mmd).

## Why the earliest boundary wins

A run from `i` to `j` sums to `k` exactly when `pre[i] = pre[j] - k`. For a fixed `j`, every earlier boundary with that prefix gives one run, and the length `j - i` is largest when `i` is smallest. So the only boundary worth keeping for each prefix value is the earliest one. A later boundary with the same prefix would give a shorter run at every future end, so it is never needed, and that is why the map records a prefix only the first time.

## The loop invariant

At the start of the round that handles end `j`, the map holds, for each prefix value among boundaries `0` to `j - 1`, the earliest boundary with that value, and `prefix` equals `pre[j - 1]`.

1. Before the first round the map holds boundary 0 with `pre[0] = 0`.
2. In the round, `prefix` becomes `pre[j]`. The lookup reads the earliest boundary `i <= j - 1` with `pre[i] = pre[j] - k`, so `j - i` is the length of the longest run that ends at `j` and sums to `k`. The round keeps the largest such length. Then it records `pre[j]` only if that value is new, which keeps every stored boundary the earliest one, so the invariant holds for the next round.

Every run ends at one `j`, and the round for that `j` considers the longest run ending there. So the largest length kept is the answer.

## The +1/-1 walk of problem 1124

Give each day the value +1 when it is tiring and -1 otherwise. An interval is well-performing exactly when its sum is at least 1, which is when the earlier prefix is at most the current prefix minus 1. The lookup needs the earliest boundary whose prefix is at most `pre[j] - 1`. Consecutive prefixes differ by exactly one, so reaching a value for the first time means passing through every value above it later: the earliest boundary with prefix `pre[j] - 1` is also the earliest boundary with any prefix at most `pre[j] - 1`. One lookup in the offset array is enough. When the current prefix is positive, the boundary 0 itself works and the whole prefix is the interval, which the code handles on its own branch. A test checks this against a loop over every interval.

## The sort of problem 2389

A subsequence can take any values in any positions, so only the multiset matters. To fit as many values as possible under a budget, take the smallest value that is not taken: exchanging any taken value for a smaller untaken one never raises the sum, so a largest take always exists that picks the values in sorted order. The prefix sums of the sorted array then give the sum of the smallest `t` values, and binary search finds the largest `t` within the budget. A test checks this against a try of every subset on small arrays.

## The balances of problem 2488

The values are distinct, so the median of a run is `k` only when the run contains `k`. Split every such run at the position of `k`. Let `G` be the number of values greater than `k` and `L` the number less than `k`. Sorted, `k` sits at position `L + 1` of `G + L + 1` values, and the left-middle position is the ceiling of half the length, so the median is `k` exactly when `G - L` is 0 or 1. The balance walk counts how often each balance appears to the left of the pivot, then walks right from the pivot and, for each right balance `b`, adds the left counts of `-b` and `1 - b`, the two balances that make the total 0 or 1. Every run with median `k` is counted once, at its right end. A test checks this against a sort of every run.

## Why long

The prefix of values near `Integer.MAX_VALUE` passes the `int` range, so the class uses `long` prefixes and a `long` target. Lengths and balances stay in `int`.

## What the proof does not say

It does not promise a worst-case time bound for map lookups. It does not make the earliest-boundary rule correct when later boundaries matter, as they do in the previous lesson's count. It does not make the +1/-1 shortcut correct when steps can be larger than 1. It does not extend the median count to arrays with repeated values.
