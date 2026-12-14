package atlas.nqueens;

import java.util.ArrayList;
import java.util.List;

/**
 * A second way to count the boards, used only by the tests: walk every arrangement of the columns
 * as if it were a permutation of the rows, which already keeps the columns apart, and keep the ones
 * whose diagonals are free. It shares no code with the lesson search.
 */
public final class NQueensOracle {
    private NQueensOracle() { }

    /** Every solution of the n by n board, found by walking the permutations of the columns. */
    public static List<int[]> solutions(int n) {
        int[] columns = new int[n];
        for (int index = 0; index < n; index++) {
            columns[index] = index;
        }
        List<int[]> out = new ArrayList<>();
        walk(columns, 0, out);
        return out;
    }

    private static void walk(int[] columns, int index, List<int[]> out) {
        if (index == columns.length) {
            if (diagonalsFree(columns)) {
                out.add(columns.clone());
            }
            return;
        }
        for (int pick = index; pick < columns.length; pick++) {
            swap(columns, index, pick);
            walk(columns, index + 1, out);
            swap(columns, index, pick);
        }
    }

    private static boolean diagonalsFree(int[] columns) {
        for (int row = 0; row < columns.length; row++) {
            for (int earlier = 0; earlier < row; earlier++) {
                if (Math.abs(columns[earlier] - columns[row]) == row - earlier) {
                    return false;
                }
            }
        }
        return true;
    }

    /** The solutions written as sorted text, so two runs can be compared whatever order they used. */
    public static List<String> sortedText(List<int[]> solutions) {
        List<String> out = new ArrayList<>();
        for (int[] one : solutions) {
            StringBuilder text = new StringBuilder("[");
            for (int index = 0; index < one.length; index++) {
                if (index > 0) {
                    text.append(", ");
                }
                text.append(one[index]);
            }
            out.add(text.append(']').toString());
        }
        out.sort(null);
        return out;
    }

    private static void swap(int[] values, int one, int other) {
        int held = values[one];
        values[one] = values[other];
        values[other] = held;
    }
}
