package atlas.states;

/** Standalone solution: the state is an open interval (l, r) of the padded array, and a call returns the most coins from bursting every balloon strictly between l and r. It tries each balloon k as the last one to burst, when its neighbours are the walls l and r, and each interval is solved once. */
public final class BurstBalloons {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] = 1;
        a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);
        int[][] memo = new int[n + 2][n + 2];
        for (int[] row : memo) java.util.Arrays.fill(row, -1);
        return best(a, 0, n + 1, memo);
    }

    private int best(int[] a, int l, int r, int[][] memo) {
        if (r - l < 2) return 0;
        if (memo[l][r] >= 0) return memo[l][r];
        int top = 0;
        for (int k = l + 1; k < r; k++) {
            top = Math.max(top, a[l] * a[k] * a[r] + best(a, l, k, memo) + best(a, k, r, memo));
        }
        return memo[l][r] = top;
    }
}
