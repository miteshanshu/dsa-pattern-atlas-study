[Stack](../README.md) | [Repository root](../../README.md)

# 1139 Largest 1-Bordered Square

## What the problem asks

A grid of zeros and ones, and the answer is the number of cells in the largest square subgrid whose border is all ones. The inside of the square may hold anything. The official statement is at https://leetcode.com/problems/largest-1-bordered-square/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Only the border matters, so a square is fixed by its top left corner and its side, and the four sides are four runs of ones.

</details>

<details>
<summary>Hint two</summary>

Two passes give the run of ones to the right of every cell and the run of ones below every cell, so the four runs at the corners of a candidate square are four lookups.

</details>

<details>
<summary>Hint three</summary>

Try the largest side first and return the first square whose four runs all reach the side, because no larger side can exist once a smaller one is found.

</details>

## The solution

The two passes fill the runs, and the search walks the sides from the largest down.

```java
    public static int largest1BorderedSquare(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] right = new int[rows][cols + 1];
        int[][] down = new int[rows + 1][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = cols - 1; c >= 0; c--) {
                right[r][c] = grid[r][c] == 0 ? 0 : right[r][c + 1] + 1;
            }
        }
        for (int c = 0; c < cols; c++) {
            for (int r = rows - 1; r >= 0; r--) {
                down[r][c] = grid[r][c] == 0 ? 0 : down[r + 1][c] + 1;
            }
        }
        for (int side = Math.min(rows, cols); side > 0; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    if (right[r][c] >= side && down[r][c] >= side
                            && right[r + side - 1][c] >= side && down[r][c + side - 1] >= side) {
                        return side * side;
                    }
                }
            }
        }
        return 0;
    }
```

The four checks are the top and left runs at the top left corner and the bottom and right runs at the bottom right corner, which together are the whole border.

## Complexity

Two passes over the grid for the runs, then the search over sides and corners, so the time is bounded by the number of cells and the space is two grids of runs.

## Where it goes wrong

- Checking the inside of the square, which rejects squares whose border is fine.
- Reading the four runs from the wrong corners, which mixes the top run with the bottom one.
- Starting the search from the smallest side, which finds a square but not the largest.
- Returning the side instead of the number of cells.
- Forgetting that a single cell with a one is a square of side one, which answers one and not zero.

![Diagram: Runs right and down](../diagrams/mr-solution-1139.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Runs right and down"]
 A --> B["Four runs close a border"]
 B --> C["The longest side wins"]
```

</details>

