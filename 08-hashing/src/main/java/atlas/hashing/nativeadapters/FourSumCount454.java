package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;

public final class FourSumCount454 {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Long, Integer> firstPairs = new HashMap<>();
        for (int first : nums1) {
            for (int second : nums2) {
                long sum = (long) first + second;
                firstPairs.put(sum, firstPairs.getOrDefault(sum, 0) + 1);
            }
        }
        int tuples = 0;
        for (int third : nums3) {
            for (int fourth : nums4) {
                tuples += firstPairs.getOrDefault(-((long) third + fourth), 0);
            }
        }
        return tuples;
    }
}
