package atlas.splitpoint;

import java.util.Objects;

/** Direct scan oracle for split-point optimisation: try every cut and rescan both sides. */
public final class SplitPointOracle {
    private SplitPointOracle() { }

    /** The largest sum of a non-empty run inside a[from..to], by trying every run. */
    public static long bestRunIn(int[] a, int from, int to) {
        Objects.requireNonNull(a, "a");
        if (from < 0 || to < from || to >= a.length) throw new IllegalArgumentException("range outside the array");
        long best = Long.MIN_VALUE;
        for (int i = from; i <= to; i++) {
            long sum = 0;
            for (int j = i; j <= to; j++) {
                sum += a[j];
                best = Math.max(best, sum);
            }
        }
        return best;
    }

    /** The largest total of two non-overlapping non-empty runs, by trying every pair of runs. */
    public static long bestTwoRunsByPairs(int[] a) {
        Objects.requireNonNull(a, "a");
        if (a.length < 2) throw new IllegalArgumentException("need at least two elements");
        long best = Long.MIN_VALUE;
        for (int i = 0; i < a.length; i++) for (int j = i; j < a.length; j++) {
            long first = 0;
            for (int x = i; x <= j; x++) first += a[x];
            for (int k = j + 1; k < a.length; k++) for (int l = k; l < a.length; l++) {
                long second = 0;
                for (int x = k; x <= l; x++) second += a[x];
                best = Math.max(best, first + second);
            }
        }
        return best;
    }

    /** The same answer by trying every cut and rescanning both sides. */
    public static long bestTwoRunsByCuts(int[] a) {
        Objects.requireNonNull(a, "a");
        if (a.length < 2) throw new IllegalArgumentException("need at least two elements");
        long best = Long.MIN_VALUE;
        for (int k = 1; k < a.length; k++) best = Math.max(best, bestRunIn(a, 0, k - 1) + bestRunIn(a, k, a.length - 1));
        return best;
    }
}
