# Inversions, misplaced positions and swap counts

[Count Inversions](../07-sorting-algorithms/notes/14-count-inversions.md) | [Sorting chapter](../07-sorting-algorithms/README.md) | [Root](../README.md)

## Ask what the answer counts

An inversion counts a pair of original positions. A misplaced-position count compares each original value with the value in that position in a sorted copy. Minimum adjacent swaps counts allowed local moves. Minimum arbitrary swaps permits a different move and can have a different answer. These are alternative objectives, not steps in one algorithm.

![Diagram: inversions-vs-displacement](../07-sorting-algorithms/diagrams/inversions-vs-displacement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Different questions for 3, 2, 1"]
 space
 B["Strict inversion pairs: 3<br/>Minimum adjacent swaps: 3"]
 space
 C["Misplaced sorted positions: 2"]
 space
 D["Minimum arbitrary swaps: 1<br/>These are alternative objectives"]
```

</details>

Take [3, 2, 1]. It has three strict inversions: 3 with 2, 3 with 1 and 2 with 1. Its sorted copy is [1, 2, 3], so only two positions differ. One arbitrary swap of the first and last values sorts it. Three adjacent swaps are needed. A method returning one of these numbers cannot be reused for another objective merely because all describe disorder.

## Why adjacent swaps have a pair-count lower bound

Swapping adjacent unequal values changes the relative order of that one pair and no other pair. A swap of adjacent inverted values removes exactly one inversion. Therefore any adjacent-swap route to a nondecreasing sequence needs at least as many swaps as the initial inversion count. A process that keeps swapping adjacent inversions reaches sorted order and removes one each time, meeting that bound.

Equal values are interchangeable for this statement. Swapping equal occurrences is unnecessary and changes no strict inversion count. If the task gives distinct identities to equal-valued items and requires a particular identity order, its target is a different problem. State that requirement rather than claiming numeric equality settles it.

Insertion sort shifts a key past larger predecessors, matching those strict inversions. It can also make a failed comparison against a predecessor where the key stops. Thus inversion count can describe successful shifts without being the total comparison count. Sorted input has zero inversions but still causes the ordinary insertion-sort loop to check order along the array.

## Existence can be cheaper than a total

Every adjacent inversion is also a global inversion. Global and local totals are equal exactly when no nonlocal inversion exists. For a right endpoint j, inspect the maximum among positions 0 through j-2. If that maximum exceeds a [j], a nonlocal inversion exists. Otherwise none ends at j. Maintaining this prefix maximum takes constant state and linear time.

This does not count all inversions. It answers a yes/no property without materializing the total. The [775 solution](../07-sorting-algorithms/solutions/inversion-ideal-775.md) proves the prefix boundary. The [1051 solution](../07-sorting-algorithms/solutions/inversion-height-1051.md) counts misplaced positions instead, with a cloned sorted reference.

## Choose by output and permitted moves

Use merge counting for an exact total of strict original pairs in O(n log(n+1)) time and O(n) auxiliary memory. Use a sorted-copy comparison for mismatching positions; its count is at most n, unlike a pair total. Use a prefix-maximum scan for the nonlocal-inversion existence question. For counts attached to each original position, use indexed merges as the [315 solution](../07-sorting-algorithms/solutions/inversion-smaller-315.md) does. Fenwick counting is a separate alternative, not a follow-up stage.

For revision, give an input where the first two metrics agree by coincidence and another where they disagree. Explain why coincidence on examples is not a reduction. Then state whether equal elements have identities and whether swaps must be adjacent before discussing a swap bound.
