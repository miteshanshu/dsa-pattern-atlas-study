# Solution: Longest Increasing Path in a Matrix (329)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 329](../diagrams/grid-path-exploration-solution-329.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Try every cell as a start"] --> B
 B["Result already stored? return it"] --> C
 C["Best path is at least 1"] --> D
 D["Call for larger neighbours"] --> E
 E["Store the best result"]
```

</details>

## Problem and contract

[Problem 329](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) gives a matrix of integers and asks for the length of the longest increasing path. From each cell you can move left, right, up or down, but not diagonally and not outside the matrix. Official examples: `[[9,9,4],[6,6,8],[2,1,1]]` gives 4 with the path 1, 2, 6, 9, `[[3,4,5],[3,2,6],[2,2,1]]` gives 4 with the path 3, 4, 5, 6, and `[[1]]` gives 1. Official constraints: 1 to 200 rows and columns, and values from 0 to 2^31 - 1.

## Approach

A call for a cell returns the length of the longest increasing path that starts there. If it is stored, the call returns it. Otherwise the result is 1 plus the best result among the neighbours with a strictly larger value, or 1 if there is no such neighbour. The call stores the result and returns it. A path can never return to a cell, because the values only grow, so no seen marks are needed. The table is what makes the search fast. Without it a cell is worked out again by every path that reaches it, and the 9 by 9 grid of the ledger makes 184655 calls instead of 225. With it, each cell is worked out once and makes at most four calls. The answer is the largest result over all cells. This is memoised recursion and not the plain search of the lesson. The depth is at most 40000 by the official limit, and the tests run the longest snake on a larger stack.

## Native code

```java
/** Standalone solution: a call for a cell returns the length of the longest increasing path that starts there. It is one more than the best result among the neighbours with a larger value, and it is stored, so a cell is worked out once. A path can never return to a cell, because the values only grow, so no seen marks are needed. */
public final class LongestIncreasingPath {
    public int longestIncreasingPath(int[][] matrix) {
        int[][] memo = new int[matrix.length][matrix[0].length];
        int best = 0;
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[0].length; j++)
                best = Math.max(best, from(matrix, i, j, memo));
        return best;
    }

    private int from(int[][] a, int r, int c, int[][] memo) {
        if (memo[r][c] != 0) return memo[r][c];
        int best = 1;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        for (int d = 0; d < 4; d++) {
            int x = r + dr[d], y = c + dc[d];
            if (x >= 0 && y >= 0 && x < a.length && y < a[0].length && a[x][y] > a[r][c]) best = Math.max(best, 1 + from(a, x, y, memo));
        }
        memo[r][c] = best;
        return best;
    }
}
```

## Complexity

Time O(rows * cols), at most 5 calls for each cell. Space O(rows * cols) for the table and up to that many calls waiting.

## What was tested

The official examples above, ties such as a grid of equal values, the values 0 and 2147483647 in one row, 800 random grids of up to 8 by 8 cells against a loop over the cells in order of value, and a snake of 200 by 200 cells with answer 40000 on a thread with a 64 MB stack, in the module tests, plus 6000 random grids from a separate harness (seed 1053) against the same loop. The oracle is a different method from the recursion. It is not a submission to an online judge.

## Mistakes to avoid

- Using seen marks that are never removed, which cuts paths that another start needs.
- Using a larger or equal comparison, which allows a path that stays level.
- Forgetting the table, so the time grows with the number of paths.
- Storing the result before the neighbours are done.
- Taking the result of the start cell and not the largest result over all cells.
- Assuming the default stack holds 40000 calls.
