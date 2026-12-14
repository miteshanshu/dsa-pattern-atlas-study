package atlas.divisible;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: count the runs whose sum divides k by keeping how often each prefix residue appeared. */
public final class SubarraySumsDivisible {
    public int subarraysDivByK(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix = ((prefix + nums[i]) % k + k) % k;
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return (int) count;
    }
}
