package atlas.twopointers;

import java.util.Arrays;
import java.util.Objects;

/** Rank counts index pairs, including pairs with equal values. Never sorts the caller's array. */
public final class PairDistanceRanks {
    private PairDistanceRanks() {}

    public static long kth(int[] values, long rank) {
        Objects.requireNonNull(values, "values");
        long pairs = (long) values.length * (values.length - 1) / 2;
        if (rank < 1 || rank > pairs) throw new IllegalArgumentException("rank outside pair multiset");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        long low = 0, high = (long) sorted[sorted.length - 1] - sorted[0];
        while (low < high) {
            long middle = low + (high - low) / 2;
            if (count(sorted, middle) >= rank) high = middle;
            else low = middle + 1;
        }
        return low;
    }

    public static long countAtMost(int[] sorted, long distance) {
        MagnitudeFrontiers.ordered(sorted);
        return distance < 0 ? 0 : count(sorted, distance);
    }

    private static long count(int[] sorted, long distance) {
        long pairs = 0;
        int left = 0;
        for (int right = 0; right < sorted.length; right++) {
            while ((long) sorted[right] - sorted[left] > distance) left++;
            pairs += right - left;
        }
        return pairs;
    }
}
