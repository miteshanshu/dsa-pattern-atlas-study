# Solution: Island Perimeter (463)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 463](../diagrams/grid-path-exploration-solution-463.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find the first land cell"] --> B
 B["Water or outside: return 1"] --> C
 C["Seen land: return 0"] --> D
 D["Mark the cell"] --> E
 E["Add the four neighbours"]
```

</details>

## Problem and contract

[Problem 463](https://leetcode.com/problems/island-perimeter/) gives a grid where 1 is land and 0 is water, with exactly one island, and asks for its perimeter. Cells are joined horizontally and vertically, the grid is surrounded by water, and the island has no lakes. Official examples: `[[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]` gives 16, `[[1]]` gives 4 and `[[1,0]]` gives 4. Official constraints: 1 to 100 rows and columns, each value 0 or 1, and exactly one island.

## Approach

The solution looks for the first land cell and starts a search there. A call that reaches water or the outside of the grid returns 1, because that is one side of the island. A call that reaches a land cell that is already marked returns 0. Any other call marks its cell and returns the sum of the four calls for its neighbours. Every side of the island touches water or the outside, and each such side is reached by one call from the land cell that owns it, so the sum is the perimeter. The calls are `1 + 4S` for `S` land cells, and the depth can reach `S` for a long winding island, up to 10000 by the official limit. That is deep for a default stack in Java, and the tests run it on a larger one. The plain search is the one taught in the lesson. The solution relies on the guarantee of exactly one island.

## Native code

```java
/** Standalone solution: a call for a cell returns 1 when the cell is water or outside the grid, because that is one edge of the island. It returns 0 for a land cell already seen. Otherwise it marks the cell and adds the results of its four neighbours. */
public final class IslandPerimeter {
    public int islandPerimeter(int[][] grid) {
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                if (grid[i][j] == 1) return edges(grid, i, j, seen);
        return 0;
    }

    private int edges(int[][] grid, int r, int c, boolean[][] seen) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == 0) return 1;
        if (seen[r][c]) return 0;
        seen[r][c] = true;
        return edges(grid, r - 1, c, seen) + edges(grid, r, c + 1, seen) + edges(grid, r + 1, c, seen) + edges(grid, r, c - 1, seen);
    }
}
```

## Complexity

Time O(rows * cols), at most `1 + 4S` calls plus the scan for the first land cell. Space O(rows * cols) for the marks and up to `S` calls waiting.

## What was tested

The official examples above, 800 random grids of up to 9 by 9 cells with one island against the formula with the touching pairs, and a full grid of 100 by 100 and a row of 100 cells on a thread with a 64 MB stack, in the module tests, plus 6000 random grids from a separate harness (seed 1053) against the same formula. The oracle is a different method from the recursion, a count of sides and pairs, so it does not share the idea of the search. It is not a submission to an online judge.

## Mistakes to avoid

- Forgetting to mark the cell, so the calls never stop.
- Returning 1 for a land cell that is already marked, which counts a side that is shared.
- Counting the grid cells that are land instead of the sides of water.
- Starting from a water cell and getting 4 for nothing.
- Assuming the default stack holds a full grid of 100 by 100.
