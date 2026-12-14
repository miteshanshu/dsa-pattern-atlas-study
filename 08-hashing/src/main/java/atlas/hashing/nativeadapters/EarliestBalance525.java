package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class EarliestBalance525 {
    public int findMaxLength(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        for (int value : nums) {
            if (value != 0 && value != 1) throw new IllegalArgumentException("binary values required");
        }
        Map<Integer, Integer> first = new HashMap<>();
        first.put(0, 0);
        int balance = 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            balance += nums[i] == 0 ? -1 : 1;
            Integer start = first.get(balance);
            if (start != null) best = Math.max(best, i + 1 - start);
            first.putIfAbsent(balance, i + 1);
        }
        return best;
    }
}
