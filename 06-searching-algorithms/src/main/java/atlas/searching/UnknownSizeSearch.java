package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;

/** Stable nondecreasing indexed data of hidden finite length, at most MAX_VALUE. */
public final class UnknownSizeSearch {
    private UnknownSizeSearch() { }
    /** Present for 0 <= index < length; empty thereafter, including MAX_VALUE. */
    @FunctionalInterface public interface Reader { OptionalInt read(int index); }
    public record Probe(String phase, int low, int high, int index,
                        OptionalInt value) {
        public Probe { Objects.requireNonNull(value, "value"); }
    }
    public record Trace(int insertionIndex, List<Probe> probes) {
        public Trace { probes = List.copyOf(probes); }
    }

    /** First value >= target, or the hidden length. No whole-input validation. */
    public static int lowerBound(Reader reader, int target) {
        return search(reader, target, null);
    }
    public static Trace trace(Reader reader, int target) {
        List<Probe> probes = new ArrayList<>();
        int result = search(reader, target, probes);
        return new Trace(result, probes);
    }
    public static int firstIndexOf(Reader reader, int target) {
        int index = lowerBound(reader, target);
        OptionalInt value = read(reader, index);
        return value.isPresent() && value.getAsInt() == target ? index : -1;
    }
    private static int search(Reader reader, int target, List<Probe> probes) {
        Objects.requireNonNull(reader, "reader");
        int low = 0, high = 0;
        OptionalInt value = read(reader, 0);
        record(probes, "expand", low, high, high, value);
        if (atLeast(value, target)) return 0;
        low = 1; high = 1;
        while (true) {
            value = read(reader, high);
            record(probes, "expand", low, high, high, value);
            if (atLeast(value, target)) break;
            if (high == Integer.MAX_VALUE)
                throw new IllegalArgumentException("reader exceeds index domain");
            low = high + 1;
            high = high > Integer.MAX_VALUE / 2 ? Integer.MAX_VALUE : high * 2;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            value = read(reader, mid);
            record(probes, "binary", low, high, mid, value);
            if (atLeast(value, target)) high = mid;
            else low = mid + 1;
        }
        return low;
    }
    /** O(p+1) reads, constant auxiliary space. */
    public static int linearLowerBound(Reader reader, int target) {
        Objects.requireNonNull(reader, "reader");
        for (long i = 0; i <= Integer.MAX_VALUE; i++)
            if (atLeast(read(reader, (int) i), target)) return (int) i;
        throw new IllegalArgumentException("reader exceeds index domain");
    }
    /** Defensive copy and complete order validation cost O(n) before any search. */
    public static Reader checkedArray(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] copy = values.clone();
        for (int i = 1; i < copy.length; i++)
            if (copy[i - 1] > copy[i]) throw new IllegalArgumentException("not sorted");
        return index -> {
            if (index < 0) throw new IndexOutOfBoundsException(index);
            return index < copy.length ? OptionalInt.of(copy[index]) : OptionalInt.empty();
        };
    }
    private static boolean atLeast(OptionalInt value, int target) {
        return value.isEmpty() || value.getAsInt() >= target;
    }
    private static OptionalInt read(Reader reader, int index) {
        return Objects.requireNonNull(reader.read(index), "reader result");
    }
    private static void record(List<Probe> probes, String phase, int low,
                               int high, int index, OptionalInt value) {
        if (probes != null) probes.add(new Probe(phase, low, high, index, value));
    }
}
