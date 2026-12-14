[Queue](../README.md) | [Repository root](../../README.md)

# 1368. Minimum Cost to Make at Least One Valid Path in a Grid

## What the problem asks

Every cell of a grid holds a sign pointing right, left, down or up, and a path follows those signs from the top left cell. A sign can be changed at a cost of one, and the question is the fewest changes that give the grid at least one path from the top left cell to the bottom right one.

The official contract is at https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/ and its examples answer `3`, `0` and `1`.

## Three hints, in order

- Number the cells row by row, and give each of the four moves a cost: zero when the cell's own sign points that way and one otherwise.
- Keep a distance per cell and a settled flag, and put an improved cell at the front of a deque when the move was free and at the back when it cost one.
- Skip a cell that is already settled when it comes out of the deque, because a free road can have found it after it was queued.

## The solution

```java
    public static int minCost(int[][] grid) {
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
            for (int sign : row) {
                if (sign < 1 || sign > 4) {
                    throw new IllegalArgumentException("a sign points one of four ways");
                }
            }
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
            for (int sign = 1; sign <= 4; sign++) {
                int nextRow = row + (sign == 3 ? 1 : sign == 4 ? -1 : 0);
                int nextCol = col + (sign == 1 ? 1 : sign == 2 ? -1 : 0);
                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                    continue;
                }
                int next = nextRow * cols + nextCol;
                if (settled[next]) {
                    continue;
                }
                int cost = grid[row][col] == sign ? 0 : 1;
                int candidate = distance[cell] + cost;
                if (candidate >= distance[next]) {
                    continue;
                }
                distance[next] = candidate;
                if (cost == 0) {
                    frontier.pushFront(next);
                } else {
                    frontier.pushBack(next);
                }
            }
        }
        return distance[rows * cols - 1];
    }
```

The walk reads the four directions from each settled cell, charges nothing for the one the sign points at and one for the other three, and answers the distance of the last cell. The skip on a settled cell is what makes the entry that a cheaper road overtook harmless, and the front push is what keeps a free move in the same layer.

## What it costs

- One settle per cell and four moves read per settled cell, so the walk is linear in the cells.
- One distance, one flag and one deque entry per cell.
- No sort and no heap, because no move costs more than one.

## What the tests check

- All three official examples, which answer 3, 0 and 1.
- A grid of one cell, which answers 0, and a two by two grid whose only route needs one change, which answers 1.
- A sign of zero, a sign of five, a ragged grid, an empty grid and a null row, all refused.
- The agreement with a plain sweep on a hundred and twenty random grids.

![Diagram: read the arrow, then pay to turn](../diagrams/zob-solution-1368.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the arrow"]
 A --> B["Free step forward"]
 B --> C["One to turn a sign"]
```

</details>
