package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Left insertion gaps in a nondecreasing selected range. No input writes. */
public final class SearchInsertPosition {
    private SearchInsertPosition() { }
    public record Step(int low, int high, int middle, boolean beforeTarget) { }
    public record Trace(int position, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    /** Absolute gap in [from,to]; to is valid as a result, never as an element read. */
    public static int position(int[] values, int from, int to, long target) {
        range(values, from, to);
        return locate(values, from, to, target, null);
    }
    public static int linear(int[] values, int from, int to, long target) {
        range(values, from, to);
        int i = from;
        while (i < to && values[i] < target) i++;
        return i;
    }
    /** O(to-from) validation followed by O(log(to-from+1)) search. */
    public static int checked(int[] values, int from, int to, long target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) if (values[i] > values[i + 1])
            throw new IllegalArgumentException("selected range must be nondecreasing");
        return locate(values, from, to, target, null);
    }
    public static int recursive(int[] values, int from, int to, long target) {
        range(values, from, to);
        return recurse(values, from, to, target);
    }
    public static Trace inspect(int[] values, int from, int to, long target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int result = locate(values, from, to, target, steps);
        return new Trace(result, steps);
    }
    /** New owned array. Caller guarantees the whole input is nondecreasing. */
    public static int[] insertCopy(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        if (values.length == Integer.MAX_VALUE) throw new IllegalArgumentException("no larger int length");
        int at = position(values, 0, values.length, target);
        int[] out = new int[values.length + 1];
        System.arraycopy(values, 0, out, 0, at);
        out[at] = target;
        System.arraycopy(values, at, out, at + 1, values.length - at);
        return out;
    }
    private static int locate(int[] a, int low, int high, long target, List<Step> steps) {
        while (low < high) {
            int middle = low + (high - low) / 2;
            boolean before = a[middle] < target;
            if (steps != null) steps.add(new Step(low, high, middle, before));
            if (before) low = middle + 1;
            else high = middle;
        }
        return low;
    }
    private static int recurse(int[] a, int low, int high, long target) {
        if (low == high) return low;
        int middle = low + (high - low) / 2;
        return a[middle] < target ? recurse(a, middle + 1, high, target)
                : recurse(a, low, middle, target);
    }
    static void range(int[] a, int from, int to) {
        Objects.requireNonNull(a, "values");
        if (from < 0 || from > to || to > a.length) throw new IndexOutOfBoundsException("range");
    }
}
