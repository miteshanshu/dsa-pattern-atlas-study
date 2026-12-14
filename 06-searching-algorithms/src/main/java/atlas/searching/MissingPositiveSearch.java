package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Selection among missing positives, not among stored values. */
public final class MissingPositiveSearch {
    private MissingPositiveSearch() { }
    public record Probe(int low, int high, int middle, int value,
                        long missingBefore, boolean enough) { }
    public record Trace(long answer, int insertionIndex, List<Probe> probes) {
        public Trace { probes = List.copyOf(probes); }
    }
    /** Owns a validated copy; later caller edits do not affect queries. */
    public static final class Snapshot {
        private final int[] values;
        private Snapshot(int[] source) {
            values = Objects.requireNonNull(source, "values").clone();
            validate(values);
        }
        public int size() { return values.length; }
        public long kth(int k) { return kthAssumingStrictPositive(values, k); }
        public long linear(int k) { return linearAssumingStrictPositive(values, k); }
        public Trace trace(int k) { return traceAssumingStrictPositive(values, k); }
    }
    /** O(n) validation and copy time, O(n) owned storage. Empty input is valid. */
    public static Snapshot snapshot(int[] values) { return new Snapshot(values); }

    /** O(log(n+1)) query, O(1) state. Caller promises stable strictly increasing positives. */
    public static long kthAssumingStrictPositive(int[] values, int k) {
        return search(values, k, null).answer();
    }
    /** O(log(n+1)) query and retained output; same trusted input precondition. */
    public static Trace traceAssumingStrictPositive(int[] values, int k) {
        List<Probe> probes = new ArrayList<>();
        return search(values, k, probes);
    }
    private static Trace search(int[] values, int k, List<Probe> probes) {
        requireQuery(values, k);
        int low = 0, high = values.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            int value = values[middle];
            long missing = (long) value - middle - 1;
            boolean enough = missing >= k;
            if (probes != null)
                probes.add(new Probe(low, high, middle, value, missing, enough));
            if (enough) high = middle;
            else low = middle + 1;
        }
        return new Trace((long) k + low, low, probes == null ? List.of() : probes);
    }
    /** O(n) gap-skipping baseline, O(1) state, independent of the numeric size of k. */
    public static long linearAssumingStrictPositive(int[] values, int k) {
        requireQuery(values, k);
        long remaining = k, previous = 0;
        for (int value : values) {
            long gap = (long) value - previous - 1;
            if (remaining <= gap) return previous + remaining;
            remaining -= gap;
            previous = value;
        }
        return previous + remaining;
    }
    private static void requireQuery(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        if (k <= 0) throw new IllegalArgumentException("positive rank required");
    }
    private static void validate(int[] values) {
        int previous = 0;
        for (int value : values) {
            if (value <= previous)
                throw new IllegalArgumentException("strictly increasing positive values required");
            previous = value;
        }
    }
}
