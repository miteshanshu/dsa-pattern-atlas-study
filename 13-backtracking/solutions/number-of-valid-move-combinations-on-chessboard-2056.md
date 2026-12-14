[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2056. Number of Valid Move Combinations On Chessboard

Hard. An eight by eight board holds up to four pieces, each a rook, a queen or a bishop. Every piece picks a direction and a number of squares and travels one square per second at the same time, and a combination is invalid if two pieces share a square at any second. The question is how many combinations are valid.

## The examples

```text
one rook at (1,1)     ->  15
one queen at (1,1)    ->  22
one bishop at (4,3)   ->  12
two rooks at corners  ->  223
```

With one piece the answer is the number of journeys it can make, including standing still, which is why the rook's fourteen reachable squares give fifteen.

## The solution

List every journey each piece can make: standing still, or moving one to seven squares in one of its directions. Then try one journey per piece, and reject a combination as soon as two pieces share a square at the same second.

The collision check walks the seconds from zero to the longer of the two journeys. A piece that has finished its journey stays on its last square, which is what makes a short journey and a long one meet in the middle.

This is a search over choices with a rule that can reject a partial combination, which is the row's shape. What it adds to the row is that the rule is about two choices at once rather than one square's neighbours.

## What it costs

Each piece has at most one journey per reachable square plus the one that stands still, so at most fifty seven for a queen. Trying one journey per piece is bounded by that number raised to the number of pieces, and the statement keeps the pieces at four, with the collision check pruning most combinations early.

## How it relates to the row

The row places a knight and undoes the placement when the square is already used. This places a journey and rejects the combination when a square is used at the same second, which is the row's rule read over time instead of over a board.

![Diagram: Combining one journey per piece](../diagrams/knight-tour-solution-2056.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["List every journey per piece"] --> B["Try one journey each"]
 B --> C["Two pieces share a square: reject"]
 C --> D["No clash at any second: count"]

```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

Every piece has a fixed list of journeys: stand still, or travel one to seven squares in one of its directions. Build those lists first, because the search is only about picking one from each list.

</details>

<details>
<summary>Hint 2</summary>

Two journeys clash when the two pieces are on the same square at the same second. Walk the seconds from zero to the longer journey, and remember that a piece which has finished stays where it stopped.

</details>

<details>
<summary>Hint 3</summary>

Check a piece against the pieces already chosen as soon as it is chosen. Most combinations die on the first clash, so the search never has to build them.

</details>

## The accepted source

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int[][] ROOK = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private static final int[][] BISHOP = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    private static final int[][] QUEEN = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public int countCombinations(String[] pieces, int[][] positions) {
        List<List<int[]>> ways = new ArrayList<>();
        for (int i = 0; i < pieces.length; i++) {
            ways.add(travels(pieces[i], positions[i]));
        }
        int[] chosen = new int[pieces.length];
        return count(ways, positions, 0, chosen);
    }

    private List<int[]> travels(String piece, int[] start) {
        int[][] directions = piece.equals("rook") ? ROOK : piece.equals("bishop") ? BISHOP : QUEEN;
        List<int[]> out = new ArrayList<>();
        out.add(new int[] {0, 0, 0});
        for (int[] direction : directions) {
            int row = start[0];
            int col = start[1];
            int steps = 0;
            while (true) {
                row += direction[0];
                col += direction[1];
                if (row < 1 || row > 8 || col < 1 || col > 8) {
                    break;
                }
                steps++;
                out.add(new int[] {direction[0], direction[1], steps});
            }
        }
        return out;
    }

    private int count(List<List<int[]>> ways, int[][] positions, int piece, int[] chosen) {
        if (piece == ways.size()) {
            return 1;
        }
        int total = 0;
        List<int[]> options = ways.get(piece);
        for (int option = 0; option < options.size(); option++) {
            chosen[piece] = option;
            boolean clear = true;
            for (int other = 0; other < piece; other++) {
                if (meets(positions[piece], options.get(option), positions[other], ways.get(other).get(chosen[other]))) {
                    clear = false;
                    break;
                }
            }
            if (clear) {
                total += count(ways, positions, piece + 1, chosen);
            }
        }
        return total;
    }

    private boolean meets(int[] startA, int[] moveA, int[] startB, int[] moveB) {
        int longest = Math.max(moveA[2], moveB[2]);
        for (int second = 0; second <= longest; second++) {
            int travelledA = Math.min(second, moveA[2]);
            int travelledB = Math.min(second, moveB[2]);
            if (startA[0] + moveA[0] * travelledA == startB[0] + moveB[0] * travelledB
                    && startA[1] + moveA[1] * travelledA == startB[1] + moveB[1] * travelledB) {
                return true;
            }
        }
        return false;
    }
}
```

The same class is kept in the chapter at [native/number-of-valid-move-combinations-on-chessboard/MoveCombinationCount.java](../native/number-of-valid-move-combinations-on-chessboard/MoveCombinationCount.java), and the judge adapter is [judge/number-of-valid-move-combinations-on-chessboard/Solution.java](../judge/number-of-valid-move-combinations-on-chessboard/Solution.java).
