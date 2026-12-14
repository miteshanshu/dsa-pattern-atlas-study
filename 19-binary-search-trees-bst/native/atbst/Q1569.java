package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 1569. Number of Ways to Reorder Array to Get Same BST. */
public final class Q1569 {

    private static final long MOD = 1_000_000_007;

    private Q1569() {
    }

    public static int numOfWays(int[] nums) {
        long[][] choose = new long[nums.length + 1][nums.length + 1];
        for (int n = 0; n <= nums.length; n++) {
            choose[n][0] = 1;
            for (int k = 1; k <= n; k++) {
                choose[n][k] = (choose[n - 1][k - 1] + choose[n - 1][k]) % MOD;
            }
        }
        List<Integer> values = new ArrayList<>();
        for (int value : nums) {
            values.add(value);
        }
        return (int) ((ways(values, choose) - 1 + MOD) % MOD);
    }

    private static long ways(List<Integer> values, long[][] choose) {
        if (values.size() <= 1) {
            return 1;
        }
        int root = values.get(0);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for (int i = 1; i < values.size(); i++) {
            if (values.get(i) < root) {
                left.add(values.get(i));
            } else {
                right.add(values.get(i));
            }
        }
        long inner = ways(left, choose) * ways(right, choose) % MOD;
        return inner * choose[values.size() - 1][left.size()] % MOD;
    }
}
