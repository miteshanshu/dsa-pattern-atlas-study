package atlas.reduction;

/** Standalone solution: count how often each letter appears in each column of the words, then a call for a target position and a column either skips the column or uses one of its letters for that position, and a table keeps each pair of position and column. */
public final class TargetStringWays {
    private static final long MOD = 1_000_000_007L;

    public int numWays(String[] words, String target) {
        int columns = words[0].length();
        int[][] count = new int[columns][26];
        for (String w : words) for (int c = 0; c < columns; c++) count[c][w.charAt(c) - 'a']++;
        long[][] memo = new long[target.length()][columns];
        for (long[] row : memo) java.util.Arrays.fill(row, -1);
        return (int) ways(count, target, 0, 0, memo);
    }

    private long ways(int[][] count, String target, int at, int column, long[][] memo) {
        if (at == target.length()) return 1;
        if (column == count.length || count.length - column < target.length() - at) return 0;
        if (memo[at][column] >= 0) return memo[at][column];
        long result = ways(count, target, at, column + 1, memo);
        result += (long) count[column][target.charAt(at) - 'a'] * ways(count, target, at + 1, column + 1, memo) % MOD;
        memo[at][column] = result % MOD;
        return memo[at][column];
    }
}
