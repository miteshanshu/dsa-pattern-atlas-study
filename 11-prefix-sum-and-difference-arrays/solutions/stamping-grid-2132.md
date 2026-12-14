# Solution: Stamping the Grid (2132)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2132](../diagrams/rect2d-solution-2132.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Clear start: stamp rectangle sums to 0"] --> B
 B["Table one answers every start"] --> C
 C["Cell covered: a clear start in its window"] --> D
 D["Table two answers every cell"]
```

</details>


## Problem and contract

[Problem 2132](https://leetcode.com/problems/stamping-the-grid/) gives a binary grid and a stamp of `stampHeight x stampWidth`, and asks whether stamps can cover every empty cell without covering an occupied one, with unlimited overlapping stamps that stay inside the grid. Official examples: five rows of `1 0 0 0` with a `4 x 3` stamp give `true`, and the 4 by 4 diagonal with a `2 x 2` stamp gives `false`. Official constraints: `1 <= m, n <= 10^5` with `1 <= m * n <= 2 * 10^5`, and stamp sides from `1` to `10^5`.

## Approach

Two passes of the row's proof. A stamp may start at `(r, c)` exactly when its `h x w` rectangle sums to zero, and the first table answers every candidate start in one query. An empty cell `(x, y)` is covered exactly when some clear start lies in rows `[x - h + 1, x]` and columns `[y - w + 1, y]`, clipped to the legal starts, and that window is a rectangle over the grid of clear starts, so a second table over that grid answers every cell in one query. When the stamp is larger than the grid no start exists, and the answer is whether every cell is occupied. This solution uses no difference array: coverage is a rectangle count over starts, nothing more.

## Native code

```java
/** Standalone solution: two passes of inclusion-exclusion, one for clear stamp positions and one for coverage. */
public final class StampingGrid {
    public boolean possibleToStamp(int[][] grid, int stampHeight, int stampWidth) {
        int rows = grid.length, cols = grid[0].length;
        long[][] p = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = grid[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
            }
        }
        if (stampHeight > rows || stampWidth > cols) return p[rows][cols] == rows * (long) cols;
        int[][] can = new int[rows][cols];
        for (int r = 0; r + stampHeight <= rows; r++) {
            for (int c = 0; c + stampWidth <= cols; c++) {
                long sum = p[r + stampHeight][c + stampWidth] - p[r][c + stampWidth]
                        - p[r + stampHeight][c] + p[r][c];
                if (sum == 0) can[r][c] = 1;
            }
        }
        long[][] q = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                q[r + 1][c + 1] = can[r][c] + q[r][c + 1] + q[r + 1][c] - q[r][c];
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) continue;
                int r1 = Math.max(0, r - stampHeight + 1), r2 = Math.min(r, rows - stampHeight);
                int c1 = Math.max(0, c - stampWidth + 1), c2 = Math.min(c, cols - stampWidth);
                long cover = q[r2 + 1][c2 + 1] - q[r1][c2 + 1] - q[r2 + 1][c1] + q[r1][c1];
                if (cover == 0) return false;
            }
        }
        return true;
    }
}
```

## Complexity

O(m * n) time and O(m * n) space: two builds and one check per cell.

## What was tested

The official examples above. Against a direct walk that places a stamp on every clear position and marks covered cells by hand, on 30000 random cases from a separate harness and on 2000 random grids inside the module tests, including stamps larger than the grid, and on a 1 by 200000 row and a 200000 by 1 column against the main class.

## Mistakes to avoid

- Marking coverage cell by cell for every clear start: at the limits that is the quadratic shape the tables remove.
- Checking only that some stamp fits somewhere: every empty cell needs its own covering start.
- Forgetting the oversized stamp: when `h > m` or `w > n` there is no legal start, and the only way to succeed is a grid with no empty cell.
