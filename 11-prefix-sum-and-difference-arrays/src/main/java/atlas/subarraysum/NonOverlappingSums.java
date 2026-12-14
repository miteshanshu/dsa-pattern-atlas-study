package atlas.subarraysum;

import java.util.HashSet;
import java.util.Set;

/** Standalone solution: a set of prefixes since the last pick, cleared whenever a subarray with the target sum ends. */
public final class NonOverlappingSums {
    public int maxNonOverlapping(int[] nums, int target) {
        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        long prefix = 0;
        int count = 0;
        for (int v : nums) {
            prefix += v;
            if (seen.contains(prefix - target)) {
                count++;
                seen.clear();
            }
            seen.add(prefix);
        }
        return count;
    }
}
