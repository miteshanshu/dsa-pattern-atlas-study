package atlas.twopointers;

import java.util.Arrays;
import java.util.Objects;

/** Sorted input, fresh long output. Work excludes validation and allocation. */
public final class MagnitudeFrontiers {
    private MagnitudeFrontiers() {}
    public record Work(long comparisons, long writes) {}
    /** The returned array belongs to the caller and never aliases the input. */
    public record Output(long[] values, Work work) {}

    public static Output endpoints(int[] values) {
        ordered(values);
        long[] out = new long[values.length];
        int left = 0, right = values.length - 1;
        long comparisons = 0;
        for (int write = out.length - 1; write >= 0; write--) {
            // Widen before abs: abs(Integer.MIN_VALUE) is still negative.
            long a = Math.abs((long) values[left]);
            long b = Math.abs((long) values[right]);
            comparisons++;
            long chosen = a > b ? values[left++] : values[right--];
            out[write] = chosen * chosen;
        }
        return new Output(out, new Work(comparisons, out.length));
    }

    public static Output splitMerge(int[] values) {
        ordered(values);
        int split = 0;
        while (split < values.length && values[split] < 0) split++;
        int negative = split - 1, positive = split, write = 0;
        long comparisons = 0;
        long[] out = new long[values.length];
        while (negative >= 0 && positive < values.length) {
            long a = -(long) values[negative];
            long b = values[positive];
            comparisons++;
            long chosen = a <= b ? values[negative--] : values[positive++];
            out[write++] = chosen * chosen;
        }
        while (negative >= 0) { long x = values[negative--]; out[write++] = x * x; }
        while (positive < values.length) { long x = values[positive++]; out[write++] = x * x; }
        return new Output(out, new Work(comparisons, write));
    }

    /** Useful baseline, accepts unsorted input too. Sorting work is not instrumented. */
    public static long[] squareThenSort(int[] values) {
        Objects.requireNonNull(values, "values");
        long[] out = new long[values.length];
        for (int i = 0; i < values.length; i++) { long x = values[i]; out[i] = x * x; }
        Arrays.sort(out);
        return out;
    }

    /** Each result is a value occurrence. Duplicate values are not deduplicated. */
    public static int[] closest(int[] values, int k, int target) {
        ordered(values);
        if (k < 0 || k > values.length) throw new IllegalArgumentException("k outside [0,n]");
        int left = 0, right = values.length - 1;
        while (right - left + 1 > k) {
            long a = Math.abs((long) values[left] - target);
            long b = Math.abs((long) values[right] - target);
            if (a > b) left++;
            else right--; // Equal distances keep the smaller value.
        }
        return Arrays.copyOfRange(values, left, right + 1);
    }

    static void ordered(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (values[i - 1] > values[i]) throw new IllegalArgumentException("values must be nondecreasing");
        }
    }
}
