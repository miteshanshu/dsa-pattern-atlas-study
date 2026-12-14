[Stack](../README.md) | [Repository root](../../README.md)

# 1277 Count Square Submatrices with All Ones

## What the problem asks

A matrix of zeros and ones, and the answer is the number of square submatrices whose every cell is one. The official statement is at https://leetcode.com/problems/count-square-submatrices-with-all-ones/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A square is fixed by its bottom right corner and its side, so every cell can be asked for the largest square that ends there.

</details>

<details>
<summary>Hint two</summary>

A square of side k ending at a cell needs a square of side k minus one ending at each of the three neighbours above, to the left and above left, so the side at a cell is one more than the smallest of those three.

</details>

<details>
<summary>Hint three</summary>

That side is also the number of squares ending at the cell, because every smaller side ends there too, so the answer is the sum of the sides over the whole grid in one pass.

</details>

## The solution

The pass keeps a side per cell with a padded border of zeros and adds the side as it goes.

```java
    public static int countSquares(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] side = new int[rows + 1][cols + 1];
        int total = 0;
        for (int r = 1; r <= rows; r++) {
            for (int c = 1; c <= cols; c++) {
                if (matrix[r - 1][c - 1] == 1) {
                    side[r][c] = 1 + Math.min(side[r - 1][c], Math.min(side[r][c - 1], side[r - 1][c - 1]));
                    total += side[r][c];
                }
            }
        }
        return total;
    }
```

The padded row and column are what remove the boundary checks: a cell on the edge reads zeros outside the grid and so has a side of one at most.

## Complexity

One pass over the grid, so the time is the number of cells and the space is the grid plus one row and one column.

## Where it goes wrong

- Counting only the largest square per cell instead of every side that ends there.
- Taking the largest of the three neighbours, which counts squares that are not all ones.
- Forgetting the padded border, which makes the edge cells read out of bounds or lose their side of one.
- Reusing a single row of sides without keeping the previous row's values, which mixes two rows.
- Adding the side before checking the cell, which counts squares over a zero.

![Diagram: Each cell is a corner](../diagrams/lr-solution-1277.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each cell is a corner"]
 A --> B["Three neighbours bound it"]
 B --> C["One plus the smallest"]
 C --> D["Sum every cell"]
```

</details>

