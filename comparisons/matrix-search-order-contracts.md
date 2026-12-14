# Choosing a matrix search from its order contract

[Arrays](../04-arrays/README.md) | [Repository root](../README.md) | [Main lesson](../04-arrays/notes/29-search-in-matrix.md)

## What the approaches share

All four approaches answer the same membership question without mutating the matrix. They compare values and can return on equality. None of the presented methods returns a first coordinate, counts duplicates or changes the matrix into a valid sorted input. They use O(1) auxiliary state. Their differences come from which unseen cells a comparison can rule out.

## Fundamental differences and preconditions

A scan uses no ordering. Per-row binary uses order inside each row and can restart independently on the next row. Flattened binary uses one total reading order, including row boundaries. Staircase uses a partial order along both axes and shares one moving boundary across rows.

`[[1,4,7],[2,5,8]]` separates flattened from staircase search. Both axes are sorted, but reading order drops from 7 to 2. Searching for 4 can fail under flattening and succeeds under staircase. `[[10,20],[1,2]]` separates per-row binary from staircase because the rows are sorted but columns are not. These matrices are counterexamples to assumptions, not inputs the unsupported algorithms promise to handle.

## Decision diagram

The diagram lists separate contract choices in reading order. Its arrows do not mean running every algorithm in sequence.

![Diagram: matrix search order contracts](diagrams/matrix-search-order-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["First read the ordering promise"] --> B["Arbitrary input: scan"]
  B --> C["Rows sorted: per-row binary"]
  C --> D["Reading order sorted: virtual binary"]
  D --> E["Both axes sorted: staircase is valid"]
  E --> F["Compare dimensions and query bounds"]
  F --> G["Count shape validation separately"]
```

</details>

Editable [diagram](diagrams/matrix-search-order-contracts.mmd).

## Costs, strengths and weaknesses

For m rows and n columns, scan has O(mn) query work. Per-row binary has O(m log(n+1)). Flattened binary has O(log(mn+1)) under total order. Staircase has O(m+n) under both-axis order. Every loop uses O(1) extra state.

The public helpers check all row references and widths, adding O(m) time before search. That term must remain visible for the checked flattened helper. The official 74 adapter omits it because the problem guarantees shape, which is how it meets the required logarithmic bound. Neither checked helper verifies sortedness; proving sortedness generally requires O(mn) work. A claim about a fast query is not a claim that arbitrary input can be validated equally fast.

The scan has the weakest assumptions and simplest failure analysis, but reads every cell on an absent target. Per-row binary tolerates arbitrary row order but may search every row. Flattened binary does the least work when its stronger promise holds; it is wrong, rather than merely slower, when that promise is absent. Staircase handles overlapping ranges with one shrinking rectangle, but is not always best for long thin matrices.

## Aspect ratio changes the comparison

For one row and a million columns, a per-row or flattened binary search makes logarithmically many probes. Staircase can walk a million columns on an absent small target. For a million rows and one column, a column binary search is the symmetric optimization if sorted columns are guaranteed. The checked APIs' O(m) shape validation can dominate even then, so compare like-for-like trusted and checked interfaces.

For a balanced square, staircase is O(n) in side length versus O(n log n) for binary-searching each row. Do not turn this into a claim that every rectangle is optimally searched by staircase. More advanced dimension-adaptive algorithms exist, but are not necessary to implement the source's two named techniques accurately here. No universal fastest claim is made.

## Suitable problem examples and how I choose

[74 Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) supplies the strong row separation and explicitly requires logarithmic time. I choose virtual binary search without allocating a copy. [240 Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) supplies both-axis order but no separated row ranges. Staircase is a direct fit. If a custom problem supplies only sorted rows, I choose per-row binary or a scan depending on dimensions and the practical goal.

If input has no order, sorting it just to run binary search costs more work, can change row/column relationships and may violate read-only requirements. For repeated queries, preprocessing may be useful only after its cost and ownership rules are explicit. A cached validation becomes stale if anyone can change values or row references.

## Common mistakes and related material

A log term is not proof of correctness. Check the ordering premise before comparing big-O expressions. Count total cells as mn, not m+n. A boundary walk has a dimension-sum bound because each pointer moves in only one direction, not because it visits a diagonal. Java int[][] does not by itself prove rectangular shape. Null rows, zero width and shared row references are representation questions separate from sortedness.

See [main lesson](../04-arrays/notes/29-search-in-matrix.md), [virtual binary](../patterns/virtual-row-major-binary-search.md), [staircase](../patterns/staircase-rectangle-elimination.md) and [verified practice](../problem-sets/matrix-membership-search.md). The source ledger keeps secondary-source mistakes separate from the accepted algorithm claims.
