package atlas.atmax;

import java.util.HashSet;
import java.util.Set;

/** 421. Maximum XOR of Two Numbers in an Array. */
public final class Q421 {

    private Q421() {
    }

    public static int findMaximumXOR(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int best = 0;
        for (int bit = 30; bit >= 0; bit--) {
            best <<= 1;
            Set<Integer> prefixes = new HashSet<>();
            for (int value : nums) {
                prefixes.add(value >>> bit);
            }
            int wanted = best | 1;
            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ wanted)) {
                    best = wanted;
                    break;
                }
            }
        }
        return best;
    }
}
