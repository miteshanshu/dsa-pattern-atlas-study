# Inclusion-Exclusion for Rectangle Queries

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Store the sum before each boundary on both axes. `P[r][c]` covers rows before `r` and columns before `c`, with a zero border, so any half-open rectangle is a signed sum of four origin-anchored blocks: `P[r2][c2] - P[r1][c2] - P[r2][c1] + P[r1][c1]`. The strip above and the strip to the left are subtracted once each, and their overlap, subtracted twice, is added back once. A cell inside the target keeps coefficient `1 - 1 - 1 + 1 = 1`; every cell outside keeps `0`. This is the two-dimensional form of [prefix cancellation](prefix-sum.md), and the arrays chapter teaches the same table in its [2D Prefix Sum guide](2d-prefix-sum.md).

## Recognition clues, uses and preconditions

Choose this when many questions ask sums of axis-aligned rectangles over data that does not change between questions: a sum, a count of rectangles under a budget, the largest shape under a limit, or a feasibility check where a rectangle sum of zero means a clear region. The operation must have subtraction; sums and counts do, minima do not. One small question is cheaper to scan directly, and updates between questions make a static table stale.

## Implementation contract

The lesson's class builds the table once, keeps it in `long`, owns its copy and retains no reference to the caller's grid. Coordinates are half-open, empty rectangles return zero, and null or ragged grids and out-of-range queries are rejected. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: build the 2D prefix table of a grid, then answer any rectangle sum in O(1). */
public final class RectanglePrefixTemplate {
    private final long[][] p;

    public RectanglePrefixTemplate(int[][] grid) {
        int rows = grid.length, cols = rows == 0 ? 0 : grid[0].length;
        p = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = grid[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
            }
        }
    }

    /** The sum of the half-open rectangle [r1, r2) x [c1, c2). An empty rectangle returns zero. */
    public long sum(int r1, int c1, int r2, int c2) {
        return p[r2][c2] - p[r1][c2] - p[r2][c1] + p[r1][c1];
    }
}
```

## Cost and limits

The build is O(m * n) in time and space, and each query is O(1). A second table over the answers of the first turns coverage questions, such as problem 2132, into the same four-corner reads. The table cannot answer online updates and cannot recover an operation without a subtraction inverse.

![Diagram: the pattern](../11-prefix-sum-and-difference-arrays/diagrams/inclusion-exclusion-rectangle-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Zero border on both axes"] --> B
 B["Build: cell + above + left - corner"] --> C
 C["Query: four corners, three additions"] --> D
 D["Inside cells count once, outside cancel"]
```

</details>


## Where it is used

The lesson [2D Prefix Sum](../11-prefix-sum-and-difference-arrays/notes/12-2d-prefix-sum.md) walks the proof, the contract and the mistakes, and practices the template on problems 1292, 3070 and 2132. The hashing chapter rows [Subarray XOR Equals K](../08-hashing/notes/09-subarray-xor-equals-k.md) and the arrays lesson [2D subarray problems](../04-arrays/notes/30-2d-subarray-problems.md) are the neighboring shapes with their own guides.
