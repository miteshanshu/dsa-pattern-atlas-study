package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** First value strictly greater than target in a nondecreasing selected range. */
public final class UpperBound {
    private UpperBound() { }
    public record Step(int low, int high, int middle, boolean greater) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    /** Returns an absolute index in [from,to]; to means no qualifying value. */
    public static int iterative(int[] values, int from, int to, long target) {
        range(values, from, to);
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] > target) high = middle;
            else low = middle + 1;
        }
        return low;
    }
    public static int recursive(int[] values, int from, int to, long target) {
        range(values, from, to);
        return recurse(values, from, to, target);
    }
    public static int linear(int[] values, int from, int to, long target) {
        range(values, from, to);
        int index = from;
        while (index < to && values[index] <= target) index++;
        return index;
    }
    /** Validation adds linear time. It does not sort or modify the caller's range. */
    public static int checked(int[] values, int from, int to, long target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return iterative(values, from, to, target);
    }
    public static Trace inspect(int[] values, int from, int to, long target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            boolean greater = values[middle] > target;
            steps.add(new Step(low, high, middle, greater));
            if (greater) high = middle;
            else low = middle + 1;
        }
        return new Trace(low, steps);
    }
    private static int recurse(int[] values, int low, int high, long target) {
        if (low == high) return low;
        int middle = low + (high - low) / 2;
        if (values[middle] > target) return recurse(values, low, middle, target);
        return recurse(values, middle + 1, high, target);
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
