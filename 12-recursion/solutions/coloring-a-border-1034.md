# Solution: Coloring A Border (1034)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1034](../diagrams/grid-path-exploration-solution-1034.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the given cell"] --> B
 B["Mark it as seen"] --> C
 C["Look at four neighbours"] --> D
 D["Outside or other value: border"] --> E
 E["Unseen same value: call for it"]
```

</details>

## Problem and contract

[Problem 1034](https://leetcode.com/problems/coloring-a-border/) gives a grid of colours and a cell with a new colour, and asks to colour the border of the connected component of that cell and return the grid. Two squares are in the same component if they have the same colour and are adjacent in the four directions. The border is every square of the component that touches a square outside the component or is on the boundary of the grid. Official examples: `[[1,1],[1,2]]` with cell (0,0) and colour 3 gives `[[3,3],[3,2]]`, `[[1,2,2],[2,3,2]]` with cell (0,1) and colour 3 gives `[[1,3,3],[2,3,3]]`, and the grid of nine 1s with cell (1,1) and colour 2 gives `[[2,2,2],[2,1,2],[2,2,2]]`. Official constraints: 1 to 50 rows and columns, values and colour from 1 to 1000, and a cell inside the grid.

## Approach

The call for a cell marks it as seen and looks at its four neighbours. A neighbour that is outside the grid or has another value makes the cell a border cell. A neighbour with the same value that is not yet seen gets a call. When the loop is done, a border cell is added to a list. After the first call returns, every cell of the list gets the new colour. The colouring waits because a cell coloured early would look like a different colour to a neighbour that looks at it later, and that neighbour would be wrongly called a border cell. The solution changes the grid it is given and returns it. The depth is at most 2500 by the official limit, and the tests run the deepest case on a larger stack.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call visits the connected cells of the starting colour and keeps the cells that are on the border in a list. The colouring happens after the walk, because a cell coloured early would look like a different colour to its neighbours. */
public final class ColoringBorder {
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int m = grid.length, n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        List<int[]> border = new ArrayList<>();
        visit(grid, row, col, grid[row][col], seen, border);
        for (int[] cell : border) grid[cell[0]][cell[1]] = color;
        return grid;
    }

    private void visit(int[][] grid, int r, int c, int old, boolean[][] seen, List<int[]> border) {
        seen[r][c] = true;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        boolean edge = false;
        for (int d = 0; d < 4; d++) {
            int a = r + dr[d], b = c + dc[d];
            if (a < 0 || b < 0 || a >= grid.length || b >= grid[0].length || grid[a][b] != old) {
                edge = true;
            } else if (!seen[a][b]) {
                visit(grid, a, b, old, seen, border);
            }
        }
        if (edge) border.add(new int[] {r, c});
    }
}
```

## Complexity

Time O(rows * cols), one call per cell of the component and four looks in each. Space O(rows * cols) for the marks, the list and the calls.

## What was tested

The official examples above, 800 random grids of up to 8 by 8 cells with values from 1 to 3 against a breadth-first search on a copy, and a grid of 50 by 50 cells of one value, which has 196 border cells, on a thread with a 64 MB stack, in the module tests, plus 6000 random grids from a separate harness (seed 1053) against the same queue. The oracle is a different traversal, but it uses the same rule for the border, so it checks the walk and not the rule. It is not a submission to an online judge.

## Mistakes to avoid

- Colouring a cell during the walk.
- Forgetting that the boundary of the grid counts as a border.
- Colouring the whole component and not only its border.
- Comparing the neighbour with the new colour and not with the old value.
- Forgetting the marks, so the calls never stop.
- Expecting the input grid to stay as it was.
