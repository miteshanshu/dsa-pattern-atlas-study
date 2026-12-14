[Queue](../README.md) | [Repository root](../../README.md)

# 2290. Minimum Obstacle Removal to Reach Corner

## What the problem asks

A grid holds empty cells and obstacles, and a path moves up, down, left or right. Entering an obstacle means removing it, and the question is the fewest obstacles to remove so that a path joins the top left corner to the bottom right one.

The official contract is at https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/ and its examples answer `2` and `0`.

## Three hints, in order

- Charge every move by the cell it enters, so an empty cell is free and an obstacle costs one.
- Run the same deque walk from the top left corner, and settle a cell the first time it comes out of the front.
- Do not reach for a heap: the board can hold a hundred thousand cells, and every step costs at most one.

## The solution

```java
    public static int minimumObstacles(int[][] grid) {
        if (grid == null || grid.length == 0) {
            throw new IllegalArgumentException("a grid has at least one row");
        }
        int rows = grid.length;
        int cols = grid[0] == null ? 0 : grid[0].length;
        if (cols == 0) {
            throw new IllegalArgumentException("a row has at least one cell");
        }
        for (int[] row : grid) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException("every row has the same length");
            }
            for (int cell : row) {
                if (cell != 0 && cell != 1) {
                    throw new IllegalArgumentException("a cell is empty or an obstacle");
                }
            }
        }
        if (grid[0][0] != 0 || grid[rows - 1][cols - 1] != 0) {
            throw new IllegalArgumentException("both corners are empty cells");
        }
        int[] distance = new int[rows * cols];
        java.util.Arrays.fill(distance, UNKNOWN);
        boolean[] settled = new boolean[rows * cols];
        ZeroOneDeque frontier = new ZeroOneDeque();
        distance[0] = 0;
        frontier.pushFront(0);
        while (!frontier.isEmpty()) {
            int cell = frontier.popFront();
            if (settled[cell]) {
                continue;
            }
            settled[cell] = true;
            int row = cell / cols;
            int col = cell % cols;
            if (row > 0) {
                relax(distance, settled, frontier, grid, cell, cell - cols, row - 1, col, cols);
            }
            if (row + 1 < rows) {
                relax(distance, settled, frontier, grid, cell, cell + cols, row + 1, col, cols);
            }
            if (col > 0) {
                relax(distance, settled, frontier, grid, cell, cell - 1, row, col - 1, cols);
            }
            if (col + 1 < cols) {
                relax(distance, settled, frontier, grid, cell, cell + 1, row, col + 1, cols);
            }
        }
        return distance[rows * cols - 1];
    }

    private static void relax(int[] distance, boolean[] settled, ZeroOneDeque frontier, int[][] grid,
            int cell, int next, int nextRow, int nextCol, int cols) {
        if (settled[next]) {
            return;
        }
        int cost = grid[nextRow][nextCol];
        int candidate = distance[cell] + cost;
        if (candidate >= distance[next]) {
            return;
        }
        distance[next] = candidate;
        if (cost == 0) {
            frontier.pushFront(next);
        } else {
            frontier.pushBack(next);
        }
    }
```

The walk charges the cell it enters rather than the cell it leaves, which is why the four moves are written out one at a time instead of as a loop over directions. The helper is the same relaxation the lesson's walk performs: skip a settled cell, skip a move that does not improve, and push at the front for a free cell and at the back for an obstacle.

## What it costs

- One settle per cell and four moves read per settled cell, so the walk is linear in the cells.
- One distance, one flag and one deque entry per cell.
- No heap, which matters at the largest boards the problem allows.

## What the tests check

- Both official examples, which answer 2 and 0.
- A board of one cell, which answers 0, and a two by two board whose only route crosses one obstacle, which answers 1.
- A blocked start, a blocked end, a cell holding two, an empty board and a null board, all refused.
- The agreement with a plain sweep on a hundred and twenty random boards.

![Diagram: a free cell, an obstacle, the fewest removed](../diagrams/zob-solution-2290.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An empty cell is free"]
 A --> B["An obstacle costs one"]
 B --> C["Fewest walls removed"]
```

</details>
