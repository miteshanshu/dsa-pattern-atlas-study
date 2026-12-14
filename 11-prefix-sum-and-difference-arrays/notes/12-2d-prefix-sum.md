# 2D Prefix Sum

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one question

Take the grid

```
1 2 3
4 5 6
7 8 9
```

and answer the sum of any rectangle, many times. A direct scan walks the cells of each requested rectangle, so a tall rectangle costs as much as reading the whole grid, and a thousand questions repeat that walk a thousand times. The one-dimensional rows of this chapter, from [1D Prefix Sum](01-1d-prefix-sum.md) on, answered each range from two stored boundaries. A rectangle has four sides, and the stored table answers it from four corners.

Write `P[r][c]` for the sum of the rows before `r` and the columns before `c`, with a border of zeros at `P[0][*]` and `P[*][0]`. Each new cell extends the table with `P[r+1][c+1] = grid[r][c] + P[r][c+1] + P[r+1][c] - P[r][c]`: add the cell, add the strip above and the strip to the left, and subtract the corner those two strips counted twice. A query for the half-open rectangle `[r1, r2) x [c1, c2)` is `P[r2][c2] - P[r1][c2] - P[r2][c1] + P[r1][c1]`: take the whole origin-anchored block, subtract the strip above and the strip to the left, and add back the corner subtracted twice. On the sample, the rectangle from `(1, 1)` to `(3, 3)` is `45 - 6 - 12 + 1 = 28`, and the [worked ledger](../worked-examples/rect2d-ledger.md) checks every corner by hand.

## What the task asks

The PDF row is 2D Prefix Sum, and it names the technique Inclusion-Exclusion for Rectangle Queries. The arrays chapter already teaches the two-dimensional table in its [2D subarray lesson](../../04-arrays/notes/30-2d-subarray-problems.md), whose guide [2D Prefix Sum](../../patterns/2d-prefix-sum.md) is reviewed for that row. This lesson builds the same table inside the prefix chapter with its own tested template at [Inclusion-Exclusion for Rectangle Queries](../../patterns/inclusion-exclusion-rectangle.md), then turns the four-corner query on three fresh problems.

- Problem 1292 asks for the side of the largest square whose sum stays at or under a threshold. Every square is a rectangle, so the table answers each candidate in one look, and trying the largest side first stops at the first fit.
- Problem 3070 counts the submatrices that hold the top-left cell and stay at or under a budget `k`. Every such submatrix is anchored at the origin, so its sum is the table value `P[r][c]` itself, and the count is one pass over the built table.
- Problem 2132 asks whether fixed-size stamps can cover every empty cell without touching an occupied one. A stamp may start exactly where its rectangle sum is zero, which is one table per candidate position; a cell is covered exactly when some start inside its own stamp-sized window can be placed, which is a second table over the first one's answers. Two passes of the same idea settle a Hard problem.

![Diagram: 2D Prefix Sum](../diagrams/12-2d-prefix-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["P[0][*] = 0 and P[*][0] = 0"] --> B
 B["Cell + strip above + strip left - corner"] --> C
 C["P[r][c] = sum of rows before r, cols before c"] --> D
 D["Query: P[r2][c2] - P[r1][c2] - P[r2][c1] + P[r1][c1]"] --> E
 E["Each rectangle answered from four corners"]
```

</details>


## Cost

The table costs one build pass, O(m * n) time and O(m * n) space, and each question is four reads and three additions, O(1). Problem 1292 tries at most `min(m, n)` sides times the positions each side allows, and each check is O(1). Problem 3070 is the build plus one count pass. Problem 2132 builds two tables and checks each cell once. The direct scans against which the tests check the class re-walk every rectangle, and the [comparison page](../comparisons/rect2d-versus-scans.md) sets the two shapes next to each other.

## Mistakes worth naming

- Off-by-one boundaries. The table has a zero border, so `P[r][c]` covers rows before `r`. A query written with inclusive ends double-counts a row or a column; the class takes half-open ranges so the four corners line up.
- Forgetting the corner add-back. `P[r2][c2] - P[r1][c2] - P[r2][c1]` subtracts the top-left corner twice and must add it once; leaving out `+ P[r1][c1]` is wrong exactly on rectangles that touch neither edge.
- Trusting the build recurrence without its subtraction. `cell + above + left` counts the diagonal corner twice, so the recurrence subtracts `P[r][c]`; skipping it inflates every later entry.
- Letting the sum overflow. A 300 by 300 grid of values near 10^4 sums near 10^9, and problem 3070 allows a budget up to 10^9; the class keeps the table in `long` even where an `int` would barely fit.
- Assuming any Java 2D array is rectangular. The class rejects null and ragged rows instead of reading past a short row later.
- Reaching for the table when nothing repeats. One small query is cheaper to scan directly, and a stream of updates makes a static table stale; the comparison page says when the build never pays back.

## Recognizing it in a problem

The clue is many questions about axis-aligned rectangles over data that does not change between questions. The question may ask a sum directly, a count of rectangles under a budget, the largest shape under a limit, or a feasibility check where a rectangle sum of zero means a clear region. If the questions arrive mixed with updates, or the operation has no subtraction to undo it, the table does not apply.

## Habits that keep it correct

Write the borders first: `P[0][*] = 0` and `P[*][0] = 0` make every corner formula work without special cases. Keep coordinates half-open so an empty rectangle is a legal question with answer zero. Test the corners on a hand-sized grid where every entry is known, then trust the oracles on random grids. When a second table is built over answers of the first, as in problem 2132, name what each table counts.

## Questions to answer before moving on

1. Why does the query add `P[r1][c1]` back instead of subtracting it?
2. In the build recurrence, which region do the two added strips share?
3. In problem 3070, why is no subtraction needed at all?
4. In problem 2132, why does a cell need a second table instead of a scan of its stamp window?

## Where to go next

The [proof](../explanations/rect2d-proof.md) turns the sign pattern into an induction. The [contract](../explanations/rect2d-contract.md) states exactly what the class accepts and returns. The [ledger](../worked-examples/rect2d-ledger.md) works the sample and all three problems by hand. Practice is [1292, 3070 and 2132](../problem-sets/rect2d-practice.md), and the reusable template is [Inclusion-Exclusion for Rectangle Queries](../../patterns/inclusion-exclusion-rectangle.md).
