package atlas.revlist;

public final class ReverseOracle {
    private ReverseOracle() {
    }

    public static int[] reversed(int[] values) {
        int[] out = new int[values.length];
        for (int i = 0; i < values.length; i++) out[i] = values[values.length - 1 - i];
        return out;
    }

    public static int[] reversedFrom(int[] values, int left, int right) {
        int[] out = values.clone();
        int i = left - 1;
        int j = right - 1;
        while (i < j) {
            int keep = out[i];
            out[i] = out[j];
            out[j] = keep;
            i++;
            j--;
        }
        return out;
    }

    public static int[] reversedInGroups(int[] values, int k) {
        int[] out = values.clone();
        int start = 0;
        while (start + k <= out.length) {
            int i = start;
            int j = start + k - 1;
            while (i < j) {
                int keep = out[i];
                out[i] = out[j];
                out[j] = keep;
                i++;
                j--;
            }
            start += k;
        }
        return out;
    }

    public static int[] reverseEvenGroups(int[] values) {
        int[] out = values.clone();
        int start = 0;
        int size = 1;
        while (start < out.length) {
            int end = Math.min(start + size, out.length);
            if ((end - start) % 2 == 0) {
                int i = start;
                int j = end - 1;
                while (i < j) {
                    int keep = out[i];
                    out[i] = out[j];
                    out[j] = keep;
                    i++;
                    j--;
                }
            }
            start = end;
            size++;
        }
        return out;
    }

    public static int maxTwinSum(int[] values) {
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < values.length / 2; i++) {
            best = Math.max(best, values[i] + values[values.length - 1 - i]);
        }
        return best;
    }

    public static int[] doubled(int[] values) {
        int carry = 0;
        int[] out = new int[values.length];
        for (int i = values.length - 1; i >= 0; i--) {
            int digit = values[i] * 2 + carry;
            out[i] = digit % 10;
            carry = digit / 10;
        }
        if (carry == 0) return out;
        int[] grown = new int[out.length + 1];
        grown[0] = carry;
        for (int i = 0; i < out.length; i++) grown[i + 1] = out[i];
        return grown;
    }
}
