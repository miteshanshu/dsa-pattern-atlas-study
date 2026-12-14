# Why the four corners answer the rectangle

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The build keeps one invariant

Claim: after the build pass, `P[r][c]` is the sum of `grid[0..r) x [0..c)`. The border row and column are zero, which is the sum of an empty block, so the claim holds there. Take a cell `(r, c)` and assume the claim everywhere before it. The recurrence sets `P[r+1][c+1] = grid[r][c] + P[r][c+1] + P[r+1][c] - P[r][c]`. By the assumption, `P[r][c+1]` sums the block above the new cell, `P[r+1][c]` sums the block to its left, and those two blocks overlap in exactly `P[r][c]`. Adding the cell and the two blocks counts the overlap twice, so subtracting it once leaves every cell of `[0, r+1) x [0, c+1)` counted exactly once. The claim follows for the whole table by induction over the build order.

## The query is a count of coefficients

Fix the half-open target `[r1, r2) x [c1, c2)` and look at `P[r2][c2] - P[r1][c2] - P[r2][c1] + P[r1][c1]`. Each origin-anchored block contributes its own cells, and a cell ends up counted once for every block that contains it. A cell inside the target lies in all four blocks: coefficient `1 - 1 - 1 + 1 = 1`. A cell in the strip above the target, with row before `r1` and column inside, lies in `P[r1][c2]` and `P[r1][c1]` only: coefficient `-1 + 1 = 0`. A cell in the strip to the left lies in `P[r2][c1]` and `P[r1][c1]`: `-1 + 1 = 0`. A cell in the corner, with row before `r1` and column before `c1`, also lies in all four blocks: `1 - 1 - 1 + 1 = 0`. Every cell outside the target cancels, every cell inside stays once, so the four reads return the rectangle sum. An empty target has `r1 = r2` or `c1 = c2`, the four corners coincide in pairs, and the total is zero.

## Why the operation needs an inverse

The proof cancels cells by subtraction, so it works for sums and counts, where adding undoes itself. A prefix minimum has no subtraction: knowing the minimum of two strips does not recover the minimum of their overlap, and no sign pattern rebuilds a rectangle minimum from four corners. The contract page keeps the class honest about this by offering sums only.

![Diagram: the invariant](../diagrams/rect2d-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Border row and column are zero"] --> B
 B["Assume the claim before cell (r, c)"] --> C
 C["Two strips overlap in P[r][c]"] --> D
 D["Subtract the overlap once"] --> E
 E["Claim holds for the whole table"]
```

</details>


## The second table of problem 2132

The stamping problem uses the same proof twice. First a position is clear exactly when its stamp-sized rectangle sums to zero; the table answers each candidate in one query. Then a cell is coverable exactly when some clear position starts in its stamp-sized window of candidates; that window is itself a rectangle over the clear-position grid, so a second table over the first grid of answers answers each cell in one query. Each step is the same four-corner proof, applied to a grid whose cells happen to be answers of the previous step.
