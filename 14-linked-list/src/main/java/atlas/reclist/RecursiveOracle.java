package atlas.reclist;

public final class RecursiveOracle {
    private RecursiveOracle() {
    }

    public static int[] reversed(int[] values) {
        int[] out = new int[values.length];
        for (int i = 0; i < values.length; i++) out[i] = values[values.length - 1 - i];
        return out;
    }

    public static int[] reversedFirstK(int[] values, int k) {
        int[] out = values.clone();
        int limit = Math.min(k, out.length);
        for (int i = 0; i < limit / 2; i++) {
            int keep = out[i];
            out[i] = out[limit - 1 - i];
            out[limit - 1 - i] = keep;
        }
        return out;
    }

    public static int[] added(int[] a, int[] b) {
        int i = 0;
        int j = 0;
        int carry = 0;
        int[] buffer = new int[Math.max(a.length, b.length) + 1];
        int n = 0;
        while (i < a.length || j < b.length || carry != 0) {
            int sum = carry + (i < a.length ? a[i] : 0) + (j < b.length ? b[j] : 0);
            buffer[n++] = sum % 10;
            carry = sum / 10;
            i++;
            j++;
        }
        int[] out = new int[n];
        for (int k = 0; k < n; k++) out[k] = buffer[k];
        return out;
    }
}
