package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;

/** First true boundary. Selected arrays must be nondecreasing; callbacks must be stable F* T*. */
public final class LowerBound {
    private LowerBound() { }
    public record Step(int low, int high, int middle, boolean accepted) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    /** Returns an absolute index in [from,to], including the exclusive to sentinel. */
    public static int iterative(int[] values, int from, int to, int target) {
        range(values, from, to);
        return firstTrue(from, to, i -> values[i] >= target);
    }
    public static int recursive(int[] values, int from, int to, int target) {
        range(values, from, to);
        return recurse(values, from, to, target);
    }
    public static int linear(int[] values, int from, int to, int target) {
        range(values, from, to);
        int i = from;
        while (i < to && values[i] < target) i++;
        return i;
    }
    /** Order validation is O(to-from), not part of a logarithmic claim. */
    public static int checked(int[] values, int from, int to, int target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return firstTrue(from, to, i -> values[i] >= target);
    }
    /** Requires 0 <= from <= to. Never evaluates predicate at the to sentinel. */
    public static int firstTrue(int from, int to, IntPredicate predicate) {
        Objects.requireNonNull(predicate, "predicate");
        if (from < 0 || to < from) throw new IllegalArgumentException("invalid nonnegative interval");
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (predicate.test(middle)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
    public static Trace inspect(int[] values, int from, int to, int target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            boolean accepted = values[middle] >= target;
            steps.add(new Step(low, high, middle, accepted));
            if (accepted) high = middle;
            else low = middle + 1;
        }
        return new Trace(low, steps);
    }
    private static int recurse(int[] values, int low, int high, int target) {
        if (low == high) return low;
        int middle = low + (high - low) / 2;
        if (values[middle] >= target) return recurse(values, low, middle, target);
        return recurse(values, middle + 1, high, target);
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
