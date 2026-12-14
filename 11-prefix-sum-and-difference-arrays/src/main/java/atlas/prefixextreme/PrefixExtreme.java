package atlas.prefixextreme;

import java.util.Arrays;
import java.util.Objects;

/** Precomputed extremes: running maximum and minimum from either end, so a column reads both sides in one cell each. */
public final class PrefixExtreme {
    private PrefixExtreme() { }

    /** out[i] is the largest of a[0..i]. */
    public static int[] prefixMax(int[] a) {
        Objects.requireNonNull(a, "a");
        int[] out = new int[a.length];
        for (int i = 0; i < a.length; i++) out[i] = i == 0 ? a[0] : Math.max(out[i - 1], a[i]);
        return out;
    }

    /** out[i] is the smallest of a[0..i]. */
    public static int[] prefixMin(int[] a) {
        Objects.requireNonNull(a, "a");
        int[] out = new int[a.length];
        for (int i = 0; i < a.length; i++) out[i] = i == 0 ? a[0] : Math.min(out[i - 1], a[i]);
        return out;
    }

    /** out[i] is the largest of a[i..n-1]. */
    public static int[] suffixMax(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        int[] out = new int[n];
        for (int i = n - 1; i >= 0; i--) out[i] = i == n - 1 ? a[i] : Math.max(out[i + 1], a[i]);
        return out;
    }

    /** out[i] is the smallest of a[i..n-1]. */
    public static int[] suffixMin(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        int[] out = new int[n];
        for (int i = n - 1; i >= 0; i--) out[i] = i == n - 1 ? a[i] : Math.min(out[i + 1], a[i]);
        return out;
    }

    /** The smallest left length k, 1 <= k < n, where every element of a[0..k-1] is at most every element of a[k..n-1]; -1 if none. */
    public static int smallestSplit(int[] a) {
        Objects.requireNonNull(a, "a");
        if (a.length < 2) return -1;
        int[] leftMax = prefixMax(a);
        int[] rightMin = suffixMin(a);
        for (int k = 1; k < a.length; k++) if (leftMax[k - 1] <= rightMin[k]) return k;
        return -1;
    }

    /** The exact lesson example, exposed for tests. */
    static int[] lessonPrefixMax() {
        return prefixMax(new int[] {2, 1, 4, 3, 6, 5, 8, 7});
    }

    static {
        if (!Arrays.equals(new int[] {2, 2, 4, 4, 6, 6, 8, 8}, lessonPrefixMax())) throw new AssertionError("lesson drift");
    }
}
