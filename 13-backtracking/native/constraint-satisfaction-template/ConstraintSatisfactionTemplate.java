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
