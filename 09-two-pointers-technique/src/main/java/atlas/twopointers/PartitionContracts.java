package atlas.twopointers;

import java.util.Objects;
import java.util.Random;

/** Different return contracts for different partition proofs, never interchangeable. */
public final class PartitionContracts {
    private PartitionContracts() {}
    public record Boundary(int index, long comparisons, long swapCalls) {}
    public record StableBoundary(int index, long classifications, long shiftedCells) {}

    /** Unstable binary grouping: [from,index) < threshold; [index,to) >= threshold. */
    public static Boundary lessThan(int[] values, int from, int to, int threshold) {
        range(values, from, to);
        int left = from, right = to;
        long comparisons = 0, swaps = 0;
        while (left < right) {
            comparisons++;
            if (values[left] < threshold) left++;
            else {
                swap(values, left, --right);
                swaps++;
                // The replacement is unknown, so left does not move.
            }
        }
        return new Boundary(left, comparisons, swaps);
    }

    /** Stable adjacent rotation baseline. Best linear, worst quadratic array writes. */
    public static StableBoundary stableLessThan(int[] values, int from, int to, int threshold) {
        range(values, from, to);
        int boundary = from;
        long comparisons = 0, shifts = 0;
        for (int scan = from; scan < to; scan++) {
            comparisons++;
            if (values[scan] < threshold) {
                int saved = values[scan];
                for (int hole = scan; hole > boundary; hole--) {
                    values[hole] = values[hole - 1];
                    shifts++;
                }
                values[boundary++] = saved;
            }
        }
        // This baseline reports shifts in its own type, not as swap calls.
        return new StableBoundary(boundary, comparisons, shifts);
    }

    /** Chooses an actual occurrence. Returns its final rank position, not a Hoare split. */
    public static Boundary pivotFinal(int[] values, int from, int to, int pivotIndex) {
        range(values, from, to);
        if (pivotIndex < from || pivotIndex >= to) throw new IndexOutOfBoundsException("pivot outside range");
        int pivot = values[pivotIndex];
        swap(values, pivotIndex, to - 1);
        int boundary = from;
        long swaps = 1;
        for (int scan = from; scan < to - 1; scan++) {
            if (values[scan] < pivot) {
                swap(values, boundary++, scan);
                swaps++;
            }
        }
        swap(values, boundary, to - 1);
        return new Boundary(boundary, to - from - 1L, swaps + 1);
    }

    /** Requires at least two cells. Both nonempty sides include unfixed pivot occurrences. */
    public static Boundary hoareSplit(int[] values, int from, int to) {
        range(values, from, to);
        if (to - from < 2) throw new IllegalArgumentException("split needs two cells");
        return split(values, from, to);
    }

    private static Boundary split(int[] values, int from, int to) {
        int pivot = values[from];
        int left = from - 1, right = to;
        long comparisons = 0, swaps = 0;
        while (true) {
            do { left++; comparisons++; } while (values[left] < pivot);
            do { right--; comparisons++; } while (values[right] > pivot);
            if (left >= right) return new Boundary(right + 1, comparisons, swaps);
            swap(values, left, right);
            swaps++;
            // Both scans advance before comparing again, even on equal keys.
        }
    }

    /** Zero-based rank within [from,to). Does not sort the two surviving groups. */
    public static int selectInPlace(int[] values, int from, int to, int rank, Random random) {
        range(values, from, to);
        Objects.requireNonNull(random, "random");
        if (rank < 0 || rank >= to - from) throw new IndexOutOfBoundsException("invalid rank");
        int wanted = from + rank;
        while (to - from > 1) {
            // A fresh uniform actual occurrence supports expected-linear selection.
            int chosen = from + random.nextInt(to - from);
            swap(values, from, chosen);
            int cut = split(values, from, to).index();
            if (wanted < cut) to = cut;
            else from = cut;
        }
        return values[from];
    }

    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        if (from < 0 || from > to || to > values.length) throw new IndexOutOfBoundsException("invalid half-open range");
    }
    private static void swap(int[] a, int i, int j) {
        int saved = a[i]; a[i] = a[j]; a[j] = saved;
    }
}
