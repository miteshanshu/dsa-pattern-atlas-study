# Recursive DFS

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A call is given one cell of a grid. It returns at once when the cell is outside the grid, blocked or already seen. Otherwise it marks the cell as seen and makes one call for each of its four neighbours, and the caller adds up or keeps what they return. The marks are needed because a grid has cycles, and without them the calls would go back and forth for ever. Correctness follows by induction on the number of open cells that can be reached: a call for an open cell marks exactly those cells and returns their number, because each neighbour call does the same for a smaller set.

## Recognition clues, uses and preconditions

Choose this when the question is about everything that can be reached from a cell, such as the size of a region, a path, the sides of an island or the border of a component. A call can return a number, keep cells in a list, or return a stored best value as in problem 329. The preconditions are a small enough depth for the stack, since the calls can be as deep as the number of cells, and a rule for which cells are open. If the depth is too large, use a loop with a stack or a queue, which gives the same regions. If the shortest path is asked for, use a breadth-first search. The guide [DFS Recursion](dfs-recursion.md) covers the same walk on trees, where no marks are needed. For scanning a grid without recursion see [Matrix traversal](matrix-traversal.md) and [Nested grid scans](nested-grid-scans.md).

## Implementation contract

The template counts the open cells, the cells with the value 1, that are connected to a given cell by moves up, right, down and left. It returns 0 when the given cell is not open. It throws `IllegalArgumentException` for an empty grid or a cell outside the grid. It does not change the grid, and it keeps its marks in a separate array. It is recursive, so a region that is deeper than the stack throws `StackOverflowError`. The tests compare it with a loop that uses a stack and with a breadth-first search.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: recursive depth-first search on a grid. A call is given one cell. It returns at once when the cell is outside the grid, is blocked or has been seen. Otherwise it marks the cell as seen and makes one call for each of its four neighbours. The value a call returns is added up by its caller. */
public final class RecursiveDfsTemplate {
    private RecursiveDfsTemplate() { }

    /** The number of open cells (value 1) connected to the cell (row, col) by moves up, right, down and left. It is 0 when the cell is blocked. */
    public static int regionSize(int[][] grid, int row, int col) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) throw new IllegalArgumentException("empty grid");
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) throw new IllegalArgumentException("cell outside the grid");
        return explore(grid, row, col, new boolean[grid.length][grid[0].length]);
    }

    private static int explore(int[][] grid, int r, int c, boolean[][] seen) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return 0;
        if (grid[r][c] != 1 || seen[r][c]) return 0;
        seen[r][c] = true;
        return 1 + explore(grid, r - 1, c, seen) + explore(grid, r, c + 1, seen) + explore(grid, r + 1, c, seen) + explore(grid, r, c - 1, seen);
    }
}
```

## Cost and limits

A region of `S` open cells makes `1 + 4S` calls and the work is linear in `S`. The calls waiting at one time are at most `S + 1`, so space is linear in `S`, plus the marks. A full grid of 100 by 100 needs about 10000 calls waiting at once. The memoised form for problem 329 trades the marks for a table of results and makes at most 5 calls for each cell. The related guide [Recursion stack analysis](recursion-stack-analysis.md) treats the depth of the calls.

![Diagram: the pattern](../12-recursion/diagrams/recursive-dfs-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call for one cell"] --> B
 B["Outside, blocked or seen: return"] --> C
 C["Mark the cell as seen"] --> D
 D["Call for the four neighbours"] --> E
 E["Add up or keep what they return"]
```

</details>

## Where it is used

The lesson [Grid Path Exploration](../12-recursion/notes/15-grid-path-exploration.md) walks the proof, the contract and the mistakes. Problems 463, 1034 and 329 of the practice set use a returned count of sides, a list of border cells coloured after the walk, and a table of results. The technique name Recursive DFS is also listed for other rows of the source, so this guide is the first lesson on it and not the last word.
