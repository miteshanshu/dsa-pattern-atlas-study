package atlas.divisible;

import java.util.Objects;

/** Direct oracles for the row: every run is summed on its own, with no prefix map. */
public final class DivisibleOracle {
    private DivisibleOracle() { }

    /** The number of non-empty subarrays of a whose values sum to a multiple of k, checked run by run. */
    public static long countDivisible(int[] a, int k) {
        Objects.requireNonNull(a, "a");
        long count = 0;
        for (int i = 0; i < a.length; i++) {
            long sum = 0;
            for (int j = i; j < a.length; j++) {
                sum += a[j];
                if (DivisibleSubarrays.mod(sum, k) == 0) count++;
            }
        }
        return count;
    }

    /** Whether nums has a subarray of length at least two whose sum is a multiple of k, checked run by run. */
    public static boolean hasGoodSubarray(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        for (int i = 0; i < nums.length; i++) {
            long sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (j - i + 1 >= 2 && DivisibleSubarrays.mod(sum, k) == 0) return true;
            }
        }
        return false;
    }

    /** The length of the smallest subarray whose removal leaves a sum divisible by p, checked run by run. */
    public static int minRemoval(int[] nums, int p) {
        Objects.requireNonNull(nums, "nums");
        long total = 0;
        for (int v : nums) total += v;
        if (DivisibleSubarrays.mod(total, p) == 0) return 0;
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            long sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                int length = j - i + 1;
                if (length < nums.length && DivisibleSubarrays.mod(total - sum, p) == 0) {
                    best = Math.min(best, length);
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
