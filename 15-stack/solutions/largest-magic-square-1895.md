[Stack](../README.md) | [Repository root](../../README.md)

# 1895 Largest Magic Square

## What the problem asks

A grid of integers, and the answer is the side of the largest square in which every row sum, every column sum and both diagonal sums are equal. The integers do not have to be distinct, and every single cell is a magic square of side one. The official statement is at https://leetcode.com/problems/largest-magic-square/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A square is fixed by its top left corner and its side, so the search is over corners and sides, and the largest side is worth trying first.

</details>

<details>
<summary>Hint two</summary>

A row sum or a column sum inside the square is one subtraction once every row and every column carries a prefix sum, so checking a square costs its side rather than its area.

</details>

<details>
<summary>Hint three</summary>

The two diagonals have no prefix sum worth keeping, so they are summed plainly over the side, which is the same order of work as the rows and columns.

</details>

## The solution

The prefix sums are built once for rows and once for columns, then the sides are tried from the largest down.

```java
    public static int largestMagicSquare(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] rowSum = new int[rows][cols + 1];
        int[][] colSum = new int[rows + 1][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                rowSum[r][c + 1] = rowSum[r][c] + grid[r][c];
            }
        }
        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) {
                colSum[r + 1][c] = colSum[r][c] + grid[r][c];
            }
        }
        for (int side = Math.min(rows, cols); side > 1; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    int target = rowSum[r][c + side] - rowSum[r][c];
                    boolean magic = true;
                    for (int i = 0; i < side && magic; i++) {
                        if (rowSum[r + i][c + side] - rowSum[r + i][c] != target) {
                            magic = false;
                        } else if (colSum[r + side][c + i] - colSum[r][c + i] != target) {
                            magic = false;
                        }
                    }
                    int down = 0;
                    int up = 0;
                    for (int i = 0; i < side; i++) {
                        down += grid[r + i][c + i];
                        up += grid[r + i][c + side - 1 - i];
                    }
                    if (magic && down == target && up == target) {
                        return side;
                    }
                }
            }
        }
        return 1;
    }
```

The target is the first row's sum, and every other row, every column and both diagonals are compared against it.

## Complexity

The prefix sums cost the number of cells, and each candidate square costs its side, so the whole search is bounded by the number of cells times the smaller side, with the grid itself and two prefix grids as space.

## Where it goes wrong

- Comparing only the rows, which accepts a square whose columns disagree.
- Summing the diagonals from the wrong corner, which reads the anti-diagonal as the main one.
- Building the prefix sums per square instead of once, which loses the whole saving.
- Starting the side at one, which finds a square but not the largest.
- Returning zero for a grid that has no square of side two, when every single cell is already a magic square.

![Diagram: Prefix sums per row](../diagrams/mr-solution-1895.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix sums per row"]
 A --> B["Then columns and diagonals"]
 B --> C["The largest side first"]
```

</details>

