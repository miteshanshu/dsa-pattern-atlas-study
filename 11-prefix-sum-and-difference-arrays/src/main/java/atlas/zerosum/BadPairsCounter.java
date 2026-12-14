package atlas.zerosum;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: a good pair keeps nums[i] - i equal, so count good pairs with a frequency map and subtract from all pairs. */
public final class BadPairsCounter {
    public long countBadPairs(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Long> seen = new HashMap<>();
        long good = 0;
        for (int i = 0; i < nums.length; i++) {
            long key = (long) nums[i] - i;
            good += seen.getOrDefault(key, 0L);
            seen.merge(key, 1L, Long::sum);
        }
        long n = nums.length;
        return n * (n - 1) / 2 - good;
    }
}
