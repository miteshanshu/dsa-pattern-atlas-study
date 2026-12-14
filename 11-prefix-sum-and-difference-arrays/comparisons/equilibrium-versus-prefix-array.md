# Equilibrium Versus a Prefix Array

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three ways to get the other side

The task is to know the sum on each side of a position. Three forms exist as code in this repository. I did not time them. The costs below come from the loops.

![Diagram: Equilibrium Versus a Prefix Array](../diagrams/equilibrium-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sum on each side of a position"] --> B
 B["Loop per position: O of n each"] --> C
 C["Prefix array: O of n once, O of 1 each"] --> D
 D["Total and running left: O of n, no array"]
```

</details>

[Editable diagram](../diagrams/equilibrium-methods.mmd).

## The forms side by side

| form | time for every position | extra space | where it lives |
| --- | --- | --- | --- |
| loop per position | O(n squared) | O(1) | `EquilibriumOracle` |
| prefix array and total | O(n) | O(n) | `ThreePartSplits` |
| total and running left sum | O(n) | O(1) | `Equilibrium`, `LeftRightGap`, `MinAverageGap` |

The loop per position is the easiest to get right and is the oracle in the tests. The prefix array holds every left sum at once, so it can answer a left sum at any position in any order. The total with a running left sum holds only the left sum at the current position, so it fits when the positions are visited from the left to the right.

## What each practice problem uses

Problem 2574 visits every position in order. `LeftRightGap` adds the total once and keeps a running left sum. No array of cells is built.

Problem 2256 also visits every position in order. It needs the front sum, which is the running sum, and the back sum, which is the total minus it. `MinAverageGap` keeps one running sum and uses `long`, because 100000 values of 100000 add to 10 billion.

Problem 1712 is different. For one first cut the second cut has to be searched, so the sum up to any later position must be available. `ThreePartSplits` builds the prefix cells and uses the total for the right part, then binary searches the block of good second cuts. The main-class method `goodSplits` uses two pointers over the same cells. A running variable cannot do this, because the search jumps to positions other than the current one.

## When to pick which

- If positions are visited from the left in order and the other side is a sum, use the total and a running left sum.
- If sums up to arbitrary positions are needed, build the prefix array and use the total for the right side.
- If the array changes between questions, none of these is right, and a later row of this chapter handles that case.
- If only one position is asked about, a loop per position is fine and the simplest.

## The relation to the earlier lessons

The prefix array of the first lesson holds `pre[i]`, the sum of the first `i` values. The suffix array of the last lesson holds `suf[i] = total - pre[i]`. The right sum of a position is `suf[i + 1]`, which is `total - pre[i + 1]`, which is `total - left - a[i]`. So the running variable computes a suffix cell without building the suffix array, one position at a time. That only works when the positions come in order.

## A test that ties them together

`EquilibriumTest` checks every position of 3000 random arrays against the loop oracle, and `EquilibriumPracticeTest` checks each practice class against the oracle on 3000 random cases. So the running variable, the cells with a search and the plain loop agree on the same inputs.
