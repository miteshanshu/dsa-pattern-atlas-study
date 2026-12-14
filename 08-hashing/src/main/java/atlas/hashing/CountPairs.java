package atlas.hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts unordered index pairs, not unique values or disjoint matches. */
public final class CountPairs {
    private CountPairs() {}

    public static long enumerate(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        long pairs = 0;
        for (int right = 0; right < values.length; right++) {
            for (int left = 0; left < right; left++) {
                if ((long) values[left] + values[right] == target) pairs++;
            }
        }
        return pairs;
    }

    /** Before recording this value, every map entry counts only earlier indices. */
    public static long prefixFrequencies(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> earlier = new HashMap<>();
        long pairs = 0;
        for (int value : values) {
            long needed = (long) target - value;
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                pairs += earlier.getOrDefault((int) needed, 0);
            }
            earlier.put(value, earlier.getOrDefault(value, 0) + 1);
        }
        return pairs;
    }

    /** The protective copy keeps caller order unchanged. */
    public static long sortedRuns(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int[] sorted = Arrays.copyOf(values, values.length);
        Arrays.sort(sorted);
        int left = 0;
        int right = sorted.length - 1;
        long pairs = 0;
        while (left < right) {
            long sum = (long) sorted[left] + sorted[right];
            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else if (sorted[left] == sorted[right]) {
                long remaining = (long) right - left + 1;
                pairs += remaining * (remaining - 1) / 2;
                break;
            } else {
                int low = sorted[left];
                int high = sorted[right];
                long lowCount = 0;
                long highCount = 0;
                while (left <= right && sorted[left] == low) {
                    lowCount++;
                    left++;
                }
                while (left <= right && sorted[right] == high) {
                    highCount++;
                    right--;
                }
                pairs += lowCount * highCount;
            }
        }
        return pairs;
    }
}
