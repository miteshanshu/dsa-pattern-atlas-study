package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Absolute inclusive endpoints inside a nondecreasing selected range. */
public final class FirstLastOccurrence {
    private FirstLastOccurrence() { }
    public record Matches(int first, int last) {
        public Matches {
            if (!((first == -1 && last == -1) || (first >= 0 && last >= first && last < Integer.MAX_VALUE)))
                throw new IllegalArgumentException("invalid endpoint pair");
        }
        public boolean found() { return first >= 0; }
        public int count() { return found() ? last - first + 1 : 0; }
    }
    public record Step(boolean seekingFirst, int low, int high, int middle, int saved) { }
    public record Trace(Matches matches, List<Step> steps) {
        public Trace {
            Objects.requireNonNull(matches, "matches");
            steps = List.copyOf(steps);
        }
    }
    public static Matches direct(int[] values, int from, int to, long target) {
        range(values, from, to);
        int first = endpoint(values, from, to, target, true, null);
        if (first == -1) return new Matches(-1, -1);
        return new Matches(first, endpoint(values, first, to, target, false, null));
    }
    /** Baseline also works on unsorted input, but then the span need not be all equal. */
    public static Matches linear(int[] values, int from, int to, long target) {
        range(values, from, to);
        int first = -1, last = -1;
        for (int i = from; i < to; i++) if (values[i] == target) {
            if (first == -1) first = i;
            last = i;
        }
        return new Matches(first, last);
    }
    public static Matches boundaries(int[] values, int from, int to, long target) {
        range(values, from, to);
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] >= target) high = middle;
            else low = middle + 1;
        }
        int first = low;
        if (first == to || values[first] != target) return new Matches(-1, -1);
        high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] > target) high = middle;
            else low = middle + 1;
        }
        return new Matches(first, low - 1);
    }
    /** Order validation takes linear time in the selected length. */
    public static Matches checked(int[] values, int from, int to, long target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) if (values[i] > values[i + 1])
            throw new IllegalArgumentException("range must be nondecreasing");
        return direct(values, from, to, target);
    }
    public static Trace inspect(int[] values, int from, int to, long target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int first = endpoint(values, from, to, target, true, steps);
        int last = first == -1 ? -1 : endpoint(values, first, to, target, false, steps);
        return new Trace(new Matches(first, last), steps);
    }
    private static int endpoint(int[] values, int low, int high, long target,
                                boolean first, List<Step> steps) {
        int saved = -1;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] == target) saved = middle;
            if (steps != null) steps.add(new Step(first, low, high, middle, saved));
            // Equality keeps a candidate, then searches for a better endpoint.
            if (values[middle] > target || (first && values[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return saved;
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
