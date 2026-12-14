package atlas.divisible;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: a good run of length at least two ends where the same prefix residue was seen two or more places earlier. */
public final class ContinuousSubarray {
    public boolean checkSubarraySum(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Integer> first = new HashMap<>();
        first.put(0L, -1);
        long prefix = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix = ((prefix + nums[i]) % k + k) % k;
            Integer earlier = first.get(prefix);
            if (earlier != null && i - earlier >= 2) return true;
            if (earlier == null) first.put(prefix, i);
        }
        return false;
    }
}
