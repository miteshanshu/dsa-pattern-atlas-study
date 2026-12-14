package atlas.mcolour;

/**
 * Number of Ways to Rearrange Sticks With K Sticks Visible (LeetCode 1866): the shortest stick is never
 * visible unless it stands first, so the count splits into the arrangements where it stands first and the
 * ones where it stands behind the tallest. That gives a table over the number of sticks and the number of
 * visible ones, with the answer kept modulo one billion and seven.
 */
public final class VisibleSticks {
    private static final int MOD = 1_000_000_007;

    private VisibleSticks() { }

    public static int rearrangeSticks(int n, int k) {
        if (n < 1 || k < 1 || k > n) {
            return 0;
        }
        long[][] ways = new long[n + 1][k + 1];
        ways[1][1] = 1;
        for (int sticks = 2; sticks <= n; sticks++) {
            for (int visible = 1; visible <= Math.min(sticks, k); visible++) {
                long taller = ways[sticks - 1][visible] * (sticks - 1);
                long first = visible > 1 ? ways[sticks - 1][visible - 1] : 0;
                ways[sticks][visible] = (taller + first) % MOD;
            }
        }
        return (int) ways[n][k];
    }
}
