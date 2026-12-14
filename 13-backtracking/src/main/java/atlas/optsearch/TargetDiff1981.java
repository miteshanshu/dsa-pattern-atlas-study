package atlas.optsearch;

import java.util.Arrays;
import java.util.HashSet;

/**
 * Problem 1981: choose one number from each row so that the sum is as close to the target as possible. The walk takes
 * a row at a time, keeps the best distance found, cuts a branch whose distance is already as large as the best one,
 * and remembers the sums it has already tried at a row so the same state is not walked twice.
 */
public final class TargetDiff1981 {
    private int best;
    private int target;
    private int[][] rows;
    private HashSet<Long>[] seen;

    public int minimizeTheDifference(int[][] mat, int target) {
        this.target = target;
        rows = new int[mat.length][];
        for (int r = 0; r < mat.length; r++) {
            int[] sorted = mat[r].clone();
            Arrays.sort(sorted);
            int keep = 0;
            for (int i = 0; i < sorted.length; i++) {
                if (i == 0 || sorted[i] != sorted[i - 1]) {
                    sorted[keep++] = sorted[i];
                }
            }
            rows[r] = Arrays.copyOf(sorted, keep);
        }
        best = Integer.MAX_VALUE;
        seen = new HashSet[rows.length];
        for (int r = 0; r < rows.length; r++) {
            seen[r] = new HashSet<>();
        }
        walk(0, 0);
        return best;
    }

    private void walk(int row, int sum) {
        if (sum - target >= best) {
            return;
        }
        if (row == rows.length) {
            best = Math.min(best, Math.abs(sum - target));
            return;
        }
        if (!seen[row].add((long) sum)) {
            return;
        }
        for (int value : rows[row]) {
            walk(row + 1, sum + value);
        }
    }
}
