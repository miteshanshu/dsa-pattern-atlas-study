# 2D Difference Array

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one question

Take a grid of four by four zeros and apply three updates: add `2` to the rectangle from `(0, 0)` to `(1, 1)`, add `1` to the rectangle from `(1, 2)` to `(3, 3)`, add `3` to the rectangle from `(2, 1)` to `(2, 2)`. Then read the final grid once. The direct way walks every cell of every rectangle, and ten thousand updates over a five-hundred-cell square touch each of their cells too, whether or not anyone reads the grid between updates. Nobody here reads early. The 2D difference array stores each rectangle in four cells and rebuilds every value with one 2D prefix walk at the end.

Write `diff` of one extra row and column, all zeros. An inclusive update `[r1, c1, r2, c2, delta]` lands as four marks: `diff[r1][c1] += delta`, `diff[r1][c2 + 1] -= delta`, `diff[r2 + 1][c1] -= delta`, `diff[r2 + 1][c2 + 1] += delta`. After every update is batched, one inclusive 2D prefix sum produces the final grid: the running total at cell `(r, c)` is the sum of every mark above and to its left, which collects the start of exactly the rectangles that cover it. On the sample the marks and the final grid `[[2, 2, 0, 0], [2, 2, 1, 1], [0, 3, 4, 1], [0, 0, 1, 1]]` are built cell by cell in the [worked ledger](../worked-examples/diff2d-ledger.md).

## What the task asks

The PDF row is 2D Difference Array, and it names the technique Rectangle Updates + 2D Prefix Sum. This lesson is the two-dimensional form of the chapter's own [Difference Array lesson](13-difference-array.md), whose one-dimensional batch is reviewed for the previous row; the rectangle side of the idea shares its prefix walk with the [2D Prefix Sum lesson](12-2d-prefix-sum.md), whose guide stays its own. This row adds its own tested template at [Rectangle Updates + 2D Prefix Sum](../../patterns/rectangle-updates-2d-prefix.md).

- Problem 2536 asks for the final matrix after each query adds one to its inclusive submatrix. That is the batch itself: four marks per query, one prefix walk, and the grid is the answer.
- Problem 598 asks for the count of the maximum integers after each operation increments an origin-anchored rectangle. The coverage view explains the answer, but the limits forbid building the grid, and the page is honest that the collapsed insight, a product of two minima, is the code.

![Diagram: 2D Difference Array](../diagrams/14-2d-difference-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each rectangle touches four cells of diff"] --> B
 B["Two corners add, two corners subtract"] --> C
 C["After all updates: one 2D prefix walk"] --> D
 D["cell(r,c) = sum of marks above and left"] --> E
 E["Many updates, one rebuild"]
```

</details>


## Cost

The batch costs O(1) per update and one O(rows * cols) prefix walk, with O(rows * cols) space for the marks. The direct cell walks of the oracle cost O(area of the rectangle) per update, so ten thousand queries over a five-hundred-cell square move from up to 2.5 * 10^9 cell writes to forty thousand mark writes plus one walk of 2.5 * 10^5 cells. Problem 2536 then reads the grid out, and problem 598 collapses the coverage question to two running minima, O(ops) time and O(1) space, because the official limits make the grid itself too large to build. The [comparison page](../comparisons/diff2d-versus-direct-cells.md) sets the shapes next to each other.

## Mistakes worth naming

- Three marks instead of four. A rectangle has two start corners and two stop corners; dropping the fourth mark, `diff[r2 + 1][c2 + 1] += delta`, leaves every cell past both boundaries short by `delta`.
- Exclusive ends written as inclusive. The stop marks sit at `r2 + 1` and `c2 + 1`, one past the rectangle on each axis; marking `r2` or `c2` ends the update a row or a column early.
- Reading between updates. Until the prefix walk runs, `diff[r][c]` is the change of the running total, not the value of the cell; a task that mixes updates and reads needs a dynamic structure.
- Letting the marks overflow. Problem 2536 allows ten thousand queries over one cell, and a general batch can be worse; the class keeps the marks and the totals in `long`.
- Building a grid the limits forbid. Problem 598 allows forty thousand rows and columns, over 10^9 cells; the honest answer is the collapsed insight, and the page says why.
- Assuming every update is well formed. The class rejects a null update, a ragged update row and a rectangle outside the grid instead of writing past the marks later.

## Recognizing it in a problem

The clue is many inclusive rectangle updates over one grid, with the values needed only after the updates are known: a final grid, a per-cell coverage count, or a question about the coverage. The words "add to every element in the submatrix" or "after performing every query" point here. If reads and updates interleave, or the operation has no subtraction to undo it, the batch shape does not apply.

## Habits that keep it correct

Size the marks to one extra row and column so a rectangle reaching the last row or column still has homes for its stop marks. Write all four marks of every update before any prefix walk begins. Keep the running total in `long` from the first cell. Test the corners on a hand-sized batch where every value is known, then trust the oracles on random batches.

## Questions to answer before moving on

1. Why does a rectangle need four marks when a range needs two?
2. After the batch but before the walk, what does `diff[r][c]` mean?
3. In problem 598, why is every cell of the corner rectangle covered by every operation?
4. Why can no cell of problem 598 be covered more often than the corner rectangle?

## Where to go next

The [proof](../explanations/diff2d-proof.md) shows the prefix walk recovers every value exactly. The [contract](../explanations/diff2d-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/diff2d-ledger.md) works the sample and both problems by hand. Practice is [2536 and 598](../problem-sets/diff2d-practice.md), and the reusable template is [Rectangle Updates + 2D Prefix Sum](../../patterns/rectangle-updates-2d-prefix.md).
