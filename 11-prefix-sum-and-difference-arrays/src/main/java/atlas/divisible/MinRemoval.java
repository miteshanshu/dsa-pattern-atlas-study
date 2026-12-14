package atlas.divisible;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: the shortest run to remove has sum equal to the total modulo p, found with prefix residues. */
public final class MinRemoval {
    public int minSubarray(int[] nums, int p) {
        Objects.requireNonNull(nums, "nums");
        long total = 0;
        for (int v : nums) total += v;
        int need = (int) (((total % p) + p) % p);
        if (need == 0) return 0;
        Map<Long, Integer> last = new HashMap<>();
        last.put(0L, -1);
        long prefix = 0;
        int best = nums.length;
        for (int i = 0; i < nums.length; i++) {
            prefix = ((prefix + nums[i]) % p + p) % p;
            Integer earlier = last.get(((prefix - need) % p + p) % p);
            if (earlier != null) best = Math.min(best, i - earlier);
            last.put(prefix, i);
        }
        return best == nums.length ? -1 : best;
    }
}
