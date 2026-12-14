package atlas.atgray;

/** Builds the sequence by reflecting it at every bit, which is what both fast routes must match. */
public final class GrayOracle {

    private GrayOracle() {
    }

    public static int[] sequence(int bits) {
        if (bits < 0 || bits > 30) {
            throw new IllegalArgumentException("bit count out of range " + bits);
        }
        int[] codes = {0};
        for (int level = 0; level < bits; level++) {
            int[] next = new int[codes.length * 2];
            int high = 1 << level;
            for (int i = 0; i < codes.length; i++) {
                next[i] = codes[i];
            }
            for (int i = codes.length - 1, j = codes.length; i >= 0; i--, j++) {
                next[j] = codes[i] | high;
            }
            codes = next;
        }
        return codes;
    }

    public static boolean valid(int[] codes, int bits) {
        if (codes == null || codes.length != (1 << bits) || codes[0] != 0) {
            return false;
        }
        boolean[] seen = new boolean[1 << bits];
        for (int code : codes) {
            if (code < 0 || code >= seen.length || seen[code]) {
                return false;
            }
            seen[code] = true;
        }
        for (int i = 0; i < codes.length; i++) {
            int next = codes[(i + 1) % codes.length];
            if (!GrayWalk.oneBitApart(codes[i], next)) {
                return false;
            }
        }
        return true;
    }
}
