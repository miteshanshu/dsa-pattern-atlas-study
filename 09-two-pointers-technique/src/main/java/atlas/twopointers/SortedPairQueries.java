package atlas.twopointers;

import java.util.Objects;

/** Queries over occurrence positions in a nondecreasing array; never mutates it. */
public final class SortedPairQueries {
    private SortedPairQueries() {}

    /** Reuses the checked endpoint walk; its first equality is any valid witness. */
    public static OppositeEnds.Pair anyWitness(int[] values, long target) {
        return OppositeEnds.sortedPair(values, target);
    }

    /** Smallest first index, then smallest second index. Null means no pair. */
    public static OppositeEnds.Pair firstWitnessByBinarySearch(int[] values, long target) {
        requireSorted(values);
        for (int first = 0; first + 1 < values.length; first++) {
            int low = first + 1, high = values.length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                long sum = (long) values[first] + values[middle];
                if (sum < target) low = middle + 1;
                else high = middle;
            }
            if (low < values.length && (long) values[first] + values[low] == target)
                return new OppositeEnds.Pair(first, low);
        }
        return null;
    }

    /** Counts all index pairs i < j with mathematical sum strictly below target. */
    public static long countBelow(int[] values, long target) {
        requireSorted(values);
        return countBoundary(values, target, false);
    }

    /** Counts sums in the inclusive interval, without subtracting one from lower. */
    public static long countInRange(int[] values, long lower, long upper) {
        requireSorted(values);
        if (lower > upper) throw new IllegalArgumentException("reversed sum interval");
        return countBoundary(values, upper, true) - countBoundary(values, lower, false);
    }

    private static long countBoundary(int[] values, long target, boolean inclusive) {
        int left = 0, right = values.length - 1;
        long count = 0;
        while (left < right) {
            long sum = (long) values[left] + values[right];
            if (sum < target || (inclusive && sum == target)) {
                // Every partner from left+1 through right completes this row.
                count += right - left;
                left++;
            } else {
                right--;
            }
        }
        return count;
    }

    private static void requireSorted(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1])
                throw new IllegalArgumentException("array is not sorted");
    }
}
