package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Read-only one-dimensional strict peaks. Fast search assumes unequal neighbours. */
public final class PeakElement {
    private PeakElement() { }

    public record Step(int low, int high, int mid, int value, int rightValue,
                       int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** An endpoint only has its existing neighbour. Invalid indices return false. */
    public static boolean isStrictPeak(int[] values, int index) {
        Objects.requireNonNull(values, "values");
        return index >= 0 && index < values.length
                && (index == 0 || values[index] > values[index - 1])
                && (index == values.length - 1 || values[index] > values[index + 1]);
    }

    /** First strict peak in any array, including arrays with adjacent equal values. */
    public static int linearIndex(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 0; i < values.length; i++) if (isStrictPeak(values, i)) return i;
        return -1;
    }

    /** Any strict peak. Empty returns -1; adjacent unequal values are a precondition. */
    public static int index(int[] values) { return search(values, null); }

    /** Validates the whole adjacent-unequal domain first, so total time is O(n). */
    public static int checkedIndex(int[] values) {
        requireUnequalNeighbours(values);
        return index(values);
    }

    public static void requireUnequalNeighbours(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (values[i] == values[i - 1]) throw new IllegalArgumentException("equal neighbours");
        }
    }

    /** O(log n) retained trace; ordinary index uses O(1) auxiliary space. */
    public static Trace trace(int[] values) {
        List<Step> steps = new ArrayList<>();
        return new Trace(search(values, steps), steps);
    }

    private static int search(int[] values, List<Step> steps) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            int nextLow = low, nextHigh = high;
            if (values[mid] < values[mid + 1]) nextLow = mid + 1;
            else nextHigh = mid;
            if (steps != null) steps.add(new Step(low, high, mid, values[mid],
                    values[mid + 1], nextLow, nextHigh));
            low = nextLow;
            high = nextHigh;
        }
        return low;
    }
}
