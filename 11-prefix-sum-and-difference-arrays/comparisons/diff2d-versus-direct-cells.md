# The batch against the direct cell walks

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two shapes for the same updates

The direct walk applies one update by visiting every cell of its rectangle: cost O(area), no setup, no extra grid. The 2D difference array writes four cells per update and rebuilds everything with one prefix walk: cost O(1) per update plus O(rows * cols) once, with O(rows * cols) space for the marks. The break-even is the painted area: q updates of average area a cost O(q * a) directly against O(q + rows * cols) with the batch, so the batch wins as soon as the rectangles together would repaint the grid more than once.

## Where each side wins

- One small rectangle on a large grid: the walk touches only the painted cells, the batch still rebuilds all of the grid. Direct wins.
- Many updates, values read at the end: the batch turns each update into four writes and pays the rebuild once, which is what makes problem 2536 finish at its limits. Batch wins.
- A read after every update: the direct walk keeps the grid current, while the batch's marks are stale until the next prefix walk, and re-walking per read is worse than painting directly. Direct wins, and a task with many of both needs a dynamic structure instead.
- Updates that are not additive: the marks undo an addition with a subtraction, so operations without an inverse do not batch this way. The direct walk, or a structure with its own proof, is the honest tool.
- A grid too large to build: neither shape can paint 10^9 cells, and problem 598 answers from the structure of its updates instead. The collapsed insight wins, and the page shows the coverage argument behind it.

## The space cost is real

The marks grid adds one row and one column beyond the grid itself, kept in `long`, eight bytes a cell. At the limits of problem 2536, five hundred and one squared cells stay under two megabytes. The rebuilt grid is the answer itself, so the lesson keeps both and never mutates the caller's input to save the copy.

![Diagram: the two methods](../diagrams/diff2d-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One update: paint its cells"] --> B
 B["Many updates: four cells each"] --> C
 C["One prefix walk rebuilds all"] --> D
 D["Read between updates: marks are stale"] --> E
 E["Grid too large: collapse the question"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The test class applies thousands of random batches both ways and requires equal grids, checks both problem methods against cell-by-cell walks on small inputs, and runs the problem limits once to show the batch path and the collapsed path complete them. The practice page lists exactly which official examples anchor each problem.
