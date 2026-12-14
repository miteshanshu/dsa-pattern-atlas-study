package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Sorted prefixes with strict ties. Counts key comparisons and array-slot writes. */
public final class PrefixInsertion {
    private PrefixInsertion() { }
    public static final int TRACE_LIMIT = 64;
    public record Stats(long comparisons, long shifts, long writes, long swaps, int passes) { }
    public record Item(int key, String label) { }
    public record Pass(int nextIndex, int key, int insertionIndex, long comparisons,
                       int shifts, List<Integer> before, List<Integer> after) {
        public Pass { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Stats stats, List<Pass> passes) {
        public Trace { passes = List.copyOf(passes); }
    }

    /** Adjacent-exchange baseline. Every exchange repairs one strict inversion. */
    public static Stats adjacent(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, swaps = 0;
        for (int i = 1; i < values.length; i++) {
            int j = i;
            while (j > 0) {
                comparisons++;
                if (values[j - 1] <= values[j]) break;
                int old = values[j]; values[j] = values[j - 1]; values[j - 1] = old;
                swaps++; j--;
            }
        }
        return new Stats(comparisons, 0, 2L * swaps, swaps, Math.max(0, values.length - 1));
    }

    /** O(n + inversions) time, O(1) auxiliary state. Accepts every signed int. */
    public static Stats sort(int[] values) {
        Objects.requireNonNull(values, "values");
        return run(values, null);
    }

    /** Bounded teaching output. Two full snapshots per pass cost O(n^2) storage. */
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length > TRACE_LIMIT) throw new IllegalArgumentException("trace limit");
        List<Pass> passes = new ArrayList<>();
        return new Trace(run(values, passes), passes);
    }

    private static Stats run(int[] values, List<Pass> trace) {
        long comparisons = 0, shifts = 0, writes = 0;
        for (int i = 1; i < values.length; i++) {
            List<Integer> before = trace == null ? null : snapshot(values);
            int key = values[i], hole = i;
            long previousComparisons = comparisons;
            while (hole > 0) {
                comparisons++;
                if (values[hole - 1] <= key) break;
                values[hole] = values[hole - 1];
                shifts++; writes++; hole--;
            }
            // A stationary key already occupies its slot, so no redundant write.
            if (hole != i) { values[hole] = key; writes++; }
            if (trace != null) trace.add(new Pass(i, key, hole,
                    comparisons - previousComparisons, i - hole, before, snapshot(values)));
        }
        return new Stats(comparisons, shifts, writes, 0, Math.max(0, values.length - 1));
    }

    /** Upper-bound search preserves ties. Reduces comparisons, not the shift count. */
    public static Stats binary(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, shifts = 0, writes = 0;
        for (int i = 1; i < values.length; i++) {
            int key = values[i], low = 0, high = i;
            while (low < high) {
                int mid = low + (high - low) / 2;
                comparisons++;
                if (values[mid] <= key) low = mid + 1;
                else high = mid;
            }
            for (int j = i; j > low; j--) {
                values[j] = values[j - 1]; shifts++; writes++;
            }
            if (low != i) { values[low] = key; writes++; }
        }
        return new Stats(comparisons, shifts, writes, 0, Math.max(0, values.length - 1));
    }

    /** Stable identity-preserving version, using the same strict linear insertion. */
    public static Stats items(Item[] values, boolean binarySearch) {
        Objects.requireNonNull(values, "values");
        for (Item item : values) Objects.requireNonNull(item, "item");
        long comparisons = 0, shifts = 0, writes = 0;
        for (int i = 1; i < values.length; i++) {
            Item key = values[i]; int hole = i;
            if (binarySearch) {
                int low = 0, high = i;
                while (low < high) {
                    int mid = low + (high - low) / 2;
                    comparisons++;
                    if (values[mid].key() <= key.key()) low = mid + 1;
                    else high = mid;
                }
                while (hole > low) {
                    values[hole] = values[hole - 1]; hole--; shifts++; writes++;
                }
            } else {
                while (hole > 0) {
                    comparisons++;
                    if (values[hole - 1].key() <= key.key()) break;
                    values[hole] = values[hole - 1]; hole--; shifts++; writes++;
                }
            }
            if (hole != i) { values[hole] = key; writes++; }
        }
        return new Stats(comparisons, shifts, writes, 0, Math.max(0, values.length - 1));
    }

    private static List<Integer> snapshot(int[] values) {
        List<Integer> result = new ArrayList<>(values.length);
        for (int value : values) result.add(value);
        return result;
    }
}
