package atlas.atstate;

import java.util.Arrays;

/** 1799. Maximize Score After N Operations. */
public final class Q1799 {

    private Q1799() {
    }

    public static int maxScore(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0 || nums.length % 2 != 0) {
            throw new IllegalArgumentException("odd number of values: " + nums.length);
        }
        int n = nums.length;
        int[] best = new int[1 << n];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (best[mask] < 0) {
                continue;
            }
            int step = Integer.bitCount(mask) / 2 + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                for (int j = i + 1; j < n; j++) {
                    if ((mask & (1 << j)) != 0) {
                        continue;
                    }
                    int next = mask | (1 << i) | (1 << j);
                    int score = best[mask] + step * gcd(nums[i], nums[j]);
                    if (score > best[next]) {
                        best[next] = score;
                    }
                }
            }
        }
        return best[(1 << n) - 1];
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
