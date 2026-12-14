package atlas.expand;

import java.util.Arrays;

/** 2563. Count the Number of Fair Pairs. */
public final class Q2563 {
    private Q2563() {
    }

    public static long countFairPairs(int[] nums, int lower, int upper) {
        if (nums == null) {
            throw new IllegalArgumentException("the values are required");
        }
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long total = 0;
        for (int i = 0; i < sorted.length; i++) {
            long low = (long) lower - sorted[i];
            long high = (long) upper - sorted[i];
            int from = firstAtLeast(sorted, i + 1, low);
            int to = firstAbove(sorted, i + 1, high);
            if (to > from) {
                total += to - from;
            }
        }
        return total;
    }

    private static int firstAtLeast(int[] sorted, int from, long value) {
        int low = from;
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

    private static int firstAbove(int[] sorted, int from, long value) {
        int low = from;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) / 2;
            if (sorted[middle] <= value) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
