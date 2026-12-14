package atlas.rotatelist;

/** The expected order of a chain rotated to the right by k, computed from the values alone. */
public final class RotateOracle {
    private RotateOracle() {
    }

    public static int[] rotated(int[] values, int k) {
        int n = values.length;
        int[] out = new int[n];
        if (n == 0) {
            return out;
        }
        int shift = ((k % n) + n) % n;
        for (int i = 0; i < n; i++) {
            out[(i + shift) % n] = values[i];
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
