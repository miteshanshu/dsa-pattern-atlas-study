package atlas.atpow;

/** 338. Counting Bits. */
public final class Q338 {

    private Q338() {
    }

    public static int[] countBits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative length " + n);
        }
        int[] ones = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ones[i] = ones[i & (i - 1)] + 1;
        }
        return ones;
    }
}
