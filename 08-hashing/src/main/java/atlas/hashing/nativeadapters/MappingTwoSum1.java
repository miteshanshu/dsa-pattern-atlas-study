package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;

public class MappingTwoSum1 {
    public int[] twoSum(int[] nums, int target) {
        if (nums == null) throw new NullPointerException("nums");
        Map<Integer, Integer> firstIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long needed = (long) target - nums[i];
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                Integer earlier = firstIndex.get((int) needed);
                if (earlier != null) return new int[]{earlier, i};
            }
            firstIndex.putIfAbsent(nums[i], i);
        }
        throw new IllegalArgumentException("no pair has the requested sum");
    }
}
