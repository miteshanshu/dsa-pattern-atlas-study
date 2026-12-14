package atlas.power;

/** Standalone solution: after sorting, the item at index i is the largest of 2 to the power i subsequences and the smallest of 2 to the power n - 1 - i, so the answer adds each item times the difference of those two powers modulo 10^9 + 7, and each power is computed by a call that solves the half exponent once. */
public final class SubsequenceWidths {
    private static final long MOD = 1_000_000_007L;

    public int sumSubseqWidths(int[] nums) {
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        int n = sorted.length;
        long answer = 0;
        for (int i = 0; i < n; i++) {
            long difference = (power(2, i) - power(2, n - 1 - i) + MOD) % MOD;
            answer = (answer + sorted[i] * difference) % MOD;
        }
        return (int) answer;
    }

    private long power(long base, int exponent) {
        if (exponent == 0) return 1;
        long half = power(base, exponent / 2);
        long result = half * half % MOD;
        if (exponent % 2 == 1) result = result * base % MOD;
        return result;
    }
}
