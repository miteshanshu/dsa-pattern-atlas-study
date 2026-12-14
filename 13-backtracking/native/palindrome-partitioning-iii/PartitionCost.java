/**
 * Palindrome Partitioning III (LeetCode 1278), standalone: a table of the changes one piece needs and
 * a table of the fewest changes for a prefix cut into a given number of pieces.
 */
public final class PartitionCost {
    private PartitionCost() { }

    public static int palindromePartition(String s, int k) {
        int n = s.length();
        int[][] cost = new int[n][n];
        for (int start = n - 1; start >= 0; start--) {
            for (int end = start; end < n; end++) {
                if (start == end) cost[start][end] = 0;
                else cost[start][end] = cost[start + 1][end - 1] + (s.charAt(start) == s.charAt(end) ? 0 : 1);
            }
        }
        int[][] best = new int[k + 1][n + 1];
        for (int[] row : best) java.util.Arrays.fill(row, Integer.MAX_VALUE / 2);
        best[0][0] = 0;
        for (int pieces = 1; pieces <= k; pieces++) {
            for (int end = 1; end <= n; end++) {
                for (int start = 0; start < end; start++) {
                    best[pieces][end] = Math.min(best[pieces][end], best[pieces - 1][start] + cost[start][end - 1]);
                }
            }
        }
        return best[k][n];
    }

    public static void main(String[] args) {
        System.out.println(palindromePartition("abc", 2));
    }
}
