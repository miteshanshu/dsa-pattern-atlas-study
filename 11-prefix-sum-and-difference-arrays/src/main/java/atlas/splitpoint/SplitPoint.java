package atlas.splitpoint;

import java.util.Objects;

/** Split-point optimisation: the best value of the left part and of the right part at every cut, combined at each cut. */
public final class SplitPoint {
    private SplitPoint() { }

    /** out[i] is the largest sum of a non-empty contiguous run inside a[0..i]. */
    public static long[] prefixBestSubarray(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] out = new long[a.length];
        long endingHere = 0;
        for (int i = 0; i < a.length; i++) {
            endingHere = i == 0 ? a[0] : Math.max(a[i], endingHere + a[i]);
            out[i] = i == 0 ? endingHere : Math.max(out[i - 1], endingHere);
        }
        return out;
    }

    /** out[i] is the largest sum of a non-empty contiguous run inside a[i..n-1]. */
    public static long[] suffixBestSubarray(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        long[] out = new long[n];
        long startingHere = 0;
        for (int i = n - 1; i >= 0; i--) {
            startingHere = i == n - 1 ? a[i] : Math.max(a[i], startingHere + a[i]);
            out[i] = i == n - 1 ? startingHere : Math.max(out[i + 1], startingHere);
        }
        return out;
    }

    /** The largest left[k - 1] + right[k] over every cut k, 1 <= k < n. Both arrays must have the same length of at least 2. */
    public static long bestAtCut(long[] left, long[] right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        if (left.length != right.length || left.length < 2) throw new IllegalArgumentException("need two equal arrays of length 2 or more");
        long best = Long.MIN_VALUE;
        for (int k = 1; k < left.length; k++) best = Math.max(best, left[k - 1] + right[k]);
        return best;
    }

    /** The smallest cut k, 1 <= k < n, where left[k - 1] + right[k] reaches the best value. */
    public static int bestCut(long[] left, long[] right) {
        long best = bestAtCut(left, right);
        for (int k = 1; k < left.length; k++) if (left[k - 1] + right[k] == best) return k;
        throw new AssertionError("a best cut always exists");
    }

    /** The largest total of two non-overlapping non-empty contiguous runs, one on each side of some cut. */
    public static long bestTwoSubarrays(int[] a) {
        Objects.requireNonNull(a, "a");
        return bestAtCut(prefixBestSubarray(a), suffixBestSubarray(a));
    }

    /** The smallest cut that reaches the best total of the two runs. */
    public static int bestTwoSubarraysCut(int[] a) {
        Objects.requireNonNull(a, "a");
        return bestCut(prefixBestSubarray(a), suffixBestSubarray(a));
    }

    /** The exact lesson example, exposed for tests. */
    static long lessonBest() {
        return bestTwoSubarrays(new int[] {3, -1, 4, -2, 5, -3});
    }

    static {
        if (lessonBest() != 11) throw new AssertionError("lesson drift");
    }
}
