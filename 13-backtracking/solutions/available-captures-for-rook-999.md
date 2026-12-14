[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 999. Available Captures for Rook

Easy. An eight by eight board holds one white rook, some white bishops and some black pawns. The rook attacks a pawn when it can reach that pawn's square in one move, and it cannot move through a piece. The question is how many pawns the rook attacks.

## The examples

```text
one pawn in each direction       ->  3
a ring of bishops round the rook ->  0
pawns above and below, bishop    ->  3
```

The second example is the one worth reading twice: the rook is surrounded by pawns, and the bishops in between mean it attacks none of them.

## The solution

Find the rook, then walk out in the four directions. In each direction step square by square until the edge of the board: a pawn is counted and the walk in that direction stops, a bishop stops the walk without a count, and an empty square continues.

This is the row's move generation with the search taken out. The knight's eight moves are a fixed list and the rook's four directions are a fixed list; what the row adds is the order and the undo, and this problem needs neither.

## What it costs

Four walks over at most seven squares each, so the work is constant and the memory is nothing. The board is always eight by eight.

## How it relates to the row

The row asks which of eight moves to try first and takes a move back when a branch dies. This asks only which squares the first piece met in each direction, which is the row's step function without a choice to make.

![Diagram: Walking out in four directions](../diagrams/knight-tour-solution-999.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find the rook"] --> B["Walk four directions"]
 B --> C["Pawn: count and stop"]
 C --> D["Bishop: stop"]
 D --> E["Empty: keep walking"]

```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

There is exactly one rook, so find its square first and keep the four directions in a small list. Every direction is walked the same way.

</details>

<details>
<summary>Hint 2</summary>

A walk in one direction ends at the edge of the board, at a bishop, or at a pawn. A pawn is counted and ends the walk in that direction, and a bishop ends it without a count.

</details>

<details>
<summary>Hint 3</summary>

The board is always eight by eight, so the loops need no bounds other than zero and eight, and the whole answer is at most four.

</details>

## The accepted source

```java
class Solution {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int numRookCaptures(char[][] board) {
        int rookRow = -1;
        int rookCol = -1;
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (board[r][c] == 'R') {
                    rookRow = r;
                    rookCol = c;
                }
            }
        }
        int captures = 0;
        for (int[] direction : DIRECTIONS) {
            int r = rookRow + direction[0];
            int c = rookCol + direction[1];
            while (r >= 0 && r < 8 && c >= 0 && c < 8) {
                if (board[r][c] == 'p') {
                    captures++;
                    break;
                }
                if (board[r][c] == 'B') {
                    break;
                }
                r += direction[0];
                c += direction[1];
            }
        }
        return captures;
    }
}
```

The same class is kept in the chapter at [native/available-captures-for-rook/RookWalk.java](../native/available-captures-for-rook/RookWalk.java), and the judge adapter is [judge/available-captures-for-rook/Solution.java](../judge/available-captures-for-rook/Solution.java).
