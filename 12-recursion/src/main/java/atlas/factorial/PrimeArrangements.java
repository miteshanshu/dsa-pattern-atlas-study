package atlas.factorial;

/** Standalone solution: primes go to prime places and the rest to the other places, so the answer is p! times (n - p)! modulo 10^9 + 7, each factorial taken by a linear recursion. */
public final class PrimeArrangements {
    private static final int MOD = 1_000_000_007;

    public int numPrimeArrangements(int n) {
        int primes = 0;
        for (int v = 2; v <= n; v++) {
            boolean prime = true;
            for (int d = 2; d * d <= v; d++) {
                if (v % d == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) primes++;
        }
        return (int) ((long) factorial(primes) * factorial(n - primes) % MOD);
    }

    private int factorial(int k) {
        if (k == 0) return 1;
        return (int) ((long) k * factorial(k - 1) % MOD);
    }
}
