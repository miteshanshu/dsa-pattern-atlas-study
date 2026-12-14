package atlas.sllist;

/** References for the lesson's calls, written over an array instead of over links. */
public final class ListOracle {
    private ListOracle() { }

    public static int[] prepend(int[] values, int value) {
        int[] out = new int[values.length + 1];
        out[0] = value;
        System.arraycopy(values, 0, out, 1, values.length);
        return out;
    }

    public static int[] append(int[] values, int value) {
        int[] out = java.util.Arrays.copyOf(values, values.length + 1);
        out[values.length] = value;
        return out;
    }

    public static int[] insertAfter(int[] values, int index, int value) {
        int[] out = new int[values.length + 1];
        for (int i = 0; i <= index; i++) {
            out[i] = values[i];
        }
        out[index + 1] = value;
        for (int i = index + 1; i < values.length; i++) {
            out[i + 1] = values[i];
        }
        return out;
    }

    public static int[] removeValue(int[] values, int value) {
        int keep = 0;
        int[] out = new int[values.length];
        for (int v : values) {
            if (v != value) {
                out[keep++] = v;
            }
        }
        return java.util.Arrays.copyOf(out, keep);
    }

    public static int[] reverse(int[] values) {
        int[] out = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            out[i] = values[values.length - 1 - i];
        }
        return out;
    }

    public static int sum(int[] values) {
        int total = 0;
        for (int v : values) {
            total += v;
        }
        return total;
    }
}
