package atlas.sudoku;

import java.util.ArrayList;
import java.util.List;

/**
 * Sudoku Solver: fill a nine by nine grid so that every row, every column and every three by three
 * box holds the digits one to nine once. The constraint form keeps a flag per digit for each row,
 * column and box, so a candidate costs three lookups. The scanning form tests a candidate by walking
 * its row, its column and its box, which costs a comparison for every cell it reads.
 */
public final class Sudoku {
    /** The side of the grid. */
    public static final int SIZE = 9;

    /**
     * The answer of one search, with the number of calls it made, the most digits it placed, and the
     * unit steps its constraint test spent: three per candidate in the flag form, one per cell read
     * in the scanning form.
     */
    public record Result(int[][] grid, int calls, int depth, long work) { }

    private Sudoku() { }

    /** The grid solved with a flag per digit for each row, column and box. */
    public static Result byConstraints(int[][] puzzle) {
        int[][] grid = copy(puzzle);
        boolean[][] rows = new boolean[SIZE][SIZE + 1];
        boolean[][] columns = new boolean[SIZE][SIZE + 1];
        boolean[][] boxes = new boolean[SIZE][SIZE + 1];
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                int digit = grid[row][column];
                if (digit == 0) {
                    continue;
                }
                if (rows[row][digit] || columns[column][digit] || boxes[box(row, column)][digit]) {
                    throw new IllegalArgumentException("the puzzle already repeats a digit");
                }
                rows[row][digit] = true;
                columns[column][digit] = true;
                boxes[box(row, column)][digit] = true;
            }
        }
        long[] counter = new long[3];
        boolean solved = flagSearch(grid, rows, columns, boxes, 0, counter);
        return new Result(solved ? grid : null, (int) counter[0], (int) counter[1], counter[2]);
    }

    private static boolean flagSearch(int[][] grid, boolean[][] rows, boolean[][] columns, boolean[][] boxes,
            int placed, long[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], placed);
        int[] empty = firstEmpty(grid);
        if (empty == null) {
            return true;
        }
        int row = empty[0];
        int column = empty[1];
        int box = box(row, column);
        for (int digit = 1; digit <= SIZE; digit++) {
            counter[2] += 3;
            if (rows[row][digit] || columns[column][digit] || boxes[box][digit]) {
                continue;
            }
            rows[row][digit] = true;
            columns[column][digit] = true;
            boxes[box][digit] = true;
            grid[row][column] = digit;
            if (flagSearch(grid, rows, columns, boxes, placed + 1, counter)) {
                return true;
            }
            grid[row][column] = 0;
            rows[row][digit] = false;
            columns[column][digit] = false;
            boxes[box][digit] = false;
        }
        return false;
    }

    /** The grid solved by walking the row, the column and the box of every candidate. */
    public static Result byScan(int[][] puzzle) {
        int[][] grid = copy(puzzle);
        if (!fits(grid)) {
            throw new IllegalArgumentException("the puzzle already repeats a digit");
        }
        long[] counter = new long[3];
        boolean solved = scanSearch(grid, 0, counter);
        return new Result(solved ? grid : null, (int) counter[0], (int) counter[1], counter[2]);
    }

    private static boolean scanSearch(int[][] grid, int placed, long[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], placed);
        int[] empty = firstEmpty(grid);
        if (empty == null) {
            return true;
        }
        int row = empty[0];
        int column = empty[1];
        for (int digit = 1; digit <= SIZE; digit++) {
            if (!allowedByScan(grid, row, column, digit, counter)) {
                continue;
            }
            grid[row][column] = digit;
            if (scanSearch(grid, placed + 1, counter)) {
                return true;
            }
            grid[row][column] = 0;
        }
        return false;
    }

    private static boolean allowedByScan(int[][] grid, int row, int column, int digit, long[] counter) {
        for (int index = 0; index < SIZE; index++) {
            counter[2]++;
            if (grid[row][index] == digit) {
                return false;
            }
        }
        for (int index = 0; index < SIZE; index++) {
            counter[2]++;
            if (grid[index][column] == digit) {
                return false;
            }
        }
        int boxRow = (row / 3) * 3;
        int boxColumn = (column / 3) * 3;
        for (int down = 0; down < 3; down++) {
            for (int across = 0; across < 3; across++) {
                counter[2]++;
                if (grid[boxRow + down][boxColumn + across] == digit) {
                    return false;
                }
            }
        }
        return true;
    }

    /** The first empty cell in row order, or null when the grid has none. */
    public static int[] firstEmpty(int[][] grid) {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                if (grid[row][column] == 0) {
                    return new int[] {row, column};
                }
            }
        }
        return null;
    }

    /** How many cells are still empty. */
    public static int emptyCells(int[][] grid) {
        int empty = 0;
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                if (grid[row][column] == 0) {
                    empty++;
                }
            }
        }
        return empty;
    }

    /** True when the grid is full and every row, column and box holds one to nine. */
    public static boolean isSolution(int[][] grid) {
        if (grid == null || grid.length != SIZE) {
            return false;
        }
        for (int row = 0; row < SIZE; row++) {
            if (grid[row] == null || grid[row].length != SIZE) {
                return false;
            }
        }
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                int digit = grid[row][column];
                if (digit < 1 || digit > SIZE) {
                    return false;
                }
                for (int index = 0; index < SIZE; index++) {
                    if (index != column && grid[row][index] == digit) {
                        return false;
                    }
                    if (index != row && grid[index][column] == digit) {
                        return false;
                    }
                }
                int boxRow = (row / 3) * 3;
                int boxColumn = (column / 3) * 3;
                for (int down = 0; down < 3; down++) {
                    for (int across = 0; across < 3; across++) {
                        int otherRow = boxRow + down;
                        int otherColumn = boxColumn + across;
                        if ((otherRow != row || otherColumn != column) && grid[otherRow][otherColumn] == digit) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    /** The grid drawn one row per line, with a dot for an empty cell. */
    public static List<String> draw(int[][] grid) {
        List<String> lines = new ArrayList<>();
        for (int row = 0; row < SIZE; row++) {
            StringBuilder line = new StringBuilder();
            for (int column = 0; column < SIZE; column++) {
                line.append(grid[row][column] == 0 ? '.' : (char) ('0' + grid[row][column]));
            }
            lines.add(line.toString());
        }
        return lines;
    }

    private static int box(int row, int column) {
        return (row / 3) * 3 + column / 3;
    }

    private static boolean fits(int[][] grid) {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                int digit = grid[row][column];
                if (digit == 0) {
                    continue;
                }
                for (int index = 0; index < SIZE; index++) {
                    if (index != column && grid[row][index] == digit) {
                        return false;
                    }
                    if (index != row && grid[index][column] == digit) {
                        return false;
                    }
                }
                int boxRow = (row / 3) * 3;
                int boxColumn = (column / 3) * 3;
                for (int down = 0; down < 3; down++) {
                    for (int across = 0; across < 3; across++) {
                        int otherRow = boxRow + down;
                        int otherColumn = boxColumn + across;
                        if ((otherRow != row || otherColumn != column) && grid[otherRow][otherColumn] == digit) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private static int[][] copy(int[][] puzzle) {
        if (puzzle == null || puzzle.length != SIZE) {
            throw new IllegalArgumentException("a sudoku grid is nine rows of nine digits");
        }
        int[][] grid = new int[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            if (puzzle[row] == null || puzzle[row].length != SIZE) {
                throw new IllegalArgumentException("a sudoku grid is nine rows of nine digits");
            }
            for (int column = 0; column < SIZE; column++) {
                int digit = puzzle[row][column];
                if (digit < 0 || digit > SIZE) {
                    throw new IllegalArgumentException("a cell holds a digit from zero to nine");
                }
                grid[row][column] = digit;
            }
        }
        return grid;
    }
}
