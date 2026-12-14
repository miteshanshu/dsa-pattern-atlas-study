package atlas.states;

/** Standalone solution: the value at index i is asked for by a recursive call. Index i uses the values at i / 2 and i / 2 + 1, and the same index is asked for many times, so each value is kept the first time it is computed. */
public final class GeneratedArrayMax {
    public int getMaximumGenerated(int n) {
        int[] memo = new int[n + 2];
        java.util.Arrays.fill(memo, -1);
        int best = 0;
        for (int i = 0; i <= n; i++) best = Math.max(best, value(i, memo));
        return best;
    }

    private int value(int i, int[] memo) {
        if (i < 2) return i;
        if (memo[i] >= 0) return memo[i];
        memo[i] = i % 2 == 0 ? value(i / 2, memo) : value(i / 2, memo) + value(i / 2 + 1, memo);
        return memo[i];
    }
}
