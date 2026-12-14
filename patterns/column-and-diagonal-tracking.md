# Track a column and both diagonals with flags

[Backtracking](../13-backtracking/README.md) | [Repository](../README.md)

![Diagram: Track a column and both diagonals with flags](diagrams/column-and-diagonal-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three flag arrays"] --> B["Column flag"]
 B --> C["Down-right flag"]
 C --> D["Down-left flag"]
 D --> E["Set on the way in"]
 E --> F["Clear on the way out"]
```

</details>

[Editable diagram](diagrams/column-and-diagonal-tracking.mmd) | [SVG](diagrams/column-and-diagonal-tracking.svg)

The recognition clue is a constraint that can be turned into an index, so that "is this square attacked" becomes one lookup instead of a walk over everything placed. A column is its own index, and a diagonal is constant in the row plus the column for one direction and in the row minus the column for the other.

## The two diagonal indexes

The diagonal that runs down to the right keeps the row plus the column, which ranges from zero to two n minus two, so an array of two n flags covers it. The diagonal that runs down to the left keeps the row minus the column, which ranges from one minus n to n minus one, so it is shifted by n minus one to land between zero and two n minus two. Both shifts are the reason the arrays are twice the board.

The flags must be set on the way into a row and cleared on the way out, in the same order, or a branch that returns leaves the board thinking a square is still attacked.

## Template implementation

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Column and diagonal tracking for n queens, standalone: three boolean arrays answer a candidate in
 * one step, one for the columns, one for the diagonals that run down to the right and one for the
 * diagonals that run down to the left, and each is set and cleared on the way in and out.
 */
public final class ColumnDiagonalTemplate {
    private ColumnDiagonalTemplate() { }

    /** Every placement of n queens that no two of them share a column or a diagonal. */
    public static List<int[]> all(int n) {
        if (n < 1 || n > 12) throw new IllegalArgumentException("n must be between 1 and 12");
        List<int[]> out = new ArrayList<>();
        search(new int[n], 0, new boolean[n], new boolean[2 * n], new boolean[2 * n], out);
        return out;
    }

    /** How many placements the board has. */
    public static int count(int n) { return all(n).size(); }

    /** The first placement the search reaches, or null when the board has none. */
    public static int[] first(int n) {
        List<int[]> found = all(n);
        return found.isEmpty() ? null : found.get(0);
    }

    private static void search(int[] placed, int row, boolean[] columns, boolean[] downRight,
            boolean[] downLeft, List<int[]> out) {
        if (row == placed.length) { out.add(placed.clone()); return; }
        for (int column = 0; column < placed.length; column++) {
            int right = row + column;
            int left = row - column + placed.length - 1;
            if (columns[column] || downRight[right] || downLeft[left]) continue;
            columns[column] = true;
            downRight[right] = true;
            downLeft[left] = true;
            placed[row] = column;
            search(placed, row + 1, columns, downRight, downLeft, out);
            columns[column] = false;
            downRight[right] = false;
            downLeft[left] = false;
        }
    }

    public static void main(String[] args) {
        for (int n = 1; n <= 8; n++) System.out.println("n=" + n + " count=" + count(n));
    }
}
```

The three flag arrays are passed down the search, and each candidate is refused by three lookups. The set and clear around the recursive call are what keep the arrays honest. A candidate costs three lookups whatever the row, which is the trade this technique makes: memory of about four n flags for a cost that does not grow with the row.

## What it does not cover

The flags say what is attacked by the queens placed so far, so they answer only for one piece per row and for a board where the only constraints are columns and diagonals. A problem with a third constraint, such as a subgrid in a sudoku, needs one more array of flags and no change to the rule. The technique also does not count anything by itself; the count comes from the search that uses it.

## Revision

Write the two diagonal indexes and the shift. Say why a flag is cleared on the way out. Say what a candidate costs in each form. Return to the [source note](../13-backtracking/notes/09-n-queens.md) for the lesson, and compare the work counters there.
