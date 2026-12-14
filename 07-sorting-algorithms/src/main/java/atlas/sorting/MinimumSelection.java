package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Ascending minimum selection. Counts key comparisons, real swaps and array writes. */
public final class MinimumSelection {
    private MinimumSelection() { }
    public static final int TRACE_LIMIT = 64;
    public record Stats(long comparisons, long swaps, long writes, int passes) { }
    public record Item(int key, String label) { }
    public record Pass(int fixedIndex, int minimumIndex, List<Integer> before,
                       List<Integer> after, long comparisons, boolean swapped) {
        public Pass { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Stats stats, List<Pass> passes) {
        public Trace { passes = List.copyOf(passes); }
    }

    /** Immediate exchange baseline, not one-swap-per-pass selection. */
    public static Stats exchangeOnDiscovery(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            passes++;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j] < values[i]) { exchange(values, i, j); swaps++; }
            }
        }
        return new Stats(comparisons, swaps, 2L * swaps, passes);
    }

    /** All int keys allowed. O(n^2) time on every order, O(1) auxiliary space. */
    public static Stats sort(int[] values) {
        Objects.requireNonNull(values, "values");
        return run(values, null);
    }

    /** One before/after snapshot per pass, O(n^2) retained output, not O(1). */
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length > TRACE_LIMIT) throw new IllegalArgumentException("trace limit");
        List<Pass> passes = new ArrayList<>();
        return new Trace(run(values, passes), passes);
    }

    private static Stats run(int[] values, List<Pass> trace) {
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            List<Integer> before = trace == null ? null : snapshot(values);
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j] < values[minimum]) minimum = j;
            }
            boolean swapped = minimum != i;
            if (swapped) { exchange(values, i, minimum); swaps++; }
            passes++;
            if (trace != null) trace.add(new Pass(i, minimum, before, snapshot(values),
                    values.length - i - 1L, swapped));
        }
        return new Stats(comparisons, swaps, 2L * swaps, passes);
    }

    /** Strict ties keep the first minimum, but distant swapping is still unstable. */
    public static Stats swapItems(Item[] values) {
        checkItems(values);
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j].key() < values[minimum].key()) minimum = j;
            }
            if (minimum != i) {
                Item item = values[i]; values[i] = values[minimum]; values[minimum] = item;
                swaps++;
            }
            passes++;
        }
        return new Stats(comparisons, swaps, 2L * swaps, passes);
    }

    /** Stable selection moves the first minimum across the intervening range by shifts. */
    public static Stats stableItems(Item[] values) {
        checkItems(values);
        long comparisons = 0, writes = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j].key() < values[minimum].key()) minimum = j;
            }
            if (minimum != i) {
                Item selected = values[minimum];
                for (int j = minimum; j > i; j--) { values[j] = values[j - 1]; writes++; }
                values[i] = selected; writes++;
            }
            passes++;
        }
        return new Stats(comparisons, 0, writes, passes);
    }

    /** Small uninstrumented template; callers supply a nonnull array. */
    public static void sortWithoutCounters(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                if (values[j] < values[minimum]) minimum = j;
            }
            exchangeIfDifferent(values, i, minimum);
        }
    }

    /** Both indices must be in range; equal indices need no array writes. */
    public static void exchangeIfDifferent(int[] values, int i, int minimum) {
        if (minimum != i) {
            int old = values[i];
            values[i] = values[minimum];
            values[minimum] = old;
        }
    }

    private static void checkItems(Item[] values) {
        Objects.requireNonNull(values, "values");
        for (Item value : values) Objects.requireNonNull(value, "item");
    }
    private static List<Integer> snapshot(int[] values) {
        List<Integer> copy = new ArrayList<>(values.length);
        for (int value : values) copy.add(value);
        return copy;
    }
    private static void exchange(int[] values, int a, int b) {
        int old = values[a]; values[a] = values[b]; values[b] = old;
    }
}
