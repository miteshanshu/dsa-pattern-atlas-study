package atlas.hashing;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Consecutive values, regardless of their positions in the source array. */
public final class ConsecutiveRuns {
    private ConsecutiveRuns() {}
    public record Measurement(int longest, int distinct, int starts, long successfulExtensions) {}

    public static int bySortingCopy(int[] input) {
        Objects.requireNonNull(input, "input");
        if (input.length == 0) return 0;
        int[] sorted = input.clone();
        Arrays.sort(sorted);
        int best = 1, length = 1;
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] == sorted[i - 1]) continue;
            length = (long) sorted[i] - sorted[i - 1] == 1 ? length + 1 : 1;
            best = Math.max(best, length);
        }
        return best;
    }

    public static int bySequenceStarts(int[] input) {
        return measure(input).longest();
    }

    public static Measurement measure(int[] input) {
        Objects.requireNonNull(input, "input");
        Set<Integer> values = new HashSet<>();
        for (int value : input) values.add(value);
        int best = 0, starts = 0;
        long extensions = 0;
        for (int value : values) {
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) continue;
            starts++;
            int cursor = value, length = 1;
            while (cursor != Integer.MAX_VALUE && values.contains(cursor + 1)) {
                cursor++;
                length++;
                extensions++;
            }
            best = Math.max(best, length);
        }
        return new Measurement(best, values.size(), starts, extensions);
    }
}
