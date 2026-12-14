package atlas.atxor;

import java.util.HashMap;
import java.util.Map;

/** 3158. Find the XOR of Numbers Which Appear Twice. */
public final class Q3158 {

    private Q3158() {
    }

    public static int duplicateNumbersXOR(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }
        int running = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 2) {
                running ^= entry.getKey();
            }
        }
        return running;
    }
}
