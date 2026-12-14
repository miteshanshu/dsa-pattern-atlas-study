package atlas.atgray;

/** 1611. Minimum One Bit Operations to Make Integers Zero. */
public final class Q1611 {

    private Q1611() {
    }

    public static int minimumOneBitOperations(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative value " + n);
        }
        int operations = n;
        for (int shift = 1; shift < 32; shift <<= 1) {
            operations ^= operations >>> shift;
        }
        return operations;
    }
}
