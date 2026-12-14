package atlas.imos;

import java.util.Arrays;
import java.util.Objects;

/** Imos method: mark every inclusive range update on a difference array, then read answers from one running prefix. */
public final class Imos {
    private Imos() { }

    /** Marks +delta on the inclusive range [l, r]; diff must have one spare cell, so diff.length > r + 1. */
    public static void addRange(long[] diff, int l, int r, long delta) {
        Objects.requireNonNull(diff, "diff");
        if (l < 0 || r < l || r + 1 >= diff.length) throw new IllegalArgumentException("range outside the line");
        diff[l] += delta;
        diff[r + 1] -= delta;
    }

    /** Marks +delta on the inclusive cyclic range [l, r] of a circle with diff.length - 1 points. */
    public static void addCyclic(long[] diff, int l, int r, long delta) {
        Objects.requireNonNull(diff, "diff");
        int n = diff.length - 1;
        if (n < 1 || l < 0 || r < 0 || l >= n || r >= n) throw new IllegalArgumentException("point outside the circle");
        if (l <= r) {
            addRange(diff, l, r, delta);
        } else {
            addRange(diff, l, n - 1, delta);
            addRange(diff, 0, r, delta);
        }
    }

    /** The running prefix values, one per point of the line, dropping the spare cell. */
    public static long[] sweep(long[] diff) {
        Objects.requireNonNull(diff, "diff");
        long[] values = new long[diff.length - 1];
        long run = 0;
        for (int i = 0; i < values.length; i++) {
            run += diff[i];
            values[i] = run;
        }
        return values;
    }

    /** The values after applying each inclusive update [l, r, delta] to a zero line of n points. */
    public static long[] applyUpdates(int n, int[][] updates) {
        Objects.requireNonNull(updates, "updates");
        if (n < 0) throw new IllegalArgumentException("negative length");
        long[] diff = new long[n + 1];
        for (int[] u : updates) {
            Objects.requireNonNull(u, "update");
            if (u.length != 3) throw new IllegalArgumentException("update must be [l, r, delta]");
            addRange(diff, u[0], u[1], u[2]);
        }
        return sweep(diff);
    }

    /** How many points carry a positive running total. */
    public static int countPositive(long[] values) {
        Objects.requireNonNull(values, "values");
        int count = 0;
        for (long v : values) if (v > 0) count++;
        return count;
    }

    /** How many points are covered by at least one of the given inclusive intervals. */
    public static int coveredCount(int n, int[][] intervals) {
        long[] values = applyUpdates(n, toUpdates(intervals));
        return countPositive(values);
    }

    /** The largest running total. */
    public static long maxValue(long[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) throw new IllegalArgumentException("empty line");
        long best = values[0];
        for (long v : values) best = Math.max(best, v);
        return best;
    }

    /** The smallest index whose running total equals the maximum. */
    public static int argmaxFirst(long[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) throw new IllegalArgumentException("empty line");
        int best = 0;
        for (int i = 1; i < values.length; i++) if (values[i] > values[best]) best = i;
        return best;
    }

    private static int[][] toUpdates(int[][] intervals) {
        Objects.requireNonNull(intervals, "intervals");
        int[][] updates = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            int[] iv = Objects.requireNonNull(intervals[i], "interval");
            if (iv.length != 2) throw new IllegalArgumentException("interval must be [l, r]");
            updates[i] = new int[] {iv[0], iv[1], 1};
        }
        return updates;
    }

    /** The exact ledger example from the lesson, exposed for tests. */
    static long[] ledgerValues() {
        return applyUpdates(10, new int[][] {{1, 4, 2}, {3, 6, 3}, {6, 8, 1}});
    }

    static {
        long[] expected = {0, 2, 2, 5, 5, 3, 4, 1, 1, 0};
        if (!Arrays.equals(expected, ledgerValues())) throw new AssertionError("ledger drift");
    }
}
