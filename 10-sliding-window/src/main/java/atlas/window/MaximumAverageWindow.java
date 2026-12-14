package atlas.window;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

/** Exact integer sums choose the window; floating division is presentation only. */
public final class MaximumAverageWindow {
    private MaximumAverageWindow() { }

    public record MeanRange(int start, int endExclusive, long sum) {
        public MeanRange {
            if (start < 0 || endExclusive <= start) {
                throw new IllegalArgumentException("a nonempty original range is required");
            }
        }
        public int length() { return endExclusive - start; }
        /** Approximate display. The exact mean remains sum / length. */
        public double asDouble() { return (double) sum / length(); }
    }

    private static boolean fits(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        return width <= values.length;
    }

    /** O(n) time, O(1) auxiliary storage. Equal sums retain the earliest start. */
    public static Optional<MeanRange> maximum(int[] values, int width) {
        if (!fits(values, width)) return Optional.empty();
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        long best = sum;
        int start = 0;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            if (sum > best) {
                best = sum;
                start = right - width + 1;
            }
        }
        return Optional.of(new MeanRange(start, start + width, best));
    }

    /** Independent O((n-width+1)*width) baseline with O(1) working storage. */
    public static Optional<MeanRange> recomputedMaximum(int[] values, int width) {
        if (!fits(values, width)) return Optional.empty();
        MeanRange best = null;
        for (int start = 0; start <= values.length - width; start++) {
            long sum = 0;
            for (int j = start; j < start + width; j++) sum += values[j];
            if (best == null || sum > best.sum()) {
                best = new MeanRange(start, start + width, sum);
            }
        }
        return Optional.of(best);
    }

    /** O(n) time and O(n) auxiliary storage. All prefixes use exact long sums. */
    public static Optional<MeanRange> prefixMaximum(int[] values, int width) {
        if (!fits(values, width)) return Optional.empty();
        long[] prefix = new long[Math.toIntExact((long) values.length + 1)];
        for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
        MeanRange best = null;
        for (int start = 0; start <= values.length - width; start++) {
            long sum = prefix[start + width] - prefix[start];
            if (best == null || sum > best.sum()) {
                best = new MeanRange(start, start + width, sum);
            }
        }
        return Optional.of(best);
    }

    /** Signed-int extension: sum / width >= threshold iff sum >= width*threshold. */
    public static int countAtLeast(int[] values, int width, int threshold) {
        if (!fits(values, width)) return 0;
        long required = (long) width * threshold;
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        int count = sum >= required ? 1 : 0;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            if (sum >= required) count++;
        }
        return count;
    }

    /**
     * O(n) time, O(1) working space plus the O(n) returned array.
     * -1 marks missing windows, but can also be a valid signed truncated mean.
     */
    public static int[] centeredTruncated(int[] values, int radius) {
        Objects.requireNonNull(values, "values");
        if (radius < 0) throw new IllegalArgumentException("radius must be nonnegative");
        int[] result = new int[values.length];
        Arrays.fill(result, -1);
        long width = 2L * radius + 1;
        if (width > values.length) return result;
        int length = (int) width;
        long sum = 0;
        for (int i = 0; i < length; i++) sum += values[i];
        result[radius] = (int) (sum / length);
        for (int right = length; right < values.length; right++) {
            sum -= values[right - length];
            sum += values[right];
            result[right - radius] = (int) (sum / length);
        }
        return result;
    }
}
