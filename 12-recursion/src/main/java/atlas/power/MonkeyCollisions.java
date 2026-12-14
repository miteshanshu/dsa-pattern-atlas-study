package atlas.power;

/** Standalone solution: only the two ways where every monkey turns the same way avoid a collision, so the answer is 2 to the power n minus 2 modulo 10^9 + 7, and the power is computed by a call that solves the half exponent once and squares it. */
public final class MonkeyCollisions {
    private static final long MOD = 1_000_000_007L;

    public int monkeyMove(int n) {
        return (int) ((power(2, n) - 2 + MOD) % MOD);
    }

    private long power(long base, int exponent) {
        if (exponent == 0) return 1;
        long half = power(base, exponent / 2);
        long result = half * half % MOD;
        if (exponent % 2 == 1) result = result * base % MOD;
        return result;
    }
}
