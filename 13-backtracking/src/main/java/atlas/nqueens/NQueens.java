package atlas.nqueens;

import java.util.ArrayList;
import java.util.List;

/**
 * N-Queens: place n queens on an n by n board so that no two share a column or a diagonal.
 * One queen is placed per row, so rows never clash and only three constraints remain. The scanning
 * form tests a candidate column against every queen already placed. The tracking form keeps three
 * boolean arrays, one for the columns, one for the diagonals that run down to the right and one for
 * the diagonals that run down to the left, so a candidate costs three lookups and nothing else.
 */
public final class NQueens {
    /** The largest board the lesson accepts, because the number of solutions grows quickly. */
    public static final int MAX_N = 12;

    /**
     * The answers of one search, with the number of calls it made, the most queens it placed, and
     * the unit steps its constraint test spent: one step per placed queen compared by the scanning
     * form, and one step per array lookup by the tracking form.
     */
    public record Result(List<int[]> solutions, int calls, int depth, long work) { }

    private NQueens() { }

    /** Every solution found by testing each candidate column against the queens already placed. */
    public static Result byChecks(int n) {
        check(n);
        List<int[]> out = new ArrayList<>();
        int[] placed = new int[n];
        long[] counter = new long[3];
        checkSearch(placed, 0, out, counter);
        return new Result(out, (int) counter[0], (int) counter[1], counter[2]);
    }

    private static void checkSearch(int[] placed, int row, List<int[]> out, long[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], row);
        if (row == placed.length) {
            out.add(placed.clone());
            return;
        }
        for (int column = 0; column < placed.length; column++) {
            if (!allowedByChecks(placed, row, column, counter)) {
                continue;
            }
            placed[row] = column;
            checkSearch(placed, row + 1, out, counter);
        }
    }

    private static boolean allowedByChecks(int[] placed, int row, int column, long[] counter) {
        for (int earlier = 0; earlier < row; earlier++) {
            counter[2]++;
            if (placed[earlier] == column || Math.abs(placed[earlier] - column) == row - earlier) {
                return false;
            }
        }
        return true;
    }

    /** Every solution found with three boolean arrays instead of a scan over the placed queens. */
    public static Result byTracking(int n) {
        check(n);
        List<int[]> out = new ArrayList<>();
        int[] placed = new int[n];
        boolean[] columns = new boolean[n];
        boolean[] downRight = new boolean[2 * n];
        boolean[] downLeft = new boolean[2 * n];
        long[] counter = new long[3];
        trackSearch(placed, 0, columns, downRight, downLeft, out, counter);
        return new Result(out, (int) counter[0], (int) counter[1], counter[2]);
    }

    private static void trackSearch(int[] placed, int row, boolean[] columns, boolean[] downRight,
            boolean[] downLeft, List<int[]> out, long[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], row);
        if (row == placed.length) {
            out.add(placed.clone());
            return;
        }
        for (int column = 0; column < placed.length; column++) {
            int right = row + column;
            int left = row - column + placed.length - 1;
            counter[2] += 3;
            if (columns[column] || downRight[right] || downLeft[left]) {
                continue;
            }
            columns[column] = true;
            downRight[right] = true;
            downLeft[left] = true;
            placed[row] = column;
            trackSearch(placed, row + 1, columns, downRight, downLeft, out, counter);
            columns[column] = false;
            downRight[right] = false;
            downLeft[left] = false;
        }
    }

    /** How many solutions the board has, counted with the tracking form and no list of answers. */
    public static int count(int n) {
        check(n);
        return byTracking(n).solutions().size();
    }

    /** The first solution the tracking form reaches, or null when the board has none. */
    public static int[] first(int n) {
        check(n);
        List<int[]> found = byTracking(n).solutions();
        return found.isEmpty() ? null : found.get(0);
    }

    /** True when the placement holds no two queens in one column or on one diagonal. */
    public static boolean isSolution(int[] placed) {
        for (int row = 0; row < placed.length; row++) {
            if (placed[row] < 0 || placed[row] >= placed.length) {
                return false;
            }
            for (int earlier = 0; earlier < row; earlier++) {
                if (placed[earlier] == placed[row]
                        || Math.abs(placed[earlier] - placed[row]) == row - earlier) {
                    return false;
                }
            }
        }
        return true;
    }

    /** The board drawn with a Q on every queen, for reading a small answer. */
    public static List<String> board(int[] placed) {
        List<String> rows = new ArrayList<>();
        for (int row = 0; row < placed.length; row++) {
            StringBuilder line = new StringBuilder();
            for (int column = 0; column < placed.length; column++) {
                line.append(placed[row] == column ? 'Q' : '.');
            }
            rows.add(line.toString());
        }
        return rows;
    }

    private static void check(int n) {
        if (n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("n must be between 1 and " + MAX_N);
        }
    }
}
