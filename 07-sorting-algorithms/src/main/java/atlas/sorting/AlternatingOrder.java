package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Adjacent order is weaker than sorted order. Equal neighbors are allowed unless strict is named. */
public final class AlternatingOrder {
    private AlternatingOrder() { }

    /** O(n) comparisons, O(1) state, mutates values. true means even positions are peaks. */
    public static void repairInPlace(int[] values, boolean evenPeaks) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (broken(values, i, evenPeaks)) swap(values, i - 1, i);
        }
    }

    /** Sorted baseline, input preserved. O(n log n) time and O(n) output storage. */
    public static int[] sortedWave(int[] values, boolean evenPeaks) {
        Objects.requireNonNull(values, "values");
        int[] result = values.clone();
        Arrays.sort(result);
        int start = evenPeaks ? 0 : 1;
        for (int i = start; i < result.length - 1; i += 2) swap(result, i, i + 1);
        return result;
    }

    /** Strict valley-first order, or false with the input unchanged when impossible. */
    public static boolean tryStrictSorted(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] sorted = values.clone(), result = new int[values.length];
        Arrays.sort(sorted);
        int low = (sorted.length - 1) / 2, high = sorted.length - 1;
        for (int i = 0; i < result.length; i++) {
            result[i] = sorted[(i & 1) == 0 ? low-- : high--];
        }
        if (!isAlternating(result, false, true)) return false;
        System.arraycopy(result, 0, values, 0, result.length);
        return true;
    }

    /** Expected O(n), worst O(n*n), O(n) atomic working copy. Does not promise O(1) total space. */
    public static boolean tryStrictMedian(int[] values, long seed) {
        Objects.requireNonNull(values, "values");
        if (values.length < 2) return true;
        int[] work = values.clone();
        int median = RankSelection.selectInPlace(work, work.length / 2, seed);
        int large = 0, scan = 0, small = work.length - 1;
        while (scan <= small) {
            int physical = virtualIndex(scan, work.length);
            if (work[physical] > median) {
                swap(work, virtualIndex(large++, work.length), physical);
                scan++;
            } else if (work[physical] < median) {
                swap(work, physical, virtualIndex(small--, work.length));
            } else scan++;
        }
        if (!isAlternating(work, false, true)) return false;
        System.arraycopy(work, 0, values, 0, work.length);
        return true;
    }

    /** Odd physical slots first, then even slots. long prevents overflow before modulo. */
    public static int virtualIndex(int position, int length) {
        if (length <= 0 || position < 0 || position >= length) {
            throw new IllegalArgumentException("invalid virtual position");
        }
        return (int) ((1L + 2L * position) % (length | 1L));
    }

    public static boolean isAlternating(int[] values, boolean evenPeaks, boolean strict) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            boolean up = ((i & 1) == 1) != evenPeaks;
            if (up ? (strict ? values[i - 1] >= values[i] : values[i - 1] > values[i])
                    : (strict ? values[i - 1] <= values[i] : values[i - 1] < values[i])) return false;
        }
        return true;
    }

    private static boolean broken(int[] a, int i, boolean evenPeaks) {
        boolean up = ((i & 1) == 1) != evenPeaks;
        return up ? a[i - 1] > a[i] : a[i - 1] < a[i];
    }
    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }

    public record Step(int right, boolean upward, boolean swapped, List<Integer> after) {
        public Step { after = List.copyOf(after); }
    }
    public record Trace(boolean evenPeaks, List<Step> steps, List<Integer> result) {
        public Trace { steps = List.copyOf(steps); result = List.copyOf(result); }
    }

    /** Owned full snapshots for at most48 values. Copying makes the trace O(n*n). */
    public static Trace trace(int[] values, boolean evenPeaks) {
        Objects.requireNonNull(values, "values");
        if (values.length > 48) throw new IllegalArgumentException("trace limit is48 values");
        int[] a = values.clone();
        List<Step> steps = new ArrayList<>();
        for (int i = 1; i < a.length; i++) {
            boolean swapped = broken(a, i, evenPeaks);
            if (swapped) swap(a, i - 1, i);
            steps.add(new Step(i, ((i & 1) == 1) != evenPeaks, swapped, boxed(a)));
        }
        return new Trace(evenPeaks, steps, boxed(a));
    }
    private static List<Integer> boxed(int[] a) { return Arrays.stream(a).boxed().toList(); }
}
