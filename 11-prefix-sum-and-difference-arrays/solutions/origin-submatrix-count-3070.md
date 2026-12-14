# Solution: Count Submatrices with Top-Left Element and Sum Less Than k (3070)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 3070](../diagrams/rect2d-solution-3070.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every asked block starts at (0, 0)"] --> B
 B["Its sum is P[r][c] itself"] --> C
 C["Build and count in one pass"] --> D
 D["Compare in long"]
```

</details>


## Problem and contract

[Problem 3070](https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/) gives a matrix and a budget `k` and asks for the number of submatrices that contain the top-left element and whose sum is at most `k`. Official examples: `[[7, 6, 3], [6, 6, 1]]` with `k = 18` gives 4, and `[[7, 2, 9], [1, 5, 0], [2, 6, 6]]` with `k = 20` gives 6. Official constraints: `1 <= n, m <= 1000`, values from `0` to `1000`, and `1 <= k <= 10^9`.

## Approach

Every asked submatrix contains the top-left cell, so each one is the whole origin-anchored block down to its bottom-right corner, and its sum is the table value `P[r][c]` itself. No subtraction is needed anywhere in this problem: build the table and, in the same pass, count each finished entry that stays at or under `k`. The table and the budget are kept in `long`, since the grid sums reach 10^9 and the budget does too.

## Native code

```java
/** Standalone solution: the number of origin-anchored submatrices whose sum is at most k. */
public final class OriginSubmatrixCount {
    public int countSubmatrices(int[][] grid, int k) {
        int rows = grid.length, cols = grid[0].length;
        long[][] p = new long[rows + 1][cols + 1];
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = grid[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
                if (p[r + 1][c + 1] <= k) count++;
            }
        }
        return count;
    }
}
```

## Complexity

O(m * n) time and O(m * n) space for the table. The counting pass rides on the build.

## What was tested

The official examples above. Against a direct walk that re-sums every origin-anchored block, on 30000 random cases from a separate harness and on 2000 random grids inside the module tests, and on a full 1000 by 1000 grid against the main class.

## Mistakes to avoid

- Subtracting corners anyway: with one corner fixed at the origin there is nothing to subtract, and adding the query formula only invites an off-by-one.
- Counting after the build in a second pass: correct, but the entry is final the moment it is built, so one pass does both.
- Comparing in `int`: the budget reaches 10^9, which still fits an `int`, but the habit that survives the row is `long` everywhere a sum lives.
