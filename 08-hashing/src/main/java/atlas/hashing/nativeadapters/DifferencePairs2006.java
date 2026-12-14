package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;

public final class DifferencePairs2006 {
    public int countKDifference(int[] nums, int k) {
        Map<Integer, Integer> earlier = new HashMap<>();
        int pairs = 0;
        for (int value : nums) {
            pairs += earlier.getOrDefault(value - k, 0);
            pairs += earlier.getOrDefault(value + k, 0);
            earlier.put(value, earlier.getOrDefault(value, 0) + 1);
        }
        return pairs;
    }
}
