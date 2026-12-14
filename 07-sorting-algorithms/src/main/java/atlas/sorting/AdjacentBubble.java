package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Adjacent exchanges and repeated passes. Ascending, in-place, strict ties. */
public final class AdjacentBubble {
    private AdjacentBubble() { }
    public record Stats(long comparisons, long swaps, int passes) { }
    public record Item(int key, String label) { }
    public record Step(int pass, int bound, int index, int leftBefore,
                       int rightBefore, boolean swapped, List<Integer> after) {
        public Step { after = List.copyOf(after); }
    }
    public record Trace(Stats stats, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    public static final int TRACE_LIMIT = 64;

    /** Fixed shrinking passes, even when already sorted. O(n^2) time, O(1) space. */
    public static Stats fixed(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int bound = values.length - 1; bound > 0; bound--) {
            passes++;
            for (int j = 0; j < bound; j++) {
                comparisons++;
                if (values[j] > values[j + 1]) {
                    exchange(values, j);
                    swaps++;
                }
            }
        }
        return new Stats(comparisons, swaps, passes);
    }

    /** Last-exchange boundary includes early exit. O(n^2) worst, O(n) sorted. */
    public static Stats adaptive(int[] values) {
        Objects.requireNonNull(values, "values");
        return run(values, null);
    }

    /** Educational snapshots, not the constant-space sorter. Rejects before writes. */
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length > TRACE_LIMIT) throw new IllegalArgumentException("trace limit");
        List<Step> steps = new ArrayList<>();
        Stats stats = run(values, steps);
        return new Trace(stats, steps);
    }

    private static Stats run(int[] values, List<Step> steps) {
        long comparisons = 0, swaps = 0;
        int passes = 0, bound = values.length - 1;
        while (bound > 0) {
            passes++;
            int lastExchange = 0;
            for (int j = 0; j < bound; j++) {
                int left = values[j], right = values[j + 1];
                boolean swapped = left > right;
                comparisons++;
                if (swapped) {
                    exchange(values, j);
                    swaps++;
                    lastExchange = j;
                }
                if (steps != null) {
                    List<Integer> snapshot = new ArrayList<>(values.length);
                    for (int value : values) snapshot.add(value);
                    steps.add(new Step(passes, bound, j, left, right, swapped, snapshot));
                }
            }
            bound = lastExchange;
        }
        return new Stats(comparisons, swaps, passes);
    }

    /** Same strict exchange rule on identities. Null items rejected before mutation. */
    public static Stats stableItems(Item[] values) {
        Objects.requireNonNull(values, "values");
        for (Item value : values) Objects.requireNonNull(value, "item");
        long comparisons = 0, swaps = 0;
        int passes = 0, bound = values.length - 1;
        while (bound > 0) {
            passes++;
            int lastExchange = 0;
            for (int j = 0; j < bound; j++) {
                comparisons++;
                if (values[j].key() > values[j + 1].key()) {
                    Item value = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = value;
                    swaps++;
                    lastExchange = j;
                }
            }
            bound = lastExchange;
        }
        return new Stats(comparisons, swaps, passes);
    }

    private static void exchange(int[] values, int j) {
        int value = values[j];
        values[j] = values[j + 1];
        values[j + 1] = value;
    }
}
