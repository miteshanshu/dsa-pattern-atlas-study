[Stack](../README.md) | [Repository root](../../README.md)

# 764 Largest Plus Sign

## What the problem asks

A grid of ones with some mines, and the answer is the order of the largest axis-aligned plus sign of ones, where the order is one plus the length of each arm. The official statement is at https://leetcode.com/problems/largest-plus-sign/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A plus is fixed by its centre and its order, and an arm of length k needs k ones in that direction from the centre, so each cell needs the run of ones from it in each of the four directions.

</details>

<details>
<summary>Hint two</summary>

Each run is bounded by the nearest mine in that direction, and four passes, one per direction, give all four runs from every cell.

</details>

<details>
<summary>Hint three</summary>

The order at a cell is the smallest of its four runs, so the answer is the largest of those smallest values, and zero when every cell is mined.

</details>

## The solution

The pass fills a run length per cell from the left and right of each row, then from the top and bottom of each column, keeping the smallest.

```java
    public static int orderOfLargestPlusSign(int n, int[][] mines) {
        boolean[][] open = new boolean[n][n];
        for (boolean[] row : open) {
            java.util.Arrays.fill(row, true);
        }
        for (int[] mine : mines) {
            open[mine[0]][mine[1]] = false;
        }
        int[][] arm = new int[n][n];
        for (int r = 0; r < n; r++) {
            int run = 0;
            for (int c = 0; c < n; c++) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = run;
            }
            run = 0;
            for (int c = n - 1; c >= 0; c--) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = Math.min(arm[r][c], run);
            }
        }
        int best = 0;
        for (int c = 0; c < n; c++) {
            int run = 0;
            for (int r = 0; r < n; r++) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = Math.min(arm[r][c], run);
            }
            run = 0;
            for (int r = n - 1; r >= 0; r--) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = Math.min(arm[r][c], run);
                best = Math.max(best, arm[r][c]);
            }
        }
        return best;
    }
```

Taking the smallest is what makes the four arms equal, which is what an axis-aligned plus requires.

## Complexity

Four passes over the grid, so the time is the number of cells and the space is the grid plus a run per cell.

## Where it goes wrong

- Taking the largest of the four runs, which builds a cross whose arms are not all ones.
- Forgetting that the centre counts in every arm, which reports an order one too large.
- Reading a mine as open, which lets an arm cross it.
- Running the vertical passes before the horizontal ones finish, which mixes a partial run into the smallest.
- Returning zero for an empty grid without checking that at least one cell is open.

![Diagram: Four passes for arms](../diagrams/lr-solution-764.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four passes for arms"]
 A --> B["The nearest mine bounds"]
 B --> C["The smallest arm wins"]
 C --> D["The largest order stays"]
```

</details>

