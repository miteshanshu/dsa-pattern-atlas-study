package atlas.factorial;

/** Standalone solution: the answer for n orders is the answer for n - 1 orders times n * (2n - 1), the number of ways to place the new pickup and its later delivery, modulo 10^9 + 7. */
public final class PickupDelivery {
    private static final int MOD = 1_000_000_007;

    public int countOrders(int n) {
        if (n == 1) return 1;
        long ways = (long) n * (2 * n - 1) % MOD;
        return (int) (ways * countOrders(n - 1) % MOD);
    }
}
