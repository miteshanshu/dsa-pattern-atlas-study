package atlas.atshift;

/** 2220. Minimum Bit Flips to Convert Number. */
public final class Q2220 {

    private Q2220() {
    }

    /** The fewest single-bit flips that turn one number into the other. */
    public static int minBitFlips(int start, int goal) {
        if (start < 0 || goal < 0) {
            throw new IllegalArgumentException("both numbers are zero or more");
        }
        int differing = start ^ goal;
        int flips = 0;
        while (differing != 0) {
            flips += differing & 1;
            differing >>= 1;
        }
        return flips;
    }
}
