# Solution: Triangle (120)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 120](../diagrams/repeated-states-solution-120.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["State: a row and a column"] --> B
 B["Last row: return the cell"] --> C
 C["Table has it: return it"] --> D
 D["Cell plus the smaller of two below"] --> E
 E["Store, start at the top"]
```

</details>

## Problem and contract

[Problem 120](https://leetcode.com/problems/triangle/) gives a triangle of rows and asks for the smallest sum of a path from the top to the bottom, where a step goes to the same index or the next index of the row below. Official examples: the triangle 2 / 3 4 / 6 5 7 / 4 1 8 3 gives 11 and the triangle -10 gives -10. Official constraints: 1 to 200 rows, row i has i + 1 values, and values from -10000 to 10000. The follow up asks for O(n) extra space.

## Approach

A call is given a row and a column and returns the smallest sum of a path from that cell to the last row. In the last row it returns the value. Otherwise it returns the value plus the smaller answer of the cells below at the same column and the next column. The answers are stored, and the empty mark is the largest int, which no sum can reach, since the sums are at most 2000000 in size. By induction on the number of rows that are left, a call returns the smallest sum, since every path from the cell goes through one of the two cells below. This solution uses a table of O(n squared) and does not solve the follow up.

## Native code

```java
import java.util.List;

/** Standalone solution: a call is the state (row, column) and returns the smallest sum of a path from that cell down to the last row. It adds the cell to the smaller answer of the two cells below, and each state is solved once. */
public final class TriangleMinPath {
    public int minimumTotal(List<List<Integer>> triangle) {
        int rows = triangle.size();
        int[][] memo = new int[rows][rows];
        for (int[] row : memo) java.util.Arrays.fill(row, Integer.MAX_VALUE);
        return best(triangle, 0, 0, memo);
    }

    private int best(List<List<Integer>> t, int r, int c, int[][] memo) {
        if (memo[r][c] != Integer.MAX_VALUE) return memo[r][c];
        int here = t.get(r).get(c);
        if (r == t.size() - 1) return memo[r][c] = here;
        return memo[r][c] = here + Math.min(best(t, r + 1, c, memo), best(t, r + 1, c + 1, memo));
    }
}
```

## Complexity

Time O(n squared) for `n` rows, which is 20100 states at 200 rows. Space O(n squared) for the table and O(n) for the calls.

## What was tested

The official examples above, 800 random triangles of 1 to 12 rows against every path, a triangle of 200 rows of -10000 that gives -2000000, and a triangle of 200 rows with a zero left edge that gives 0, in the module tests, plus 6000 random triangles from a separate harness (seed 1056) against every path. No online verdict is claimed.

## Mistakes to avoid

- Using 0 as the empty mark, since a sum can be 0.
- Going to the column i - 1 and not to the column i + 1.
- Storing the answer before the two cells below are done.
- Taking the smaller of the two values instead of the smaller of the two answers.
- Forgetting the last row, so the call reads a row that does not exist.
