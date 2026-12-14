/**
 * Number of Ways to Rearrange Sticks With K Sticks Visible (LeetCode 1866), standalone: a table over sticks
 * and visible sticks. The shortest stick is visible only at the very front, so a row either puts it there,
 * which uses up one visible stick, or hides it behind one of the other sticks in one of n minus one places,
 * which keeps the count. Everything is kept modulo one billion and seven.
 */
public final class VisibleCount {
    private static final int MOD = 1_000_000_007;
    private VisibleCount() { }

    public static int rearrangeSticks(int n, int k) {
        if (k < 1 || k > n) {
            return 0;
        }
        long[][] ways = new long[n + 1][k + 1];
        ways[0][0] = 1;
        for (int sticks = 1; sticks <= n; sticks++) {
            int reach = Math.min(sticks, k);
            for (int visible = 1; visible <= reach; visible++) {
                long hidden = (sticks - 1) * ways[sticks - 1][visible] % MOD;
                long standing = visible >= 1 ? ways[sticks - 1][visible - 1] : 0;
                ways[sticks][visible] = (hidden + standing) % MOD;
            }
        }
        return (int) ways[n][k];
    }
}
