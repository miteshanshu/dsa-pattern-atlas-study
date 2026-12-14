package atlas.atstate;

import java.util.Arrays;

/** 2172. Maximum AND Sum of Array. */
public final class Q2172 {

    private Q2172() {
    }

    public static int maximumANDSum(int[] nums, int numSlots) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (numSlots <= 0 || 2 * numSlots < nums.length) {
            throw new IllegalArgumentException("slots do not fit the values");
        }
        int n = nums.length;
        int full = (1 << n) - 1;
        int[] best = new int[full + 1];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int slot = 1; slot <= numSlots; slot++) {
            int[] next = Arrays.copyOf(best, best.length);
            for (int mask = 0; mask <= full; mask++) {
                if (best[mask] < 0) {
                    continue;
                }
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        continue;
                    }
                    int one = mask | (1 << i);
                    int score = best[mask] + (nums[i] & slot);
                    if (score > next[one]) {
                        next[one] = score;
                    }
                    for (int j = i + 1; j < n; j++) {
                        if ((mask & (1 << j)) != 0) {
                            continue;
                        }
                        int two = one | (1 << j);
                        int pair = score + (nums[j] & slot);
                        if (pair > next[two]) {
                            next[two] = pair;
                        }
                    }
                }
            }
            best = next;
        }
        return best[full];
    }
}
