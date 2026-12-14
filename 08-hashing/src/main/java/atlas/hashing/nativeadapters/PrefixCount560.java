package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class PrefixCount560 {
    public int subarraySum(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Long> earlier = new HashMap<>();
        earlier.put(0L, 1L);
        long prefix = 0;
        long count = 0;
        for (int value : nums) {
            prefix += value;
            count += earlier.getOrDefault(prefix - k, 0L);
            earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1);
        }
        return Math.toIntExact(count);
    }
}
