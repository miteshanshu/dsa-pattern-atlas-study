# 1222 Queens That Can Attack the King

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is a list of queen squares and the square of a king on an eight by eight board. The answer is the squares of the queens that can reach the king, which means the nearest queen along each of the eight directions from the king.

![Diagram: Walk out from the king](../diagrams/n-queens-solution-1222.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mark every queen"] --> B["Walk out in eight directions"]
 B --> C["Stop at the first queen"]
 C --> D["Keep that queen"]
 D --> E["One queen per direction at most"]
```

</details>

## Approach

The lesson asks, for one queen, which squares it attacks. This problem asks the same question from the other end: for one square, which queens reach it. Walking out from the king is what makes the answer small, because the first queen on a line blocks every queen behind it. That is the same fact the search relies on when it stops at a clash instead of looking further down a branch.

The board is marked in a boolean grid first, so a walk step is one lookup. Then the eight directions are tried in turn, each walk stopping at the board edge or at the first queen, and the queen found on a direction is kept. A direction with no queen adds nothing.

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        boolean[][] taken = new boolean[8][8];
        for (int[] queen : queens) {
            taken[queen[0]][queen[1]] = true;
        }
        List<List<Integer>> out = new ArrayList<>();
        for (int[] step : STEPS) {
            int row = king[0] + step[0];
            int column = king[1] + step[1];
            while (row >= 0 && row < 8 && column >= 0 && column < 8) {
                if (taken[row][column]) {
                    List<Integer> square = new ArrayList<>(2);
                    square.add(row);
                    square.add(column);
                    out.add(square);
                    break;
                }
                row += step[0];
                column += step[1];
            }
        }
        return out;
    }
}
```

## Cost

The grid is a fixed sixty four squares, and each of the eight walks is at most seven steps, so the work is constant plus the cost of marking the queens. The memory is the grid and the answer.

## What the tests check

The official case of six queens around a king at the corner, a king in the middle of a crowded board, a board with one queen, a board with no queen that can reach the king, and sixty random boards compared with a pair check that walks out from the king in the same eight directions but decides each queen separately. The practice page says the stop at the first queen is the row's pruning read backwards.
