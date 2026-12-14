package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;

/** Read-only minimum search. Fast methods assume the named sorted-rotation domain. */
public final class RotatedMinimum {
    private RotatedMinimum() { }

    public record Step(int low, int high, int mid, int middleValue, int rightValue,
                       String decision, int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** First physical minimum on any array. Empty returns -1. */
    public static int linearIndex(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int best = 0;
        for (int i = 1; i < values.length; i++) if (values[i] < values[best]) best = i;
        return best;
    }

    /** Unique minimum and sorted split for a rotation of strictly increasing values. */
    public static int distinctIndex(int[] values) { return search(values, false, null); }

    /** Any minimum occurrence. This index is NOT guaranteed to be a sorted split. */
    public static int duplicateIndex(int[] values) { return search(values, true, null); }

    public static OptionalInt distinctValue(int[] values) {
        int index = distinctIndex(values);
        return index < 0 ? OptionalInt.empty() : OptionalInt.of(values[index]);
    }

    public static OptionalInt duplicateValue(int[] values) {
        int index = duplicateIndex(values);
        return index < 0 ? OptionalInt.empty() : OptionalInt.of(values[index]);
    }

    public static Trace inspectDistinct(int[] values) { return inspect(values, false); }
    public static Trace inspectDuplicates(int[] values) { return inspect(values, true); }
    private static Trace inspect(int[] values, boolean duplicates) {
        List<Step> steps = new ArrayList<>();
        int index = search(values, duplicates, steps);
        return new Trace(index, steps);
    }

    private static int search(int[] values, boolean duplicates, List<Step> steps) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1;
        while (low < high) {
            int oldLow = low, oldHigh = high;
            int mid = low + (high - low) / 2;
            int middle = values[mid], right = values[high];
            String decision;
            if (middle > right) {
                low = mid + 1;
                decision = "minimum strictly right";
            } else if (middle < right || !duplicates) {
                high = mid;
                decision = "keep midpoint and left";
            } else {
                high--;
                decision = "equal copy survives at midpoint";
            }
            if (steps != null) steps.add(new Step(oldLow, oldHigh, mid, middle, right,
                    decision, low, high));
        }
        return low;
    }

    /** Distinct-only alternative: first true for values[i] <= original last value. */
    public static int fixedLastIndex(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1, last = values[high];
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (values[mid] <= last) high = mid;
            else low = mid + 1;
        }
        return low;
    }

    public static int checkedDistinctIndex(int[] values) {
        requireRotation(values, true);
        return distinctIndex(values);
    }
    public static int checkedDuplicateIndex(int[] values) {
        requireRotation(values, false);
        return duplicateIndex(values);
    }

    /** Linear certification is separate from the fast core's cost. */
    private static void requireRotation(int[] values, boolean strict) {
        Objects.requireNonNull(values, "values");
        if (values.length < 2) return;
        int drops = 0;
        for (int i = 0; i < values.length; i++) {
            int next = i == values.length - 1 ? 0 : i + 1;
            if (strict && values[i] == values[next]) throw new IllegalArgumentException("duplicate edge");
            if (values[i] > values[next] && ++drops > 1)
                throw new IllegalArgumentException("not a sorted rotation");
        }
    }
}
