package atlas.hashing.adapters.equalprefix;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class Contiguous525 {
    public int findMaxLength(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> first = new HashMap<>();
        first.put(0, 0); // Prefix boundary positions, not element indices.
        int balance = 0, best = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0 && nums[i] != 1) throw new IllegalArgumentException("binary values required");
            balance += nums[i] == 0 ? -1 : 1;
            int boundary = i + 1;
            Integer earliest = first.putIfAbsent(balance, boundary);
            if (earliest != null) best = Math.max(best, boundary - earliest);
        }
        return best;
    }
}
