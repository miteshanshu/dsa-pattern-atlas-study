package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Iterative exact-match search in a sorted, stable half-open input range. */
public final class IterativeBinarySearch {
    private IterativeBinarySearch() { }
    public enum Decision { LEFT, RIGHT, FOUND }
    /** Bounds are inclusive in this diagnostic closed-interval trace. */
    public record Step(int low, int high, int middle, int value,
                       Decision decision, int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** Range is [from,to). Values outside it need not be sorted. */
    public static int closed(int[] values, int from, int to, int target) {
        range(values, from, to);
        return closedCore(values, from, to, target, null);
    }

    /** Same any-match contract, but the live candidate interval excludes high. */
    public static int halfOpen(int[] values, int from, int to, int target) {
        range(values, from, to);
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] == target) return middle;
            if (values[middle] < target) low = middle + 1;
            else high = middle;
        }
        return -1;
    }

    /** Validation is linear in range length; other methods assume sorted order. */
    public static int checked(int[] values, int from, int to, int target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return closedCore(values, from, to, target, null);
    }

    public static Trace inspect(int[] values, int from, int to, int target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        return new Trace(closedCore(values, from, to, target, steps), steps);
    }

    private static int closedCore(int[] a, int from, int to, int target, List<Step> steps) {
        int low = from, high = to - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = a[middle];
            if (value == target) {
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.FOUND, low, high));
                return middle;
            }
            if (value < target) {
                int nextLow = middle + 1;
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.RIGHT, nextLow, high));
                low = nextLow;
            } else {
                int nextHigh = middle - 1;
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.LEFT, low, nextHigh));
                high = nextHigh;
            }
        }
        return -1;
    }

    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
