package atlas.halving;

/** Standalone solution: the trailing zeros of x factorial never fall as x grows and rise only at multiples of 5, so one call looks at the middle x and keeps the half that holds the first x with at least k zeros. When that x has exactly k zeros the answer is 5, otherwise 0. */
public final class FactorialZeroes {
    public int preimageSizeFZF(int k) {
        long first = firstAtLeast(0, 5L * (k + 1), k);
        return zeros(first) == k ? 5 : 0;
    }

    private long firstAtLeast(long low, long high, long k) {
        if (low > high) return low;
        long mid = low + (high - low) / 2;
        if (zeros(mid) >= k) return firstAtLeast(low, mid - 1, k);
        return firstAtLeast(mid + 1, high, k);
    }

    private static long zeros(long x) {
        long z = 0;
        while (x > 0) {
            x /= 5;
            z += x;
        }
        return z;
    }
}
