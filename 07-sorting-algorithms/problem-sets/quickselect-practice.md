# Quickselect practice

[Sorting chapter](../../07-sorting-algorithms/README.md) | [Repository root](../../README.md)

## Keep the selection key separate from the payload

The three verified problems below are Medium. Each asks for a rank or an exact-size group, but the ranking key changes. Start with the [lesson](../notes/15-quickselect.md), [partition proof](../../patterns/three-region-rank-partition.md) and [selection invariant](../../patterns/one-active-rank-interval.md). None of these solutions is a claim of an online judge submission.

![Diagram: rank-practice](../diagrams/rank-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Different keys, same band contract"]
 space
 B["215: key is raw value<br/>Target n minus k"]
 space
 C["973: key is squared distance<br/>Move whole point, keep k records"]
 space
 D["347: key is frequency after counting<br/>Target d minus k, return values"]
```

</details>

## Medium

[215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) asks for kth largest by sorted position, not kth distinct. The checked statement allows up to 100000 values and values from -10000 through 10000. The [original solution](../../solutions/quickselect-rank-215.md) uses randomized three-way partitioning. The existing heap implementation is retained as a separate alternative.

First hint. Translate descending one-based k into ascending zero-based rank. Second hint. A band of equal values occupies several rank positions. Third hint. Keep only the strict side containing `n-k`, or return when that index lies in the equal band. Check both official examples, duplicates at the boundary, k = 1, k = n, all-equal data and signed extremes in the generalized scalar implementation.

[973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) asks for k whole point records, in any order. The checked statement allows up to 10000 points, coordinates from -10000 through 10000 and a unique answer except for order. The [original solution](../../solutions/quickselect-points-973.md) partitions by squared distance while swapping whole rows.

First hint. Square root is unnecessary for comparing nonnegative distances. Second hint. A score alone is not the requested point. Third hint. Partition by score at rank `k-1` and copy exactly k rows. Check both examples, k = n, duplicate points, equal distances, coordinate limits and output aliasing. Generalized tied boundary tests accept any exact-k multiset of the nearest scores; the official statement's unique-answer condition is narrower.

[347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) ranks distinct values by their counts. The checked statement allows up to 100000 values in -10000 through 10000, valid k and a unique answer. The [original solution](../../solutions/quickselect-frequency-347.md) first creates value/frequency entries, then selects the largest k frequencies. It is not selection on the original numeric values.

First hint. Count before partitioning. Second hint. The reduced problem has d distinct records, not n input positions. Third hint. Partition at rank `d-k` by frequency and return the suffix payloads. Check all three currently supplied examples, k = d, repeated counts and a single distinct value. Where generalized tests have tied boundary frequencies, compare selected counts with a sorted frequency oracle rather than demanding one arbitrary value set.

## Easy and Hard

No Easy or Hard problem is claimed in this scoped set. Difficulty groups reflect the verified sources rather than a requirement to populate every label. Later source rows stay unfinished even if a practice solution mentions their data structures.

## Compare against independent answers

For 215, clone-sort and read index n-k. For 973, independently sort squared distances and compare the selected score multiset, then check that input coordinates were not changed and output rows do not alias them. For 347, count independently, sort the frequencies and check exact output length, distinct values and the largest frequency multiset.

The [JUnit tests](../src/test/java/atlas/sorting/RankSelectionTest.java) cover seven official examples and large boundary shapes. Separate package-free compilation also checks 8000 seeded cases for each native class. Source statements and Java starters were read from the official pages and GraphQL response. There is no unseen-editorial proof claim. [Compare sorting, heap and selection](../../comparisons/rank-selection-sort-heap.md) before assuming selection is always the best fit.
