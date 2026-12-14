# The contract of the 2D difference array

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the class promises

- `applyUpdates(rows, cols, updates)` takes the grid dimensions and a batch of inclusive updates, each `[r1, c1, r2, c2, delta]`, and returns the final grid. It rejects a null batch, a null update, a ragged update row, a negative dimension and a rectangle outside the grid with `NullPointerException` or `IllegalArgumentException`, before any mark is written.
- An empty batch is legal and returns a grid of zeros; a zero dimension is legal and returns an empty grid.
- Every mark and every running total is kept in `long`, so ten thousand updates over one cell cannot overflow.
- The class writes its own marks grid and retains no reference to the caller's updates; later edits to the input rows do not change a returned result.

## What the problem methods promise

- `coverage(rows, cols, rects)` treats each inclusive rectangle as an update of `+1` and returns the coverage count of every cell, rejecting a ragged rectangle row the same way.
- `rangeAddQueries(n, queries)` answers problem 2536 inside its official limits, `1 <= n <= 500` and up to 10^4 queries: the coverage fits an `int`, and the returned matrix is `int` as the judge expects.
- `maxCount(m, n, ops)` answers problem 598 by the collapsed insight: it validates the dimensions and every operation, tracks the smallest `a` and the smallest `b`, and returns their product as a `long`, since forty thousand times forty thousand passes 10^9. The method does not build the grid, because the official limits, `1 <= m, n <= 4 * 10^4`, make the grid over 10^9 cells.

![Diagram: the contract](../diagrams/diff2d-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject null and ragged updates"] --> B
 B["Reject rectangles outside the grid"] --> C
 C["Updates first, one 2D prefix walk"] --> D
 D["Marks and totals in long"] --> E
 E["Empty batch returns zeros"]
```

</details>


## What the class does not promise

No interleaving: the shape applies every update and reads the grid once at the end, and a task that mixes updates and reads needs a dynamic structure with its own contract. No partial read: the marks alone are not the grid, and the prefix walk is part of every answer. No grid at forbidden limits: where the official constraints make the grid unbuildable, the honest method returns the collapsed answer and says so. No timing claim: the tests check answers against direct cell walks, not speed.
