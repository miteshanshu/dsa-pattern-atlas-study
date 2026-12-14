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
