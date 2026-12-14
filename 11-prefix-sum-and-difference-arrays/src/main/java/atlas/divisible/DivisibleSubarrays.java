package atlas.divisible;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Prefix sums taken modulo a divisor with a frequency map: how many runs divide, and the problems of the row. */
public final class DivisibleSubarrays {
    private DivisibleSubarrays() { }

    /** The number of non-empty subarrays of a whose values sum to a multiple of k. Values may be negative or zero. */
    public static long countDivisible(int[] a, int k) {
        Objects.requireNonNull(a, "a");
        if (k < 1) throw new IllegalArgumentException("k must be positive");
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < a.length; i++) {
            prefix = mod(prefix + a[i], k);
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return count;
    }

    /** Problem 523: whether nums has a subarray of length at least two whose sum is a multiple of k. */
    public static boolean hasGoodSubarray(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        if (k < 1) throw new IllegalArgumentException("k must be positive");
        Map<Long, Integer> first = new HashMap<>();
        first.put(0L, -1);
        long prefix = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix = mod(prefix + nums[i], k);
            Integer earlier = first.get(prefix);
            if (earlier != null && i - earlier >= 2) return true;
            if (earlier == null) first.put(prefix, i);
        }
        return false;
    }

    /** Problem 1590: the length of the smallest subarray whose removal leaves a sum divisible by p, or -1. */
    public static int minRemoval(int[] nums, int p) {
        Objects.requireNonNull(nums, "nums");
        if (p < 1) throw new IllegalArgumentException("p must be positive");
        long total = 0;
        for (int v : nums) total += v;
        int need = (int) mod(total, p);
        if (need == 0) return 0;
        Map<Long, Integer> last = new HashMap<>();
        last.put(0L, -1);
        long prefix = 0;
        int best = nums.length;
        for (int i = 0; i < nums.length; i++) {
            prefix = mod(prefix + nums[i], p);
            Integer earlier = last.get(mod(prefix - need, p));
            if (earlier != null) best = Math.min(best, i - earlier);
            last.put(prefix, i);
        }
        return best == nums.length ? -1 : best;
    }

    /** The least non-negative residue of value modulo m, also for a negative value. */
    static long mod(long value, long m) {
        long r = value % m;
        return r < 0 ? r + m : r;
    }
}
