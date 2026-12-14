package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntUnaryOperator;

/** Search over a nondecreasing random-access array, without changing it. */
public final class BinarySearch {
    private BinarySearch() { }

    /** Inclusive candidate interval, sampled before the comparison. */
    public record Probe(int low, int high, int middle, int value) { }
    public record SearchTrace(int index, List<Probe> probes) {
        public SearchTrace { probes = List.copyOf(probes); }
    }

    /** Precondition: values is nondecreasing. Any matching index is valid. */
    public static int anyIndex(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        return search(values, target, null);
    }

    /** Order validation costs O(n); the search that follows costs O(log(n+1)). */
    public static int checkedIndex(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (values[i - 1] > values[i])
                throw new IllegalArgumentException("values must be nondecreasing");
        }
        return search(values, target, null);
    }

    /** Same precondition as anyIndex; observations are immutable snapshots. */
    public static SearchTrace inspect(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        List<Probe> probes = new ArrayList<>();
        int answer = search(values, target, probes);
        return new SearchTrace(answer, probes);
    }

    private static int search(int[] values, int target, List<Probe> probes) {
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = values[middle];
            if (probes != null) probes.add(new Probe(low, high, middle, value));
            if (value == target) return middle;
            if (value < target) low = middle + 1;
            else high = middle - 1;
        }
        return -1;
    }

    /** Stable oracle: -1 means guess too high; +1 too low; 0 equal. */
    public static int guessNumber(int n, IntUnaryOperator oracle) {
        Objects.requireNonNull(oracle, "oracle");
        if (n < 1) throw new IllegalArgumentException("n must be positive");
        // Long bounds also make exhaustion safe for an inconsistent oracle at MAX_VALUE.
        long low = 1, high = n;
        while (low <= high) {
            int middle = (int) (low + (high - low) / 2);
            int relation = oracle.applyAsInt(middle);
            if (relation == 0) return middle;
            if (relation == 1) low = (long) middle + 1;
            else if (relation == -1) high = (long) middle - 1;
            else throw new IllegalArgumentException("oracle must return -1, 0 or 1");
        }
        throw new IllegalArgumentException("oracle did not identify a value in 1..n");
    }
}
