package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Harmonious594 {
    public int findLHS(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer,Integer> counts = new HashMap<>();
        for (int value : nums) counts.merge(value, 1, Integer::sum);
        int best = 0;
        for (Map.Entry<Integer,Integer> entry : counts.entrySet()) {
            int value = entry.getKey();
            if (value == Integer.MAX_VALUE) continue;
            Integer next = counts.get(value + 1);
            if (next != null) best = Math.max(best, entry.getValue() + next);
        }
        return best;
    }
}
