package atlas.atshift;

/** 693. Binary Number with Alternating Bits. */
public final class Q693 {

    private Q693() {
    }

    /** Whether every pair of adjacent bits differs. */
    public static boolean hasAlternatingBits(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("the number is at least one");
        }
        int held = n;
        int previous = held & 1;
        held >>= 1;
        while (held != 0) {
            int bit = held & 1;
            if (bit == previous) {
                return false;
            }
            previous = bit;
            held >>= 1;
        }
        return true;
    }
}
