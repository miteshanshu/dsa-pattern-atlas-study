# Why the cuts cover every pair, and why the sides are independent

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Each cell is the best run of its side

Let `ending[i]` be the largest sum of a run that ends at `i`. A run ending at `i` is either `a[i]` alone or a run ending at `i - 1` extended by `a[i]`, so `ending[i] = max(a[i], ending[i - 1] + a[i])`. This is the rule of the [Kadane guide](../../patterns/kadane.md). Let `pre[i]` be the largest sum of any run inside `a[0..i]`. A run inside `a[0..i]` either ends at `i` or lies inside `a[0..i - 1]`, so `pre[i] = max(pre[i - 1], ending[i])`, with `pre[0] = a[0]`. Run from the right, the same argument gives `suf[i]`, the largest run inside `a[i..n - 1]`.

## Every pair of runs is covered by a cut

Claim: the largest total of two non-overlapping non-empty runs, the first before the second, equals the largest value of `pre[k - 1] + suf[k]` over the cuts `1 <= k < n`. First, every cut gives a valid pair: the run behind `pre[k - 1]` lies inside `a[0..k - 1]` and the run behind `suf[k]` lies inside `a[k..n - 1]`, so they do not overlap and the first is before the second. So no cut value exceeds the answer. Second, take any valid pair whose second run starts at index `s`. The first run ends before `s`, so it lies inside `a[0..s - 1]`, and the second run lies inside `a[s..n - 1]`. Use the cut `k = s`. Then `pre[s - 1]` is at least the first run and `suf[s]` is at least the second, so the cut value is at least the total of the pair. So the best cut value equals the answer.

## Why the two sides are independent

At a fixed cut, the left run is chosen inside the left part and the right run inside the right part. The choice of one does not change which runs the other may use, so the largest total is the largest left sum plus the largest right sum. This is the fact that turns a search over pairs into two arrays and one pass. If a rule linked the two runs, for example a required gap or a shared budget, the independence would fail and the arrays would not be enough.

## The three splits of problem 1013

Let the prefix sum after index `i` be `P[i]`, and let the total be `S`. Three non-empty parts with equal sums need `S = 3t`, with the first part ending at `i` where `P[i] = t` and the second ending at `j > i` where `P[j] = 2t`, with `j <= n - 2` so the third part is not empty. If a valid pair exists, the first cut can be moved to the earliest `i` with `P[i] = t`, because that only leaves more room for `j`. So the scan takes the earliest first cut and then looks for any later position with `P[j] = 2t`. When `S` is not divisible by three, no split exists.

## The days of problem 2100

Let `before[i]` count the steps `security[j - 1] >= security[j]` in the unbroken run ending at `i`, and `after[i]` count the steps `security[j] <= security[j + 1]` in the unbroken run starting at `i`. Day `i` is good exactly when `before[i] >= time` and `after[i] >= time`, because those runs give `time` non-increasing steps before it and `time` non-decreasing steps after it, and a run of that length cannot reach past either end of the array.

## The cuts of problem 2163

Let `n = len / 3`. Removing `n` elements and splitting the rest in two equal parts is the same as choosing a cut `k` with `n <= k <= 2n`, taking `n` elements from `nums[0..k - 1]` for the first part and `n` elements from `nums[k..3n - 1]` for the second. To make `sumfirst - sumsecond` as small as possible at that cut, take the smallest possible first sum and the largest possible second sum, and the choices are independent for the same reason as above. The smallest sum of `n` elements from a growing prefix is kept by a max-heap of size `n` that drops its largest, and the largest sum from a growing suffix by a min-heap of size `n` that drops its smallest.

![Diagram: the invariant](../diagrams/splitpoint-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre[i] = max(pre[i-1], ending[i])"] --> B
 B["Each cut gives a valid pair"] --> C
 C["Every pair is covered by its cut"] --> D
 D["The two sides are independent"] --> E
 E["Best total = best cut value"]
```

</details>

