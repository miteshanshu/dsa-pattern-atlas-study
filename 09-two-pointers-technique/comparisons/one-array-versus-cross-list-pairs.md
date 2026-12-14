# A triangular pair domain is not a rectangular one

![Diagram: one-array-versus-cross-list-pairs](../diagrams/one-array-versus-cross-list-pairs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[One original array] --> B[Distinct positions require left before right]
 C[Two independent sum lists] --> D[Independent bounds allow equal numeric indices]
 D --> E[Record current error before retiring a row or column]
```

</details>

[Editable source](../diagrams/one-array-versus-cross-list-pairs.mmd).

[Chapter](../README.md) | [Source note](../notes/03-pair-sum-in-sorted-array.md) | [Repository](../../README.md)

In one array, a legal pair uses two different positions with left<right. In two arrays, one position comes from each array. Their numeric indices may be equal without referring to the same occurrence. Keeping the same loop guard would silently remove valid cross-list pairs.

## One array

The candidate grid is triangular. Starting at (0,n-1) covers its two extreme values. Each endpoint movement keeps a smaller triangle. The guard left<right excludes the diagonal and stops once no distinct pair remains. The same original array cannot be treated as two independent copies unless the problem allows using one position twice.

Exact search returns any equality. Strict boundary counting can add right-left partners for one fixed first position. Those formulas depend on the triangular domain. See the [dedicated pattern](../patterns/sorted-pair-boundaries.md).

## Two lists

With sorted arrays A and B, use left=0 in A and right=B.length-1 in B. Continue while left<A.length and right>=0. The candidate domain is a rectangle. An exact sum below target can retire the A row; above target can retire the B column. One list may have one element and still pair with every candidate from the other. Empty either list means no pair. There is no shared-position diagonal to remove.

For nearest sum, record the absolute error before retiring an endpoint. If the current sum is below target, every smaller remaining B partner makes that A row no closer. The current probe has already represented the best candidate in that row. Mirror the argument above target. Earlier retired rows/columns are covered by the best error already stored. This is a dominance proof, not a claim that an exact target exists.

## Why subset halves fit

The [Hard 1755 solution](../solutions/closest-subsequence-1755.md) enumerates subset sums of two disjoint halves. Any original subsequence chooses one subset from each half, so its sum appears in the Cartesian product of those lists. Index zero in both lists denotes independent choices. Both zero sums must remain because either half can contribute nothing. Duplicate sums are harmless when only the minimum error is needed, but deduplicating them would need extra work and would change counting multiplicities in a different problem.

Each half can have about 2^(n/2)entries. The cross-list scan is linear in the sum-list lengths, not in original n. Enumeration and sorting remain part of total time and storage. The simpler [Medium 167 solution](../solutions/sorted-two-sum-167.md) has one sorted input and constant workspace. Their pointer pictures look similar but their domains, costs and output guarantees are different.
