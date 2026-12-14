# Equilibrium Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values and let `total` be their sum. For a position `i`, let `L(i)` be the sum of `a[0]` to `a[i - 1]`, with `L(0) = 0`, and let `R(i)` be the sum of `a[i + 1]` to `a[n - 1]`, with `R(n - 1) = 0`. Then `R(i) = total - L(i) - a[i]`. A position is an equilibrium index when `L(i) = R(i)`, and that is the same as `2 * L(i) + a[i] = total`.

![Diagram: Equilibrium Proof](../diagrams/equilibrium-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: left is the sum before i"] --> B
 B["Total splits into left, value and right"] --> C
 C["So right = total - left - value"] --> D
 D["Add the value to left, move to i + 1"]
```

</details>

[Editable diagram](../diagrams/equilibrium-invariant.mmd).

## The split of the total

The values of the array fall into three groups for a position `i`: the ones before it, the one at it, and the ones after it. Every value is in exactly one group. So `total = L(i) + a[i] + R(i)`. Moving the other two terms across gives `R(i) = total - L(i) - a[i]`. Nothing here needs the values to be positive, so negative values and zeros are fine.

## The loop invariant

At the start of the round for position `i`, the variable `left` equals `L(i)`.

1. Before the first round `left` is 0, which is `L(0)`, the sum of no values.
2. If `left = L(i)` at the start of the round for `i`, the round adds `a[i]` at its end, so at the start of the round for `i + 1` the variable holds `L(i) + a[i]`, which is `L(i + 1)`.

The test in the round uses `left` before the addition. That is why the order matters: test first, then add.

## Why the leftmost one is found

The rounds run for `i = 0, 1, 2, ...` and the method returns at the first round whose test holds. By the invariant the test at round `i` is exactly `L(i) = R(i)`, so the returned position is balanced, and no smaller position is, since none of the earlier rounds passed the test. For the list of all positions the method keeps every round that passes, in increasing order.

## The gap at every position

The gap at position `i` is `|L(i) - R(i)|`, and the method computes it from `left` and `total - left - a[i]` in the same round. A position is an equilibrium index exactly when its gap is 0. So the list of positions with gap 0 equals the list of equilibrium indices, and a test checks that on random arrays.

## The three-part split of problem 1712

Cut the array before position `i` and before position `j`, with `1 <= i < j <= n - 1`. Let `pre[k]` be the sum of the first `k` values. The left part is `pre[i]`, the middle part is `pre[j] - pre[i]`, and the right part is `total - pre[j]`. The split is good when the left is at most the middle and the middle is at most the right.

- Left at most middle: `pre[i] <= pre[j] - pre[i]`, which is `pre[j] >= 2 * pre[i]`.
- Middle at most right: `pre[j] - pre[i] <= total - pre[j]`, which is `2 * pre[j] <= total + pre[i]`.

All values are non-negative, so `pre` never decreases as `j` grows. The first condition is true from some smallest `j` on, and the second is true up to some largest `j`. So for a fixed `i` the good values of `j` form one block, from the first `j` with `pre[j] >= 2 * pre[i]` to the last `j` with `2 * pre[j] <= total + pre[i]`, kept inside `i + 1` to `n - 1`. The size of the block is the number of good splits with that `i`. As `i` grows, `pre[i]` does not shrink, so both ends of the block only move right. That is why a pointer for each end never moves back in the main class, and why a binary search over the cells also works in the standalone class.

## Why long

A total of 100000 values of 100000 is 10 billion, which does not fit in an `int`. The class adds the values as `long`. The count of good splits in problem 1712 can reach about 5 billion for 100000 zeros, so the count is also a `long` until the final remainder.

## What the proof does not say

It does not say that a balance point exists, and many arrays have none. It does not say the balance point is unique. It does not say anything about updates: if a value changes, the total and every later left sum change. It does not say the running variable can replace the cells everywhere. Problem 1712 needs cells to search the second cut.
