package atlas.reorder;

/** The expected order of a chain, computed from the values alone. */
public final class ReorderOracle {
    private ReorderOracle() {
    }

    public static int[] reorder(int[] values) {
        int[] out = new int[values.length];
        int left = 0;
        int right = values.length - 1;
        int at = 0;
        while (left <= right) {
            out[at++] = values[left++];
            if (left <= right) {
                out[at++] = values[right--];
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
