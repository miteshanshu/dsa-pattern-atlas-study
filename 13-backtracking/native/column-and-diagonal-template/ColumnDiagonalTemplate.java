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
