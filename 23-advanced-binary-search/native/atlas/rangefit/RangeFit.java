package atlas.rangefit;

import java.util.Arrays;

/**
 * Binary search over a level whose cost is read from a prefix sum, so one
 * candidate is priced with two lookups and a subtraction.
 */
public final class RangeFit {

    private RangeFit() {
    }

    /**
     * The highest level every value can be raised to for the budget, where a
     * value below the level costs the difference and a value at or above it
     * costs nothing.
     */
    public static long raiseTo(int[] heights, long budget) {
        if (heights == null) {
            throw new IllegalArgumentException("heights are required");
        }
        if (budget < 0) {
            throw new IllegalArgumentException("the budget must not be negative");
        }
        if (heights.length == 0) {
            return 0;
        }
        int[] sorted = heights.clone();
        Arrays.sort(sorted);
        long[] prefix = prefix(sorted);
        long low = sorted[0];
        long high = sorted[sorted.length - 1] + budget;
        while (low < high) {
            long middle = (low + high + 1) / 2;
            if (cost(sorted, prefix, middle) <= budget) {
                low = middle;
            } else {
                high = middle - 1;
            }
        }
        return low;
    }

    /** The cost of raising every value below the level up to it. */
    static long cost(int[] sorted, long[] prefix, long level) {
        int below = lowerBound(sorted, level);
        return level * below - prefix[below];
    }

    /** Prefix sums, one longer than the array so a range is one subtraction. */
    static long[] prefix(int[] sorted) {
        int n = sorted.length;
        long[] sums = new long[n + 1];
        for (int i = 0; i < n; i++) {
            sums[i + 1] = sums[i] + sorted[i];
        }
        return sums;
    }

    /** The first index whose value is at least the given one. */
    static int lowerBound(int[] sorted, long value) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) / 2;
            if (sorted[middle] < value) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
