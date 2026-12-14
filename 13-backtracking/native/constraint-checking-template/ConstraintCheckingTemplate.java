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
