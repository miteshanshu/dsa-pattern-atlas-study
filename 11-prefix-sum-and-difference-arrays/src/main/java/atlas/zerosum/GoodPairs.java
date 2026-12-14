package atlas.zerosum;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: count pairs with equal values by keeping how often each value appeared. */
public final class GoodPairs {
    public int numIdenticalPairs(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> seen = new HashMap<>();
        int count = 0;
        for (int v : nums) {
            count += seen.getOrDefault(v, 0);
            seen.merge(v, 1, Integer::sum);
        }
        return count;
    }
}
