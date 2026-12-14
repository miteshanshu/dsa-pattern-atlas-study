package atlas.atbits;

/** 461. Hamming Distance. */
public final class Q461 {

    private Q461() {
    }

    /** How many bit positions differ between two numbers. */
    public static int hammingDistance(int left, int right) {
        if (left < 0 || right < 0) {
            throw new IllegalArgumentException("both numbers are zero or more");
        }
        int differing = left ^ right;
        int count = 0;
        while (differing != 0) {
            differing &= differing - 1;
            count++;
        }
        return count;
    }
}
