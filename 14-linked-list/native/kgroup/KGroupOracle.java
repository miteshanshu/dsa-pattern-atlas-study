package atlas.kgroup;

/** The expected order of a chain reversed in groups of k, computed from the values alone. */
public final class KGroupOracle {
    private KGroupOracle() {
    }

    public static int[] reversed(int[] values, int k) {
        int[] out = values.clone();
        if (k > 1) {
            for (int start = 0; start + k <= out.length; start += k) {
                for (int i = 0; i < k / 2; i++) {
                    int swap = out[start + i];
                    out[start + i] = out[start + k - 1 - i];
                    out[start + k - 1 - i] = swap;
                }
            }
        }
        return out;
    }

    public static boolean same(int[] left, int[] right) {
        if (left.length != right.length) {
            return false;
        }
        for (int i = 0; i < left.length; i++) {
            if (left[i] != right[i]) {
                return false;
            }
        }
        return true;
    }
}
