# Why four marks rebuild every cell

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The marks keep one invariant

Claim: after the batch, the inclusive prefix total `M[r][c]`, the sum of every mark in rows `0..r` and columns `0..c`, is the final value of cell `(r, c)`. An update `[r1, c1, r2, c2, delta]` writes `+delta` at `(r1, c1)` and `(r2 + 1, c2 + 1)`, and `-delta` at `(r1, c2 + 1)` and `(r2 + 1, c1)`. Fix a cell `(r, c)` and count how many of the four marks fall inside its prefix region. The first mark is inside exactly when `r1 <= r` and `c1 <= c`. The second is inside exactly when `r1 <= r` and `c2 + 1 <= c`, that is, `c` past the rectangle. The third is inside exactly when `r` past the rectangle and `c1 <= c`. The fourth is inside exactly when both coordinates are past the rectangle. Summing the marks that are inside gives coefficient `1` when `r1 <= r <= r2` and `c1 <= c <= c2`: the first mark alone. When the cell is past the rectangle on one axis, the two marks on that axis cancel, `1 - 1 = 0`. When it is past on both axes, all four marks are inside, `1 - 1 - 1 + 1 = 0`. Before the rectangle on either axis, no mark is inside. So `M[r][c]` collects `delta` from exactly the updates that cover the cell, which is the final value.

## The walk is the 1D argument on each axis

The four marks are the two one-dimensional marks of the [difference array proof](diffarray-proof.md) applied to each axis at once: start and stop on the row axis, start and stop on the column axis. The inclusive 2D prefix sum is the running total of running totals, `M[r][c] = M[r][c - 1] + M[r - 1][c] - M[r - 1][c - 1] + diff[r][c]`, and the class computes it as a row running total plus the previous row's value, which is the same recurrence. One extra row and column in the marks array give every stop mark a home, even for a rectangle that reaches the last row or column, and the walk never reads the extra cells into the result.

## Why the corner rectangle of problem 598 is the answer

Every operation of problem 598 increments the rectangle `[0, a) x [0, b)`, which is anchored at the origin. The coverage of a cell is the number of operations with `a > r` and `b > c`, so coverage falls as the cell moves right or down, and the maximum sits at the cells covered by every operation. Those are exactly the cells with `r < min a` and `c < min b`: a rectangle of `min a` rows and `min b` columns, covered `ops.length` times, and no cell can beat `ops.length` because only `ops.length` operations exist. The count of maximum cells is therefore `min a * min b`. The difference array view makes the coverage argument exact; the collapsed form is what the code computes, because a grid of forty thousand by forty thousand cells, over 10^9 of them, cannot be built, and the page says so.

![Diagram: the invariant](../diagrams/diff2d-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start corners add delta"] --> B
 B["Stop corners subtract it"] --> C
 C["Prefix at (r, c) counts covering updates"] --> D
 D["Outside cells cancel to zero"] --> E
 E["value(r, c) is exact"]
```

</details>
