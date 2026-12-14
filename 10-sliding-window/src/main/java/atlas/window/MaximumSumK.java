package atlas.window;

import java.util.Objects;
import java.util.Optional;

/** Signed exact-width optima. A tie keeps the earliest original range. */
public final class MaximumSumK {
    private MaximumSumK() { }

    public record Range(int start, int endExclusive, long sum) { }

    private static boolean fits(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        return width <= values.length;
    }

    /** O(n) time and O(1) auxiliary storage. Does not change the input. */
    public static Optional<Range> maximum(int[] values, int width) {
        if (!fits(values, width)) return Optional.empty();
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        long best = sum;
        int bestStart = 0;
        for (int right = width; right < values.length; right++) {
            // Each operation uses long state. No overflowing int difference.
            sum -= values[right - width];
            sum += values[right];
            if (sum > best) {
                best = sum;
                bestStart = right - width + 1;
            }
        }
        return Optional.of(new Range(bestStart, bestStart + width, best));
    }

    /** Independent nested sums: O((n-width+1)*width) time, O(1) storage. */
    public static Optional<Range> recomputedMaximum(int[] values, int width) {
        if (!fits(values, width)) return Optional.empty();
        Range best = null;
        for (int start = 0; start <= values.length - width; start++) {
            long sum = 0;
            for (int offset = 0; offset < width; offset++) sum += values[start + offset];
            if (best == null || sum > best.sum()) best = new Range(start, start + width, sum);
        }
        return Optional.of(best);
    }

    /** Prefix alternative: O(n) time and O(n) extra storage. */
    public static Optional<Range> prefixMaximum(int[] values, int width) {
        if (!fits(values, width)) return Optional.empty();
        // n+1 is formed in long before allocation length is checked.
        int length = Math.toIntExact((long) values.length + 1);
        long[] prefix = new long[length];
        for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
        Range best = null;
        for (int start = 0; start <= values.length - width; start++) {
            long sum = prefix[start + width] - prefix[start];
            if (best == null || sum > best.sum()) best = new Range(start, start + width, sum);
        }
        return Optional.of(best);
    }
}
