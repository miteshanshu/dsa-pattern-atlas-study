# Solution: Maximum Side Length of a Square with Sum Less than or Equal to Threshold (1292)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1292](../diagrams/rect2d-solution-1292.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build the table once"] --> B
 B["Try sides from min(m, n) down"] --> C
 C["First fitting side ends the search"] --> D
 D["No fit: answer 0"]
```

</details>


## Problem and contract

[Problem 1292](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/) gives a matrix and a threshold and asks for the side of the largest square whose sum is at most the threshold, or `0` when no cell fits. Official examples: three copies of the row `1 1 3 2 4 3 2` with threshold `4` give 2, and five rows of `2 2 2 2 2` with threshold `1` give 0. Official constraints: `1 <= m, n <= 300`, values from `0` to `10^4`, threshold from `0` to `10^5`.

## Approach

A square is a rectangle with equal sides, so the table answers every candidate in one four-corner query. Try the sides from `min(m, n)` down to `1`; the first side with a fitting square anywhere is the largest, and the search ends there. If no side fits, the answer is `0`. The table stays in `long`: a 300 by 300 grid of values near 10^4 sums near 10^9.

## Native code

```java
/** Standalone solution: the side of the largest square whose sum is at most threshold, from a 2D prefix table. */
public final class SquareUnderThreshold {
    public int maxSideLength(int[][] mat, int threshold) {
        int rows = mat.length, cols = mat[0].length;
        long[][] p = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = mat[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
            }
        }
        for (int side = Math.min(rows, cols); side >= 1; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    long sum = p[r + side][c + side] - p[r][c + side] - p[r + side][c] + p[r][c];
                    if (sum <= threshold) return side;
                }
            }
        }
        return 0;
    }
}
```

## Complexity

O(m * n * min(m, n)) time in the worst case, one query per candidate square, and O(m * n) space for the table.

## What was tested

The official examples above. Against a direct walk that re-sums every square, on 30000 random cases from a separate harness and on 2000 random grids inside the module tests, and on a full 300 by 300 grid against the main class.

## Mistakes to avoid

- Returning the first fit found while scanning sides upward: the question asks the largest side, so the scan starts at the top.
- Re-summing each square cell by cell: at 300 by 300 that is the difference between finishing and not.
- Forgetting the `0` answer: a grid whose cheapest single cell already exceeds the threshold has no fitting square.
