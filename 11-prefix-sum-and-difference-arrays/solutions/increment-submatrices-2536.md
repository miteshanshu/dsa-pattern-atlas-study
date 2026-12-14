# Solution: Increment Submatrices by One (2536)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2536](../diagrams/diff2d-solution-2536.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four marks per query"] --> B
 B["One extra row and column"] --> C
 C["2D prefix walk rebuilds every cell"] --> D
 D["The grid is the answer"]
```

</details>


## Problem and contract

[Problem 2536](https://leetcode.com/problems/increment-submatrices-by-one/) gives `n` and queries, each adding one to its inclusive submatrix, and asks for the final `n x n` matrix. Official examples: `n = 3` with queries `[[1, 1, 2, 2], [0, 0, 1, 1]]` gives `[[1, 1, 0], [1, 2, 1], [0, 1, 1]]`, and `n = 2` with the single query `[[0, 0, 1, 1]]` gives `[[1, 1], [1, 1]]`. Official constraints: `1 <= n <= 500`, `1 <= queries.length <= 10^4`, each query an inclusive rectangle inside the matrix.

## Approach

This is the batch itself. Each query writes four marks into a difference grid of `n + 1` rows and columns: `+1` at the two start corners and `-1` at the two stop corners, one past the rectangle on each axis. After the batch, one inclusive 2D prefix walk rebuilds every cell as the sum of every mark above and to its left, and the grid is the answer. Ten thousand queries over one cell reach a value of 10^4, which fits an `int`, so the returned matrix is `int` as the judge expects; the class keeps the same computation in `long` for the general batch.

## Native code

```java
/** Standalone solution: the matrix after every query, from a 2D difference array rebuilt by one prefix sum. */
public final class IncrementSubmatrices {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] diff = new int[n + 1][n + 1];
        for (int[] q : queries) {
            diff[q[0]][q[1]]++;
            diff[q[0]][q[3] + 1]--;
            diff[q[2] + 1][q[1]]--;
            diff[q[2] + 1][q[3] + 1]++;
        }
        int[][] mat = new int[n][n];
        for (int r = 0; r < n; r++) {
            int run = 0;
            for (int c = 0; c < n; c++) {
                run += diff[r][c];
                mat[r][c] = run + (r > 0 ? mat[r - 1][c] : 0);
            }
        }
        return mat;
    }
}
```

## Complexity

O(n^2 + q) time for the batch, the walk and the readout, and O(n^2) space for the marks.

## What was tested

The official examples above. Against a direct walk that increments every painted cell, on 30000 random cases from a separate harness and on 2000 random batches inside the module tests, and on a full 500 by 500 matrix with 10^4 queries against the main class.

## Mistakes to avoid

- Dropping the fourth mark: `(r2 + 1, c2 + 1)` carries `+1` back, and without it every cell past both boundaries is short by one.
- Painting the cells query by query: at 10^4 queries over a 500 by 500 matrix that is up to 2.5 * 10^9 cell writes.
- Ending the rectangle at `r2` or `c2`: the stop marks sit one past the inclusive end on each axis.
