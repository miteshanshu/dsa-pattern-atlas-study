package atlas.atbits;

/** The four rows of a two-bit truth table, written out for the lesson. */
public final class TruthTable {

    private TruthTable() {
    }

    /** One row per pair of bits, in the order 00, 01, 10, 11. */
    public static String[] rows() {
        String[] rows = new String[4];
        int filled = 0;
        for (int left = 0; left <= 1; left++) {
            for (int right = 0; right <= 1; right++) {
                rows[filled++] = left + " " + right + " " + Bits.and(left, right) + " "
                        + Bits.or(left, right) + " " + Bits.xor(left, right);
            }
        }
        return rows;
    }

    /** The complement of one bit, which is the fourth operation on a single bit. */
    public static int complement(int bit) {
        if (bit != 0 && bit != 1) {
            throw new IllegalArgumentException("a bit is zero or one");
        }
        return bit == 0 ? 1 : 0;
    }
}
