class Solution {
    private static final int MOD = 1_000_000_007;

    public int rearrangeSticks(int n, int k) {
        if (k < 1 || k > n) {
            return 0;
        }
        long[][] ways = new long[n + 1][k + 1];
        ways[0][0] = 1;
        for (int sticks = 1; sticks <= n; sticks++) {
            int reach = Math.min(sticks, k);
            for (int visible = 1; visible <= reach; visible++) {
                long hidden = (sticks - 1) * ways[sticks - 1][visible] % MOD;
                long standing = ways[sticks - 1][visible - 1];
                ways[sticks][visible] = (hidden + standing) % MOD;
            }
        }
        return (int) ways[n][k];
    }
}
