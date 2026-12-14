package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Read-only search. Fast distinct methods assume a rotation of a strictly increasing array. */
public final class RotatedSearch {
    private RotatedSearch() { }

    public record Step(int low, int high, int mid, int value, String decision,
                       int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** First physical match, useful as an independent baseline even on arbitrary arrays. */
    public static int linear(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = 0; i < values.length; i++) if (values[i] == target) return i;
        return -1;
    }

    public static int distinct(int[] values, int target) {
        return search(values, target, null);
    }

    public static Trace inspect(int[] values, int target) {
        List<Step> steps = new ArrayList<>();
        int index = search(values, target, steps);
        return new Trace(index, steps);
    }

    private static int search(int[] values, int target, List<Step> steps) {
        Objects.requireNonNull(values, "values");
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int oldLow = low, oldHigh = high;
            int mid = low + (high - low) / 2;
            if (values[mid] == target) {
                if (steps != null) steps.add(new Step(low, high, mid, values[mid], "found", low, high));
                return mid;
            }
            String decision;
            if (values[low] <= values[mid]) {
                if (values[low] <= target && target < values[mid]) {
                    high = mid - 1;
                    decision = "left sorted, keep left";
                } else {
                    low = mid + 1;
                    decision = "left sorted, discard left";
                }
            } else {
                if (values[mid] < target && target <= values[high]) {
                    low = mid + 1;
                    decision = "right sorted, keep right";
                } else {
                    high = mid - 1;
                    decision = "right sorted, discard right";
                }
            }
            if (steps != null) steps.add(new Step(oldLow, oldHigh, mid, values[mid], decision, low, high));
        }
        return -1;
    }

    /** Linear certification is additional work. It is not part of the logarithmic fast core. */
    public static int checkedDistinct(int[] values, int target) {
        requireRotation(values, true);
        return distinct(values, target);
    }

    /** Duplicates allowed. Returns any physical match, not necessarily the first. */
    public static int withDuplicates(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (values[mid] == target) return mid;
            if (values[low] == values[mid] && values[mid] == values[high]) {
                low++;
                high--;
            } else if (values[low] <= values[mid]) {
                if (values[low] <= target && target < values[mid]) high = mid - 1;
                else low = mid + 1;
            } else {
                if (values[mid] < target && target <= values[high]) low = mid + 1;
                else high = mid - 1;
            }
        }
        return -1;
    }

    public static int checkedDuplicates(int[] values, int target) {
        requireRotation(values, false);
        return withDuplicates(values, target);
    }

    /** Two-pass distinct alternative: identify a seam, then search one sorted physical run. */
    public static int viaPivot(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (values[mid] > values[high]) low = mid + 1;
            else high = mid;
        }
        int pivot = low;
        low = 0;
        high = values.length - 1;
        if (pivot != 0) {
            if (target >= values[0]) high = pivot - 1;
            else low = pivot;
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (values[mid] == target) return mid;
            if (values[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    /** Circular adjacent edges certify one sorted run after a possible cut. */
    private static void requireRotation(int[] values, boolean strict) {
        Objects.requireNonNull(values, "values");
        if (values.length < 2) return;
        int breaks = 0;
        for (int i = 0; i < values.length; i++) {
            int next = i == values.length - 1 ? 0 : i + 1;
            if (strict && values[i] == values[next]) throw new IllegalArgumentException("duplicate edge");
            if (values[i] > values[next] && ++breaks > 1) throw new IllegalArgumentException("not a sorted rotation");
        }
    }
}
