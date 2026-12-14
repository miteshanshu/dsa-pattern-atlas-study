[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2328. Number of Increasing Paths in a Grid

Hard. A path may start at any cell and may move to a neighbour only when that neighbour holds a larger value. The answer is how many such paths there are, modulo one thousand million and seven.

## The solution

The answer for a cell is one, for the path that starts and ends there, plus the answers of its larger neighbours. The table keeps the answer of each cell, so a cell is solved once and every later path that reaches it reads the stored number instead of walking again.

The modulo is applied at every addition, so the numbers stay small. The walk moves only to larger neighbours, which means it can never return to a cell, and that is why the table needs no visited matrix: the value rule does the work the mark does in the maze.

## What it costs

Each cell is solved once and looks at four neighbours, so the work is linear in the number of cells and the memory is one number per cell plus the recursion. The depth is at most the number of cells.

## How it relates to the row

This is the row's count form with a table added. The lesson's count form walks the same path more than once when two routes meet; this one remembers the answer and stops when the table is full. The value rule replaces the wall rule, and the table replaces the visited matrix.

![Diagram: Increasing paths](../diagrams/rat-in-a-maze-solution-2328.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Answer for one cell"] --> B["One for the cell alone"]
 B --> C["Add each larger neighbour"]
 C --> D["Store the answer in the table"]
 D --> E["Sum every cell"]
```

</details>

## The accepted source

```java
class Solution {
    private static final int MODULO = 1_000_000_007;
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int countPaths(int[][] grid) {
        long[][] kept = new long[grid.length][grid[0].length];
        long total = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                total = (total + count(grid, row, column, kept)) % MODULO;
            }
        }
        return (int) total;
    }

    private long count(int[][] grid, int row, int column, long[][] kept) {
        if (kept[row][column] != 0) {
            return kept[row][column];
        }
        long total = 1;
        for (int[] step : STEPS) {
            int nextRow = row + step[0];
            int nextColumn = column + step[1];
            if (nextRow < 0 || nextRow >= grid.length || nextColumn < 0 || nextColumn >= grid[0].length) {
                continue;
            }
            if (grid[nextRow][nextColumn] > grid[row][column]) {
                total = (total + count(grid, nextRow, nextColumn, kept)) % MODULO;
            }
        }
        kept[row][column] = total;
        return total;
    }
}
```
