# The contract of the rectangle table

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the class promises

- The constructor takes a grid and builds the table once. It rejects a null grid, a null row and a ragged grid with `NullPointerException` or `IllegalArgumentException`, instead of assuming every Java 2D array is rectangular.
- Coordinates are half-open: `sum(r1, c1, r2, c2)` covers rows `r1` to `r2 - 1` and columns `c1` to `c2 - 1`. An empty range, where `r1 = r2` or `c1 = c2`, is a legal question and returns zero.
- A range outside the grid, a negative corner or a reversed corner is rejected with `IllegalArgumentException` before any read.
- The table is kept in `long`. Problem 3070 allows a budget up to 10^9 and a full grid can sum past 2^31 in other uses, so no query can overflow.
- The class owns its table and retains no reference to the caller's grid; later edits to the grid do not change earlier answers.

## What the problem methods promise

- `countOriginAtMost(grid, k)` counts the submatrices anchored at the top-left cell whose sum is at most `k`. Each answer is a table value, so the method is one build and one count pass.
- `maxSquareSide(mat, threshold)` returns the largest side of a square whose sum is at most `threshold`, or `0` when even a single cell exceeds it. Sides are tried from the largest, so the first fit is the answer.
- `canStamp(grid, h, w)` answers the stamping question for a binary grid. When the stamp is larger than the grid, no stamp can be placed, and the answer is whether every cell is occupied; the method checks that case directly.

![Diagram: the contract](../diagrams/rect2d-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject null and ragged grids"] --> B
 B["Build the table once, in long"] --> C
 C["Half-open ranges in, sums out"] --> D
 D["Empty range returns zero"] --> E
 E["Bad range rejected before any read"]
```

</details>


## What the class does not promise

No update operation: a changed cell invalidates the table, and the honest answer is to rebuild or to choose a dynamic structure with its own contract. No operation without subtraction: the table answers sums and counts, not minima or maxima, and the proof page shows why. No timing claim: the tests check answers against direct walks, not speed.
