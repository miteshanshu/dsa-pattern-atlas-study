package atlas.factorial;

/** Standalone solution: the zeros of n! are its factors of 5, which are n / 5 from the multiples of 5 plus the factors of 5 inside (n / 5)!, found by one call on n / 5. */
public final class TrailingZeroes {
    public int trailingZeroes(int n) {
        if (n < 5) return 0;
        return n / 5 + trailingZeroes(n / 5);
    }
}
