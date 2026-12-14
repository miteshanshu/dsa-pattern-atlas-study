# Backtracking with Heuristics

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A backtracking search whose only addition is the order in which the candidates at a step are tried. The candidates are the same candidates, the rule that rejects one is the same rule, and the tree of partial answers is the same tree; the heuristic decides which branch is walked first, so an answer that exists is found sooner when the order is a good one. The pattern is the one behind a knight's tour, a queens placement with a first-square choice, and any search where a bad order wastes the work and a good one does not.

## When to use it

Use it when the rule can reject a candidate at the step it is tried and the cost of the search depends on which candidate is tried first. Do not use it when the answer must be the smallest or the largest in a stated order, because a heuristic order is not that order, and do not use it when the tree is small enough that the order makes no difference.

[Editable diagram](diagrams/backtracking-with-heuristics.svg)

![Diagram: The pattern](diagrams/backtracking-with-heuristics.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["List the legal candidates"] --> B["Score each one"]
 B --> C["Try the lowest score first"]
 C --> D["Dead end: undo and take the next"]
```

</details>

## Template implementation

The template is a standalone class. The board is a plain array of visit numbers, the eight moves are a fixed list, and the ordering is one method that counts the legal moves from where each candidate lands. A reader swaps that one method for another score and keeps the walk, the undo and the check at the end.

```java
import java.util.Arrays;

/**
 * A knight's tour by backtracking with a move ordering, standalone: one square per call, the eight moves are
 * put in the order of the fewest onward moves from where they land, and the search stops at the first tour.
 * A reader swaps the ordering method for another heuristic and keeps the walk, the undo and the counters.
 */
public final class KnightTourTemplate {
    private static final int[][] MOVES = {{2, 1}, {1, 2}, {-1, 2}, {-2, 1}, {-2, -1}, {-1, -2}, {1, -2}, {2, -1}};

    private KnightTourTemplate() { }

    public static int[] tour(int size, int startRow, int startCol) {
        int[] order = new int[size * size];
        order[startRow * size + startCol] = 1;
        return step(size, order, 2, startRow, startCol) ? order : null;
    }

    private static boolean step(int size, int[] order, int visited, int row, int col) {
        if (visited == size * size + 1) {
            return true;
        }
        for (int[] move : ordered(size, order, row, col)) {
            int nextRow = row + move[0];
            int nextCol = col + move[1];
            if (nextRow < 0 || nextRow >= size || nextCol < 0 || nextCol >= size) {
                continue;
            }
            if (order[nextRow * size + nextCol] != 0) {
                continue;
            }
            order[nextRow * size + nextCol] = visited;
            if (step(size, order, visited + 1, nextRow, nextCol)) {
                return true;
            }
            order[nextRow * size + nextCol] = 0;
        }
        return false;
    }

    private static int[][] ordered(int size, int[] order, int row, int col) {
        int[][] moves = new int[MOVES.length][];
        int[] weight = new int[MOVES.length];
        for (int i = 0; i < MOVES.length; i++) {
            moves[i] = MOVES[i];
            int nextRow = row + MOVES[i][0];
            int nextCol = col + MOVES[i][1];
            if (nextRow < 0 || nextRow >= size || nextCol < 0 || nextCol >= size || order[nextRow * size + nextCol] != 0) {
                weight[i] = Integer.MAX_VALUE;
                continue;
            }
            weight[i] = onward(size, order, nextRow, nextCol);
        }
        for (int i = 1; i < moves.length; i++) {
            int[] move = moves[i];
            int w = weight[i];
            int j = i - 1;
            while (j >= 0 && weight[j] > w) {
                moves[j + 1] = moves[j];
                weight[j + 1] = weight[j];
                j--;
            }
            moves[j + 1] = move;
            weight[j + 1] = w;
        }
        return moves;
    }

    private static int onward(int size, int[] order, int row, int col) {
        int count = 0;
        for (int[] move : MOVES) {
            int r = row + move[0];
            int c = col + move[1];
            if (r >= 0 && r < size && c >= 0 && c < size && order[r * size + c] == 0) {
                count++;
            }
        }
        return count;
    }

    public static boolean isTour(int[] order, int size) {
        if (order == null || order.length != size * size) {
            return false;
        }
        int[] rowOf = new int[size * size + 1];
        int[] colOf = new int[size * size + 1];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int value = order[r * size + c];
                if (value < 1 || value > size * size) {
                    return false;
                }
                rowOf[value] = r;
                colOf[value] = c;
            }
        }
        for (int step = 2; step <= size * size; step++) {
            int dr = Math.abs(rowOf[step] - rowOf[step - 1]);
            int dc = Math.abs(colOf[step] - colOf[step - 1]);
            if (!((dr == 2 && dc == 1) || (dr == 1 && dc == 2))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(tour(5, 0, 0)));
        System.out.println(isTour(tour(5, 0, 0), 5));
    }
}
```

## The three mistakes

- Believing the order changes the answer, when it only changes which answer is found first and how much of the tree is visited.
- Sorting the candidates once and reusing the order at the next step, when the score depends on the squares already visited and has to be recomputed at every call.
- Forgetting the undo on the way out of a failed branch, which leaves a square marked as visited and hides tours that exist.

## Where it appears

The pattern is the row's own technique, so the [Knight's Tour lesson](../13-backtracking/notes/18-knight-s-tour.md) in chapter 13 is the worked example. The [invariant](../13-backtracking/explanations/knight-tour-heuristic-invariant.md) and [contract](../13-backtracking/explanations/knight-tour-heuristic-contract.md) pages of that lesson argue the two properties this template depends on, the [comparison](../13-backtracking/comparisons/knight-tour-forms.md) page puts the plain walk, the ordered walk, the validator and the count side by side, and the [ledger](../13-backtracking/worked-examples/knight-tour-ledger.md) walks a five by five board one call at a time.
