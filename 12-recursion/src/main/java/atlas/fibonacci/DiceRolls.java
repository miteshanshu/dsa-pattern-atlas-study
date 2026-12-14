package atlas.fibonacci;

/** Standalone solution: the ways to reach a sum with some dice add up the ways for each face of the next die, and a table keeps each (dice, sum) answer so it is computed once, modulo 10^9 + 7. */
public final class DiceRolls {
    private static final int MOD = 1_000_000_007;

    public int numRollsToTarget(int n, int k, int target) {
        int[][] memo = new int[n + 1][target + 1];
        for (int[] row : memo) java.util.Arrays.fill(row, -1);
        return ways(n, k, target, memo);
    }

    private int ways(int dice, int k, int left, int[][] memo) {
        if (dice == 0) return left == 0 ? 1 : 0;
        if (left < dice || left > dice * k) return 0;
        if (memo[dice][left] >= 0) return memo[dice][left];
        long total = 0;
        for (int face = 1; face <= k; face++) total += ways(dice - 1, k, left - face, memo);
        memo[dice][left] = (int) (total % MOD);
        return memo[dice][left];
    }
}
