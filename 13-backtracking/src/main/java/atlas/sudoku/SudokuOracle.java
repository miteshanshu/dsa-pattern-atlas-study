package atlas.sudoku;

import java.util.ArrayList;
import java.util.List;

/**
 * A reference solver with no flags at all: for the first empty cell it builds the list of digits that
 * survive a scan of the row, the column and the box, and then tries them in order. It is the slow
 * opinion the tests compare the two lesson forms against.
 */
public final class SudokuOracle {
    private SudokuOracle() { }

    /** The first solution the candidate-list search reaches, or null when the puzzle has none. */
    public static int[][] solve(int[][] puzzle) {
        int[][] grid = new int[Sudoku.SIZE][Sudoku.SIZE];
        for (int row = 0; row < Sudoku.SIZE; row++) {
            for (int column = 0; column < Sudoku.SIZE; column++) {
                grid[row][column] = puzzle[row][column];
            }
        }
        return search(grid) ? grid : null;
    }

    private static boolean search(int[][] grid) {
        int[] empty = null;
        for (int row = 0; row < Sudoku.SIZE && empty == null; row++) {
            for (int column = 0; column < Sudoku.SIZE; column++) {
                if (grid[row][column] == 0) {
                    empty = new int[] {row, column};
                    break;
                }
            }
        }
        if (empty == null) {
            return true;
        }
        for (int digit : candidates(grid, empty[0], empty[1])) {
            grid[empty[0]][empty[1]] = digit;
            if (search(grid)) {
                return true;
            }
            grid[empty[0]][empty[1]] = 0;
        }
        return false;
    }

    /** The digits that no cell of the row, the column or the box holds yet. */
    public static List<Integer> candidates(int[][] grid, int row, int column) {
        boolean[] used = new boolean[Sudoku.SIZE + 1];
        for (int index = 0; index < Sudoku.SIZE; index++) {
            used[grid[row][index]] = true;
            used[grid[index][column]] = true;
        }
        int boxRow = (row / 3) * 3;
        int boxColumn = (column / 3) * 3;
        for (int down = 0; down < 3; down++) {
            for (int across = 0; across < 3; across++) {
                used[grid[boxRow + down][boxColumn + across]] = true;
            }
        }
        List<Integer> out = new ArrayList<>();
        for (int digit = 1; digit <= Sudoku.SIZE; digit++) {
            if (!used[digit]) {
                out.add(digit);
            }
        }
        return out;
    }

    /** The grid written as one line, so two answers can be compared as text. */
    public static String text(int[][] grid) {
        if (grid == null) {
            return "none";
        }
        StringBuilder line = new StringBuilder();
        for (int row = 0; row < Sudoku.SIZE; row++) {
            for (int column = 0; column < Sudoku.SIZE; column++) {
                line.append(grid[row][column]);
            }
        }
        return line.toString();
    }
}
