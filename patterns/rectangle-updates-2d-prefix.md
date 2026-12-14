# Rectangle Updates + 2D Prefix Sum

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Batch every inclusive rectangle update into four cells of a marks grid with one extra row and column: `+delta` at the two start corners `(r1, c1)` and `(r2 + 1, c2 + 1)`, `-delta` at the two stop corners `(r1, c2 + 1)` and `(r2 + 1, c1)`. After the batch, one inclusive 2D prefix walk recovers every value, because the running total at cell `(r, c)` counts exactly the updates that cover it: a cell inside the rectangle keeps coefficient `1`, a cell past one axis cancels to `0`, and a cell past both cancels with `1 - 1 - 1 + 1 = 0`. This is the two-dimensional form of [Range Update + Final Prefix Sum](range-update-final-prefix.md), and its rebuild is the same walk the [Inclusion-Exclusion for Rectangle Queries guide](inclusion-exclusion-rectangle.md) uses to answer reads.

## Recognition clues, uses and preconditions

Choose this when many inclusive rectangle updates land on one grid and the values are needed only after the updates are known: a final grid, a per-cell coverage count, or a question about the coverage. The updates must be additive, so the stop corners can undo the start corners with subtractions. A task that reads between updates, or updates by an operation without an inverse, does not batch this way. When the official limits make the grid itself unbuildable, the coverage argument may still collapse to a closed form, as problem 598 shows, and the honest code uses the collapse.

## Implementation contract

The lesson's class rejects a null batch, a null or ragged update row, a negative dimension and a rectangle outside the grid before writing any mark. An empty batch returns zeros. Marks and running totals are kept in `long`, the marks grid has one extra row and column so a rectangle reaching the last row or column still finds homes for its stop marks, and the class retains no reference to the caller's input. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: batch every inclusive rectangle update into four cells, then rebuild every value with one 2D prefix walk. */
public final class RectangleUpdatesTemplate {
    private RectangleUpdatesTemplate() { }

    /** The rows x cols grid after each update [r1, c1, r2, c2, delta], applied in O(1) per update and O(rows * cols) once. */
    public static long[][] applyUpdates(int rows, int cols, int[][] updates) {
        long[][] diff = new long[rows + 1][cols + 1];
        for (int[] u : updates) {
            diff[u[0]][u[1]] += u[4];
            diff[u[0]][u[3] + 1] -= u[4];
            diff[u[2] + 1][u[1]] -= u[4];
            diff[u[2] + 1][u[3] + 1] += u[4];
        }
        long[][] grid = new long[rows][cols];
        for (int r = 0; r < rows; r++) {
            long run = 0;
            for (int c = 0; c < cols; c++) {
                run += diff[r][c];
                grid[r][c] = run + (r > 0 ? grid[r - 1][c] : 0);
            }
        }
        return grid;
    }
}
```

## Cost and limits

The batch is O(1) per update, the rebuild is one O(rows * cols) walk, and the space is O(rows * cols) for the marks. The marks are stale between updates, so reads that interleave with updates need a dynamic structure with its own contract. A grid the constraints make unbuildable rules the shape out entirely, whatever the update count.

![Diagram: the pattern](../11-prefix-sum-and-difference-arrays/diagrams/rectangle-updates-2d-prefix-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Batch every rectangle into four cells"] --> B
 B["No reads until the batch ends"] --> C
 C["One 2D prefix walk rebuilds every value"] --> D
 D["O(1) per update, O(rows x cols) once"]
```

</details>


## Where it is used

The lesson [2D Difference Array](../11-prefix-sum-and-difference-arrays/notes/14-2d-difference-array.md) walks the proof, the contract and the mistakes, and practices the template on problems 2536 and 598. The chapter's [Difference Array lesson](../11-prefix-sum-and-difference-arrays/notes/13-difference-array.md) is the one-dimensional form with its own guide, and the [2D Prefix Sum lesson](../11-prefix-sum-and-difference-arrays/notes/12-2d-prefix-sum.md) is the read-side neighbor with its own guide.
