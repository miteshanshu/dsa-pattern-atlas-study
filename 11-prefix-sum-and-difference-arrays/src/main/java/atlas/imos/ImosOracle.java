package atlas.imos;

import java.util.Objects;

/** Direct cell-walk oracle for the Imos method: touch every covered point, then answer plainly. */
public final class ImosOracle {
    private ImosOracle() { }

    /** The values after applying each inclusive update [l, r, delta] by touching every point it covers. */
    public static long[] applyUpdates(int n, int[][] updates) {
        Objects.requireNonNull(updates, "updates");
        if (n < 0) throw new IllegalArgumentException("negative length");
        long[] values = new long[n];
        for (int[] u : updates) {
            Objects.requireNonNull(u, "update");
            if (u.length != 3) throw new IllegalArgumentException("update must be [l, r, delta]");
            if (u[0] < 0 || u[1] < u[0] || u[1] >= n) throw new IllegalArgumentException("update outside the line");
            for (int i = u[0]; i <= u[1]; i++) values[i] += u[2];
        }
        return values;
    }

    /** How many points are covered by at least one interval, by marking each covered point. */
    public static int coveredCount(int n, int[][] intervals) {
        return (int) java.util.Arrays.stream(applyUpdates(n, toUpdates(intervals))).filter(v -> v > 0).count();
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
}
