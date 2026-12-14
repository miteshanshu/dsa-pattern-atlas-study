# Refuse a candidate against every value already placed

[Backtracking](../13-backtracking/README.md) | [Repository](../README.md)

![Diagram: Refuse a candidate against every value already placed](diagrams/constraint-checking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Candidate column"] --> B["Compare each placed queen"]
 B --> C["Same column"]
 C --> D["Same diagonal"]
 D --> E["Refuse the candidate"]
 E --> F["Else place and go deeper"]
```

</details>

[Editable diagram](diagrams/constraint-checking.mmd) | [SVG](diagrams/constraint-checking.svg)

The recognition clue is a placement that must not clash with anything already placed, where the clash can be tested from the placed values alone. One queen per row turns the board into an array of columns, and then a candidate is legal or not by comparison with the entries above it.

## What the test has to cover

Two clashes matter once rows are fixed: a shared column, and a shared diagonal, which is a column distance equal to a row distance. The test walks the rows above the candidate, so a candidate in row r costs r comparisons, and it stops at the first clash because a single clash is enough to refuse.

This is the form to write when the rule itself is what the reader is learning. It needs no extra state, and the two comparisons read exactly like the statement of the problem.

## Template implementation

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Constraint checking for n queens, standalone: one queen per row, and a candidate column is tested
 * against every queen already placed before the search goes one row deeper.
 */
public final class ConstraintCheckingTemplate {
    private ConstraintCheckingTemplate() { }

    /** Every placement of n queens that no two of them share a column or a diagonal. */
    public static List<int[]> all(int n) {
        if (n < 1 || n > 12) throw new IllegalArgumentException("n must be between 1 and 12");
        List<int[]> out = new ArrayList<>();
        search(new int[n], 0, out);
        return out;
    }

    /** How many placements the board has. */
    public static int count(int n) { return all(n).size(); }

    /** The first placement the search reaches, or null when the board has none. */
    public static int[] first(int n) {
        List<int[]> found = all(n);
        return found.isEmpty() ? null : found.get(0);
    }

    private static void search(int[] placed, int row, List<int[]> out) {
        if (row == placed.length) { out.add(placed.clone()); return; }
        for (int column = 0; column < placed.length; column++) {
            if (!allowed(placed, row, column)) continue;
            placed[row] = column;
            search(placed, row + 1, out);
        }
    }

    private static boolean allowed(int[] placed, int row, int column) {
        for (int earlier = 0; earlier < row; earlier++) {
            if (placed[earlier] == column || Math.abs(placed[earlier] - column) == row - earlier) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        for (int n = 1; n <= 8; n++) System.out.println("n=" + n + " count=" + count(n));
    }
}
```

The class keeps one array of columns, one entry per row, and the search fills it row by row. The method allowed is the whole constraint test: it walks the rows above the candidate and returns false on a shared column or a shared diagonal. The flags, counts and limits around it belong to the lesson; this is the part a reader should be able to write from the rule alone. One candidate costs up to r comparisons, so a whole search costs the sum of the row lengths over the nodes it visits.

## What it does not cover

The test is only as good as the state it reads. It answers for one queen per row, so a problem that may put several pieces in a row needs the row in the state as well. It also says nothing about how the search is ordered, so it cannot make the search small; that is the second technique's job.

## Revision

State the two clashes as column and diagonal. Say why the test may stop at the first clash. Say why refusing a candidate cannot lose a board. Return to the [source note](../13-backtracking/notes/09-n-queens.md) for the full lesson and its counts.
