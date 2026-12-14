package atlas.atpair;

/** 2683. Neighboring Bitwise XOR. */
public final class Q2683 {

    private Q2683() {
    }

    public static boolean doesValidArrayExist(int[] derived) {
        if (derived == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (derived.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int parity = 0;
        for (int value : derived) {
            if (value != 0 && value != 1) {
                throw new IllegalArgumentException("not a bit: " + value);
            }
            parity ^= value;
        }
        return parity == 0;
    }
}
