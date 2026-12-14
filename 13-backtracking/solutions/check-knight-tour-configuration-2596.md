[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2596. Check Knight Tour Configuration

Medium. A knight on an n by n board starts at the top left cell and visits every cell exactly once. A grid is given where each cell holds the move on which the knight stood there, counted from zero, and the question is whether the grid really is such a tour.

## The examples

```text
5x5 grid of a real tour  ->  true
3x3 grid, bad eighth move ->  false
```

The second example is rejected because the eighth move is not a knight move from where the seventh left the knight.

## The solution

Read the grid once into where each move happened. Then walk the moves in order and test each step against the knight's eight moves, and reject a grid whose move zero is not the top left cell.

That is the row's validator reading, and it is the cheapest reading of a tour: one pass over the squares and one pass over the moves, with no partial tour built and no undo.

## What it costs

Two passes over the n squared cells, so the work is linear in the squares and the memory is two arrays of n squared. The statement keeps n at seven or below, so the arrays are tiny.

## How it relates to the row

The row searches for a tour and takes a move back when it dies. This checks a tour that someone else has already built, which is exactly what the row's own isTour method does for the lesson's boards.

![Diagram: Validating a filled grid](../diagrams/knight-tour-solution-2596.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read where each move happened"] --> B["Move zero must be top left"]
 B --> C["Walk the moves in order"]
 C --> D["Each step is a knight move"]
 D --> E["All steps pass: true"]

```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

The grid holds the order of the visits, so the first thing to build is the square of each move. An array indexed by move number gives it in one pass.

</details>

<details>
<summary>Hint 2</summary>

A tour of this kind always starts at the top left cell, so a grid whose zero sits anywhere else is false before any move is tested.

</details>

<details>
<summary>Hint 3</summary>

For each move from one upwards, compare it with the move before it. The two steps apart must be two and one in some order, and nothing else is a knight move.

</details>

## The accepted source

```java
class Solution {
    public boolean checkValidGrid(int[][] grid) {
        int size = grid.length;
        int[] rowOf = new int[size * size];
        int[] colOf = new int[size * size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int move = grid[r][c];
                if (move < 0 || move >= size * size || rowOf[move] != 0 || colOf[move] != 0) {
                    return false;
                }
                rowOf[move] = r + 1;
                colOf[move] = c + 1;
            }
        }
        if (rowOf[0] != 1 || colOf[0] != 1) {
            return false;
        }
        for (int move = 1; move < size * size; move++) {
            int dr = Math.abs(rowOf[move] - rowOf[move - 1]);
            int dc = Math.abs(colOf[move] - colOf[move - 1]);
            if (!((dr == 2 && dc == 1) || (dr == 1 && dc == 2))) {
                return false;
            }
        }
        return true;
    }
}
```

The same class is kept in the chapter at [native/check-knight-tour-configuration/TourValidator.java](../native/check-knight-tour-configuration/TourValidator.java), and the judge adapter is [judge/check-knight-tour-configuration/Solution.java](../judge/check-knight-tour-configuration/Solution.java).
