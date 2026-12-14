# Count Zero-Sum Subarrays Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values, let `pre[j]` be the sum of the first `j` values with `pre[0] = 0`. The number of non-empty runs with sum 0 is the number of pairs `0 <= i < j <= n` with `pre[i] = pre[j]`. The frequency walk counts exactly those pairs.

![Diagram: Count Zero-Sum Subarrays Proof](../diagrams/zero-sum-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: the map counts each earlier prefix"] --> B
 B["A run sums to prefix end minus start"] --> C
 C["Equal prefixes give a zero run"] --> D
 D["Look up before recording"]
```

</details>

[Editable diagram](../diagrams/zero-sum-invariant.mmd).

## Why equal prefixes are the whole question

A run from `i` to `j` sums to `pre[j] - pre[i]`, so it sums to 0 exactly when `pre[i] = pre[j]`. Every run has two boundaries, and every pair of boundaries with equal prefixes gives one run. Counting runs is counting equal-prefix pairs, and a frequency map counts equal-key pairs: walking the boundaries in order, each boundary pairs with every earlier boundary that has the same prefix.

## The loop invariant

At the start of the round for boundary `j`, the map holds, for each prefix value among the boundaries `0` to `j - 1`, how often it appeared.

1. Before the first round the map holds boundary 0 with `pre[0] = 0` seen once.
2. In the round, the lookup reads the stored count of `pre[j]`, which is the number of earlier boundaries with the same prefix, so it is the number of zero-sum runs that end at `j`. Adding it keeps the total exact. The round then records `pre[j]`, so the invariant holds for the next round.

Every run ends at one boundary `j`, and the round for that `j` counts it once, by its earlier boundary. So the total is the count of runs.

## Why the lookup comes first

If the round recorded `pre[j]` before the lookup, the boundary would match itself and add one empty run. Looking up first keeps the pair order `i < j`, which is also what makes every pair count once.

## The pairs of problem 1512

A good pair is `i < j` with equal values. Walking left to right, the stored count of the current value is the number of earlier equal values, so it is the number of good pairs that end at `j`. Each pair is counted once, at its right end. This is the same pair-counting shape with the value in place of the prefix.

## The paths of problem 437

On one root-to-node walk, let the prefix be the sum from the root to the current node. A downward path that ends at the current node starts at some ancestor boundary, and it sums to the target exactly when that boundary has prefix `current - target`. The map holds the prefixes of the current walk's boundaries, because each node adds its prefix on the way in and removes it on the way back: after a subtree is finished, its prefixes are gone, so a boundary in a finished sibling can never be counted, and such a boundary would not be an ancestor. The seed 0 is the boundary above the root, which covers paths that start at the root. Each path is counted once, at its end node.

## The derived key of problem 2364

`j - i = nums[j] - nums[i]` exactly when `nums[i] - i = nums[j] - j`, by moving each index to the other side. So a pair is good exactly when the derived key `nums[i] - i` is equal, and the frequency map counts the good pairs in one pass. The bad pairs are the rest: all `n * (n - 1) / 2` pairs minus the good ones.

## What the proof does not say

It does not promise a worst-case time bound for map lookups. It does not cover updates to the array, which make stored prefixes stale. For the tree it relies on the cleanup step; without the removal the invariant is false. For problem 2364 it relies on the algebra above, which needs nothing about the values.
