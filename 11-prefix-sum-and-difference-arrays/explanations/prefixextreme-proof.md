# Why each cell is exact, and why the split rule holds

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Each cell is the extreme of its prefix

Claim: `pmax[i]` is the largest of `a[0..i]`. Proof by induction on `i`. For `i = 0` the prefix is one element and `pmax[0] = a[0]`. If `pmax[i - 1]` is the largest of `a[0..i - 1]`, then the largest of `a[0..i]` is the larger of that value and `a[i]`, because the new prefix is the old one plus one element. That is the rule `pmax[i] = max(pmax[i - 1], a[i])`. The same argument with the smaller value proves `pmin`, and running from the right proves `smax` and `smin`.

## Why a maximum cannot be subtracted

A sum has an inverse, so the sum of `a[l..r]` is `pre[r + 1] - pre[l]`. A maximum has none. Take `[9, 2, 3]`: the prefix maximums are `[9, 9, 9]`. The maximum of positions `1` and `2` is `3`, but the cells say only that every prefix has maximum `9`, which is the same whatever those two values are. So the arrays answer questions about a prefix, a suffix, or the two sides of a position, and a middle range needs a different structure that this lesson does not cover.

## The split rule of problem 915

Let the left part be `a[0..k - 1]` and the right part `a[k..n - 1]`. Claim: every left element is at most every right element exactly when `max(left) <= min(right)`. If `max(left) <= min(right)`, then any left element is at most `max(left)`, which is at most `min(right)`, which is at most any right element. Conversely, if every pair is in order, then in particular the pair formed by the largest left element and the smallest right element is in order, which says `max(left) <= min(right)`. The left maximum is `pmax[k - 1]` and the right minimum is `smin[k]`, so the cut `k` is valid exactly when `pmax[k - 1] <= smin[k]`. The smallest valid `k` is the first one found by scanning from `1`, and both parts are non-empty because `1 <= k <= n - 1`.

## The mountain of problem 2908

A mountain triplet `(i, j, k)` needs `i < j < k`, `a[i] < a[j]` and `a[k] < a[j]`. Fix the peak `j`. The sum is `a[i] + a[j] + a[k]`, and `a[j]` is fixed, so the sum is smallest when `a[i]` is the smallest value before `j` and `a[k]` is the smallest value after it. If the smallest value before `j` is not below `a[j]`, then no value before `j` is, and the peak has no left side. The same holds on the right. So for each peak the only candidate is `pmin[j - 1] + a[j] + smin[j + 1]`, valid when both are below `a[j]`, and the answer is the least candidate over all peaks, or `-1` when none is valid.

## The pair of problem 1014

The score of a pair `i < j` is `values[i] + values[j] + i - j`, which equals `(values[i] + i) + (values[j] - j)`. The first term depends only on `i` and the second only on `j`. For a fixed `j`, the best partner is the earlier spot with the largest `values[i] + i`, which is the prefix maximum of that quantity over `i < j`. Scanning `j` from the left and updating that maximum after each use gives every best partner in one pass, with no array.

![Diagram: the invariant](../diagrams/prefixextreme-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pmax[i] = max(pmax[i-1], a[i])"] --> B
 B["Maximum has no inverse"] --> C
 C["Split is valid when max(left) <= min(right)"] --> D
 D["Peak uses the smallest on each side"] --> E
 E["Best pair uses the running maximum"]
```

</details>

