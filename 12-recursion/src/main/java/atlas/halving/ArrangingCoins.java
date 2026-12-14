package atlas.halving;

/** Standalone solution: the number of complete rows k is the largest k with k(k+1)/2 at most n, and the sums grow with k, so one call looks at the middle row count and keeps the half that can still hold the answer. The range 1 to 65535 covers every n up to 2^31 - 1. */
public final class ArrangingCoins {
    public int arrangeCoins(int n) {
        return (int) rows(1, 65_535, n);
    }

    private long rows(long low, long high, long n) {
        if (low == high) return low;
        long mid = (low + high + 1) / 2;
        if (mid * (mid + 1) / 2 <= n) return rows(mid, high, n);
        return rows(low, mid - 1, n);
    }
}
