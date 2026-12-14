package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class XorBeautiful2588 {
    public long beautifulSubarrays(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        for (int value : nums) {
            if (value < 0) throw new IllegalArgumentException("values must be nonnegative");
        }
        Map<Integer, Long> boundaries = new HashMap<>();
        boundaries.put(0, 1L);
        int parity = 0;
        long answer = 0;
        for (int value : nums) {
            parity ^= value;
            answer += boundaries.getOrDefault(parity, 0L);
            boundaries.put(parity, boundaries.getOrDefault(parity, 0L) + 1L);
        }
        return answer;
    }
}
