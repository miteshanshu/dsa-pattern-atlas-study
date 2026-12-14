package atlas.expand;

import java.util.function.LongPredicate;

/**
 * Range expansion followed by a binary search, for a bound that is not
 * known in advance. The expansion doubles a probe until it passes the
 * target, so the range is found in a logarithmic number of steps, and the
 * binary search then works inside the last bracket only.
 */
public final class Expand {
    private Expand() {
    }

    /** The first index whose value is at least the target, or -1. */
    public static int firstAtLeast(int[] sorted, int target) {
        if (sorted == null) {
            throw new IllegalArgumentException("the values are required");
        }
        int n = sorted.length;
        for (int i = 1; i < n; i++) {
            if (sorted[i] < sorted[i - 1]) {
                throw new IllegalArgumentException("the values must be sorted");
            }
        }
        if (n == 0) {
            return -1;
        }
        int probe = 1;
        while (probe < n && sorted[probe] < target) {
            probe *= 2;
        }
        int low = probe / 2;
        int high = Math.min(probe, n - 1);
        if (sorted[high] < target) {
            return -1;
        }
        while (low < high) {
            int middle = (low + high) / 2;
            if (sorted[middle] < target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return sorted[low] >= target ? low : -1;
    }

    /** The first count in one to the limit whose test holds, or -1. */
    public static long firstTrue(LongPredicate holds, long limit) {
        if (holds == null) {
            throw new IllegalArgumentException("the test is required");
        }
        if (limit < 1) {
            throw new IllegalArgumentException("the limit must be positive");
        }
        long probe = 1;
        while (probe < limit && !holds.test(probe)) {
            probe *= 2;
        }
        if (!holds.test(probe)) {
            return -1;
        }
        long low = probe / 2;
        long high = probe;
        while (low < high) {
            long middle = (low + high) / 2;
            if (holds.test(middle)) {
                high = middle;
            } else {
                low = middle + 1;
            }
        }
        return low;
    }
}
