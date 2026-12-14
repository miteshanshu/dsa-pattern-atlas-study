/** Template: mark every inclusive range update on a difference array, then read answers from one running prefix. */
public final class ImosTemplate {
    private ImosTemplate() { }

    /** Marks +delta on the inclusive range [l, r]; diff has one spare cell, so diff.length > r + 1. */
    public static void addRange(long[] diff, int l, int r, long delta) {
        diff[l] += delta;
        diff[r + 1] -= delta;
    }

    /** Marks +delta on the inclusive cyclic range [l, r] of a circle with diff.length - 1 points. */
    public static void addCyclic(long[] diff, int l, int r, long delta) {
        if (l <= r) {
            addRange(diff, l, r, delta);
        } else {
            addRange(diff, l, diff.length - 2, delta);
            addRange(diff, 0, r, delta);
        }
    }

    /** The running prefix values, one per point of the line, dropping the spare cell. */
    public static long[] sweep(long[] diff) {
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
        long[] diff = new long[n + 1];
        for (int[] u : updates) addRange(diff, u[0], u[1], u[2]);
        return sweep(diff);
    }

    /** How many points are covered by at least one of the given inclusive intervals. */
    public static int coveredCount(int n, int[][] intervals) {
        long[] diff = new long[n + 1];
        for (int[] iv : intervals) addRange(diff, iv[0], iv[1], 1);
        int count = 0;
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            if (run > 0) count++;
        }
        return count;
    }
}
