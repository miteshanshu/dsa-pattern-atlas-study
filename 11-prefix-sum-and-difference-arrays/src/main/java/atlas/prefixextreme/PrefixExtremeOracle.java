package atlas.prefixextreme;

import java.util.Objects;

/** Direct scan oracle for precomputed extremes: rescan the whole prefix or suffix for every cell. */
public final class PrefixExtremeOracle {
    private PrefixExtremeOracle() { }

    /** The largest of a[from..to], by scanning. */
    public static int maxOf(int[] a, int from, int to) {
        Objects.requireNonNull(a, "a");
        if (from < 0 || to < from || to >= a.length) throw new IllegalArgumentException("range outside the array");
        int best = a[from];
        for (int i = from; i <= to; i++) best = Math.max(best, a[i]);
        return best;
    }

    /** The smallest of a[from..to], by scanning. */
    public static int minOf(int[] a, int from, int to) {
        Objects.requireNonNull(a, "a");
        if (from < 0 || to < from || to >= a.length) throw new IllegalArgumentException("range outside the array");
        int best = a[from];
        for (int i = from; i <= to; i++) best = Math.min(best, a[i]);
        return best;
    }

    /** The smallest left length k with every left element at most every right element, by checking every pair; -1 if none. */
    public static int smallestSplit(int[] a) {
        Objects.requireNonNull(a, "a");
        for (int k = 1; k < a.length; k++) {
            boolean ok = true;
            for (int i = 0; i < k && ok; i++) for (int j = k; j < a.length; j++) if (a[i] > a[j]) { ok = false; break; }
            if (ok) return k;
        }
        return -1;
    }
}
