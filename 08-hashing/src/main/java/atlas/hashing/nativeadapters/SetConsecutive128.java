package atlas.hashing.nativeadapters;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class SetConsecutive128 {
    public int longestConsecutive(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Set<Integer> values = new HashSet<>();
        for (int value : nums) values.add(value);
        int best = 0;
        for (int value : values) {
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) continue;
            int cursor = value;
            int length = 1;
            while (cursor != Integer.MAX_VALUE && values.contains(cursor + 1)) {
                cursor++;
                length++;
            }
            best = Math.max(best, length);
        }
        return best;
    }
}
