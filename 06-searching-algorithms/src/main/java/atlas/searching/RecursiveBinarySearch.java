package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Recursive any-match search. Only the selected half-open input range must be sorted. */
public final class RecursiveBinarySearch {
    private RecursiveBinarySearch() { }
    public enum Branch { LEFT, RIGHT, FOUND }
    /** One nonempty helper call. low/high are inclusive and depth starts at one. */
    public record Step(int low, int high, int middle, int value, int depth, Branch branch) { }
    /** A miss ends in exactly one empty helper call, which does not read the array. */
    public record Trace(int index, List<Step> steps, int emptyCalls) {
        public Trace { steps = List.copyOf(steps); }
        public int helperCalls() { return steps.size() + emptyCalls; }
    }
    public static int closed(int[] values, int from, int to, int target) {
        range(values, from, to);
        return closedCore(values, from, to - 1, target, 1, null);
    }
    public static int halfOpen(int[] values, int from, int to, int target) {
        range(values, from, to);
        return halfOpenCore(values, from, to, target);
    }
    /** This entry point checks order in linear time before the logarithmic search. */
    public static int checked(int[] values, int from, int to, int target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return closedCore(values, from, to - 1, target, 1, null);
    }
    public static Trace inspect(int[] values, int from, int to, int target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int index = closedCore(values, from, to - 1, target, 1, steps);
        return new Trace(index, steps, index < 0 ? 1 : 0);
    }
    private static int closedCore(int[] a, int low, int high, int target,
                                  int depth, List<Step> steps) {
        if (low > high) return -1;
        int middle = low + (high - low) / 2;
        int value = a[middle];
        Branch branch = value == target ? Branch.FOUND : value < target ? Branch.RIGHT : Branch.LEFT;
        if (steps != null) steps.add(new Step(low, high, middle, value, depth, branch));
        if (value == target) return middle;
        if (value < target) return closedCore(a, middle + 1, high, target, depth + 1, steps);
        return closedCore(a, low, middle - 1, target, depth + 1, steps);
    }
    private static int halfOpenCore(int[] a, int low, int high, int target) {
        if (low == high) return -1;
        int middle = low + (high - low) / 2;
        if (a[middle] == target) return middle;
        if (a[middle] < target) return halfOpenCore(a, middle + 1, high, target);
        return halfOpenCore(a, low, middle, target);
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
