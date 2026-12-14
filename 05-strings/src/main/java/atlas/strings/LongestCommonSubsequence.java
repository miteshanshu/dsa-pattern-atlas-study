package atlas.strings;

import java.util.Arrays;
import java.util.Objects;

/** LCS over UTF-16 code units. Null strings are rejected; empty strings are valid. */
public final class LongestCommonSubsequence {
    private LongestCommonSubsequence() {}

    public static int length(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        String rows = first, columns = second;
        if (columns.length() > rows.length()) {
            rows = second;
            columns = first;
        }
        if (columns.isEmpty()) return 0;
        int[] dp = new int[columns.length() + 1];
        for (int i = 1; i <= rows.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= columns.length(); j++) {
                int above = dp[j];
                if (rows.charAt(i - 1) == columns.charAt(j - 1)) dp[j] = diagonal + 1;
                else dp[j] = Math.max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[columns.length()];
    }

    /** Teaching version retaining every prefix state. The returned table is fresh. */
    public static int[][] prefixTable(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        int[][] dp = new int[first.length() + 1][second.length() + 1];
        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++) {
                if (first.charAt(i - 1) == second.charAt(j - 1)) dp[i][j] = 1 + dp[i - 1][j - 1];
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        return dp;
    }

    /** Recursive teaching variant. Deep inputs can exhaust the Java call stack. */
    public static int memoizedLength(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        if (first.isEmpty() || second.isEmpty()) return 0;
        int[][] memo = new int[first.length() + 1][second.length() + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(first, second, first.length(), second.length(), memo);
    }

    private static int solve(String first, String second, int i, int j, int[][] memo) {
        if (i == 0 || j == 0) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        if (first.charAt(i - 1) == second.charAt(j - 1)) {
            memo[i][j] = 1 + solve(first, second, i - 1, j - 1, memo);
        } else {
            memo[i][j] = Math.max(solve(first, second, i - 1, j, memo),
                                  solve(first, second, i, j - 1, memo));
        }
        return memo[i][j];
    }

    /** One deterministic optimum, not necessarily the lexicographically smallest. */
    public static String oneSequence(String first, String second) {
        int[][] dp = prefixTable(first, second);
        int i = first.length(), j = second.length(), remaining = dp[i][j];
        char[] sequence = new char[remaining];
        while (i > 0 && j > 0) {
            if (first.charAt(i - 1) == second.charAt(j - 1)) {
                sequence[--remaining] = first.charAt(i - 1);
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--; // On a tie, drop from the first prefix.
            } else {
                j--;
            }
        }
        return new String(sequence);
    }

    public static long minimumDeletions(String first, String second) {
        int common = length(first, second);
        return (long) first.length() + second.length() - 2L * common;
    }
}
