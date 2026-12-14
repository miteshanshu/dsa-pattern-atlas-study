[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1293. Shortest Path in a Grid with Obstacles Elimination

Hard. The grid holds empty cells and walls, and at most k walls may be walked through. The answer is the fewest steps from the top left cell to the bottom right cell, or minus one when no path exists.

## The solution

A queue holds states, and a state is a cell together with the walls still available and the steps taken. For each cell the search keeps the most walls that ever reached it, so a state is dropped when a better one has already arrived. The first state to reach the goal carries the fewest steps, because the queue is walked in order of steps.

There is no mark and no undo. The state that has to be remembered is the walls left, which is a number and not a set of cells, so the search never needs to know which cells a path used.

## What it costs

The work is the number of states the queue can hold, which is the number of cells times the walls available, and the memory is one number per cell plus the queue. The recursion is not used.

## How it relates to the row

This is the row's walk with a different state. The lesson remembers which cells the word stands on and clears that memory on the way out; this remembers how many walls are left and never needs to clear it, because a state is a value and two paths that arrive with the same walls left are the same state.

![Diagram: Obstacle elimination](../diagrams/word-search-solution-1293.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start with k walls"] --> B["Step to a neighbour"]
 B --> C["A wall spends one"]
 C --> D["Keep the most walls left"]
 D --> E["First arrival at the goal"]
```

</details>

## The accepted source

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int shortestPath(int[][] grid, int k) {
        int rows = grid.length;
        int columns = grid[0].length;
        int[][] best = new int[rows][columns];
        for (int[] row : best) {
            java.util.Arrays.fill(row, -1);
        }
        Deque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {0, 0, k, 0});
        best[0][0] = k;
        while (!open.isEmpty()) {
            int[] state = open.poll();
            if (state[0] == rows - 1 && state[1] == columns - 1) {
                return state[3];
            }
            for (int[] move : STEPS) {
                int row = state[0] + move[0];
                int column = state[1] + move[1];
                if (row < 0 || row >= rows || column < 0 || column >= columns) {
                    continue;
                }
                int left = state[2] - grid[row][column];
                if (left < 0 || left <= best[row][column]) {
                    continue;
                }
                best[row][column] = left;
                open.add(new int[] {row, column, left, state[3] + 1});
            }
        }
        return -1;
    }
}
```
