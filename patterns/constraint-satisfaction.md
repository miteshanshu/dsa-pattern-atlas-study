# Keep the constraints in state, not in a scan

[Backtracking](../13-backtracking/README.md) | [Repository](../README.md)

![Diagram: Keep the constraints in state, not in a scan](diagrams/constraint-satisfaction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A candidate value"] --> B["One flag array per constraint"]
 B --> C["Look the value up"]
 C --> D["Set the flags when placed"]
 D --> E["Clear them when undone"]
```

</details>

[Editable diagram](diagrams/constraint-satisfaction.mmd) | [SVG](diagrams/constraint-satisfaction.svg)

The recognition clue is a constraint that can be turned into an index, so that "does this value clash" becomes a lookup instead of a walk over everything already placed. A column, a row and a box are each an index; so is a diagonal in the previous lesson. When every constraint has an array, the test for a candidate is a fixed number of lookups.

## What the arrays have to cover

Every constraint that the search must respect needs its own array, and the array has to be indexed by something the candidate already knows. In a sudoku that is the row, the column and the box of the cell, each paired with the digit. The arrays are built once from the given digits, then set on the way into a placement and cleared on the way out.

The discipline is the same as with the previous lesson's diagonals: a flag left set by a branch that has returned makes later branches refuse cells that are free, and the search then misses solutions without any error.

## Template implementation

```java
/**
 * Constraint satisfaction for sudoku, standalone: one flag per digit for every row, column and box,
 * so a candidate is refused or taken with three lookups and nothing else.
 */
public final class ConstraintSatisfactionTemplate {
    private static final int SIZE = 9;

    public static int[][] solve(int[][] puzzle) {
        int[][] grid = new int[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) grid[row] = puzzle[row].clone();
        boolean[][] rows = new boolean[SIZE][SIZE + 1];
        boolean[][] columns = new boolean[SIZE][SIZE + 1];
        boolean[][] boxes = new boolean[SIZE][SIZE + 1];
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                int digit = grid[row][column];
                if (digit == 0) continue;
                rows[row][digit] = true;
                columns[column][digit] = true;
                boxes[(row / 3) * 3 + column / 3][digit] = true;
            }
        }
        return search(grid, rows, columns, boxes) ? grid : null;
    }

    private static boolean search(int[][] grid, boolean[][] rows, boolean[][] columns, boolean[][] boxes) {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                if (grid[row][column] != 0) continue;
                int box = (row / 3) * 3 + column / 3;
                for (int digit = 1; digit <= SIZE; digit++) {
                    if (rows[row][digit] || columns[column][digit] || boxes[box][digit]) continue;
                    rows[row][digit] = true;
                    columns[column][digit] = true;
                    boxes[box][digit] = true;
                    grid[row][column] = digit;
                    if (search(grid, rows, columns, boxes)) return true;
                    grid[row][column] = 0;
                    rows[row][digit] = false;
                    columns[column][digit] = false;
                    boxes[box][digit] = false;
                }
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] puzzle = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
        System.out.println("solved -> " + (solve(puzzle) != null));
    }
}
```

The three arrays are built from the puzzle before the search starts, one per row, one per column and one per box, each with ten slots so the digit one sits at index one. The search takes the first empty cell, looks the digit up in three arrays, and sets or clears the three flags with the placement. A candidate costs three lookups whatever the cell, which is the trade this technique makes: memory of about two hundred and seventy flags for a cost that does not grow with the grid.

## What it does not cover

The flags say only what has been placed. They cannot tell the search which cell to fill next, so a form that picks the most constrained cell needs a count of the candidates as well. The technique also does not make a search correct by itself: a wrong placement is still undone by the recursion, and the flags only make the refusal cheap.

## Revision

Name the constraint, then the index that turns it into a lookup. Say when a flag is set and when it is cleared. Say what a candidate costs in each form. Return to the [source note](../13-backtracking/notes/10-sudoku-solver.md) for the lesson and its work counters.
