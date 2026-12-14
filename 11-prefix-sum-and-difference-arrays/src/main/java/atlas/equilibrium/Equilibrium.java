package atlas.equilibrium;

import java.util.Arrays;
import java.util.Objects;

/** Total-sum balance: with the total known, the sum on each side of an index needs only a running left sum. */
public final class Equilibrium {
    private static final long MOD = 1_000_000_007L;

    private Equilibrium() { }

    /** The sum of all values, as a long so that large values cannot overflow. */
    public static long total(int[] a) {
        Objects.requireNonNull(a, "a");
        long sum = 0;
        for (int v : a) sum += v;
        return sum;
    }

    /** The leftmost index whose left sum equals its right sum, both without the value at the index, or -1. */
    public static int firstIndex(int[] a) {
        long total = total(a), left = 0;
        for (int i = 0; i < a.length; i++) {
            if (left == total - left - a[i]) return i;
            left += a[i];
        }
        return -1;
    }

    /** Every index whose left sum equals its right sum, in increasing order. */
    public static int[] allIndices(int[] a) {
        long total = total(a), left = 0;
        int[] found = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (left == total - left - a[i]) found[count++] = i;
            left += a[i];
        }
        return Arrays.copyOf(found, count);
    }

    /** For each index, the absolute difference between the sum on its left and the sum on its right. */
    public static long[] leftRightDifferences(int[] a) {
        long total = total(a), left = 0;
        long[] gap = new long[a.length];
        for (int i = 0; i < a.length; i++) {
            long right = total - left - a[i];
            gap[i] = Math.abs(left - right);
            left += a[i];
        }
        return gap;
    }

    /** The smallest index whose average gap is smallest: |average of the first i + 1 - average of the rest|, both rounded down, an empty rest counting as 0. */
    public static int minAverageDifferenceIndex(int[] a) {
        if (a.length == 0) throw new IllegalArgumentException("need one value");
        int n = a.length;
        long total = total(a), left = 0, bestGap = Long.MAX_VALUE;
        int bestIndex = 0;
        for (int i = 0; i < n; i++) {
            left += a[i];
            long leftAverage = left / (i + 1);
            long rightAverage = i == n - 1 ? 0 : (total - left) / (n - i - 1);
            long gap = Math.abs(leftAverage - rightAverage);
            if (gap < bestGap) {
                bestGap = gap;
                bestIndex = i;
            }
        }
        return bestIndex;
    }

    /** Ways to cut non-negative values into three non-empty parts with left sum at most middle sum at most right sum, modulo 10^9 + 7. */
    public static int goodSplits(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        if (n < 3) return 0;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + a[i];
        long total = pre[n], count = 0;
        int lo = 1, hi = 0;
        for (int i = 1; i <= n - 2; i++) {
            if (lo < i + 1) lo = i + 1;
            while (lo <= n - 1 && pre[lo] < 2 * pre[i]) lo++;
            if (hi < i) hi = i;
            while (hi + 1 <= n - 1 && 2 * pre[hi + 1] <= total + pre[i]) hi++;
            if (hi >= lo) count += hi - lo + 1;
        }
        return (int) (count % MOD);
    }
}
