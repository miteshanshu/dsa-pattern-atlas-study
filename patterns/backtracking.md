# Place, go deeper, undo

[Backtracking](../13-backtracking/README.md) | [Repository](../README.md)

![Diagram: Place, go deeper, undo](diagrams/backtracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the next place to fill"] --> B["Try a value that fits"]
 B --> C["Go one level deeper"]
 C --> D["A dead end returns"]
 D --> E["Undo the value"]
 E --> F["Try the next value"]
```

</details>

[Editable diagram](diagrams/backtracking.mmd) | [SVG](diagrams/backtracking.svg)

The recognition clue is a problem whose answer is a sequence of choices where a partial answer can be tested and a wrong choice can be taken back. The search keeps one state, changes it in place, walks deeper, and restores it exactly before trying the next choice.

## What the state has to be

The state has to hold everything the next choice depends on, and nothing else. In a sudoku that is the grid, and in the flag form also the three arrays of flags. A choice is legal when the state says so, and undoing it has to put the state back exactly as it was, which for a grid means the cell goes back to zero and for the flags means the three flags are cleared.

The order of the choices decides the size of the tree, not the set of answers. A sudoku that fills the first empty cell in row order and tries the digits from one upwards reaches the same grid as a search that fills the cells in another order, and it may make far more calls doing it.

## Template implementation

```java
/**
 * Backtracking for sudoku, standalone: choose the next empty cell, test a candidate by walking its
 * row, its column and its box, and undo the choice on the way back.
 */
public final class BacktrackingTemplate {
    private static final int SIZE = 9;

    public static int[][] solve(int[][] puzzle) {
        int[][] grid = new int[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) grid[row] = puzzle[row].clone();
        return search(grid) ? grid : null;
    }

    private static boolean search(int[][] grid) {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                if (grid[row][column] != 0) continue;
                for (int digit = 1; digit <= SIZE; digit++) {
                    if (!allowed(grid, row, column, digit)) continue;
                    grid[row][column] = digit;
                    if (search(grid)) return true;
                    grid[row][column] = 0;
                }
                return false;
            }
        }
        return true;
    }

    private static boolean allowed(int[][] grid, int row, int column, int digit) {
        for (int index = 0; index < SIZE; index++) {
            if (grid[row][index] == digit || grid[index][column] == digit) return false;
        }
        int boxRow = (row / 3) * 3;
        int boxColumn = (column / 3) * 3;
        for (int down = 0; down < 3; down++) {
            for (int across = 0; across < 3; across++) {
                if (grid[boxRow + down][boxColumn + across] == digit) return false;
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

The method search finds the first empty cell, tries the digits in order, and returns from the cell when none of them leads anywhere. The undo is the line that sets the cell back to zero, and it runs before the next digit is tried. This is the plain form of the technique: no flags, no ordering of the cells, and a constraint test that reads the grid every time.

## What it does not cover

The plain form is correct and slow. It does not decide which cell to fill next, it does not count how many solutions exist, and it does not prune anything except by refusing a value that clashes now. A problem that needs speed adds a constraint array, a cell order or a bound, and each of those is a separate technique.

## Revision

Say what the state is and what undoing it means. Say why a dead branch can be left rather than repaired. Say what the order of the choices changes and what it does not. Return to the [source note](../13-backtracking/notes/10-sudoku-solver.md) for the lesson, and compare the two forms there.
