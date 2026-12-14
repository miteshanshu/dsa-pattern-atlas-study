package atlas.atpow;

/** Counts the ones in a written-out bit string, which is the answer a power must have exactly one of. */
public final class PowOracle {

    private PowOracle() {
    }

    public static boolean isPower(String bits) {
        if (bits == null) {
            throw new IllegalArgumentException("missing bits");
        }
        if (bits.isEmpty()) {
            throw new IllegalArgumentException("empty bits");
        }
        int ones = 0;
        for (int i = 0; i < bits.length(); i++) {
            char c = bits.charAt(i);
            if (c == '1') {
                ones++;
            } else if (c != '0') {
                throw new IllegalArgumentException("not a bit: " + c);
            }
        }
        return ones == 1;
    }
}
