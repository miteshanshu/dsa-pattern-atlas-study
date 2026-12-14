package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalLong;

/** Complete, fixed-width windows over an unchanged int array. */
public final class FixedWindow {
    private FixedWindow() { }

    /** endExclusive is not a live index; singletons counts values occurring once. */
    public record Window(int start, int endExclusive, long sum,
                         int distinct, int singletons) { }

    private static int outputLength(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        return width > values.length ? 0 : values.length - width + 1;
    }

    /** O(n) time, O(1) working storage, plus the returned sums. */
    public static long[] sums(int[] values, int width) {
        int count = outputLength(values, width);
        long[] answer = new long[count];
        if (count == 0) return answer;
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        answer[0] = sum;
        for (int right = width; right < values.length; right++) {
            // Separate long operations avoid an int subtraction before widening.
            sum -= values[right - width];
            sum += values[right];
            answer[right - width + 1] = sum;
        }
        return answer;
    }

    /** Rebuild every sum: O((n-width+1)*width) time for fitting width. */
    public static long[] recomputedSums(int[] values, int width) {
        int count = outputLength(values, width);
        long[] answer = new long[count];
        for (int start = 0; start < count; start++) {
            long sum = 0;
            for (int offset = 0; offset < width; offset++) sum += values[start + offset];
            answer[start] = sum;
        }
        return answer;
    }

    /** Immutable snapshots, not shared references to a changing map. */
    public static List<Window> statistics(int[] values, int width) {
        int count = outputLength(values, width);
        if (count == 0) return List.of();
        Map<Integer, Integer> frequency = new HashMap<>();
        List<Window> answer = new ArrayList<>();
        long sum = 0;
        int singletons = 0;
        for (int i = 0; i < width; i++) {
            sum += values[i];
            singletons += change(frequency, values[i], 1);
        }
        answer.add(new Window(0, width, sum, frequency.size(), singletons));
        for (int right = width; right < values.length; right++) {
            int outgoing = values[right - width];
            sum -= outgoing;
            singletons += change(frequency, outgoing, -1);
            int incoming = values[right];
            sum += incoming;
            singletons += change(frequency, incoming, 1);
            // Both updates finish before any result is observed.
            answer.add(new Window(right - width + 1, right + 1, sum,
                                  frequency.size(), singletons));
        }
        return List.copyOf(answer);
    }

    /** Returns the change in the number of values with frequency exactly one. */
    private static int change(Map<Integer, Integer> frequency, int value, int delta) {
        int before = frequency.getOrDefault(value, 0);
        int after = before + delta;
        if (after == 0) frequency.remove(value);
        else frequency.put(value, after);
        return (after == 1 ? 1 : 0) - (before == 1 ? 1 : 0);
    }

    /** Independent nested-loop baseline; no frequency map or rolling state. */
    public static List<Window> recomputedStatistics(int[] values, int width) {
        int count = outputLength(values, width);
        List<Window> answer = new ArrayList<>();
        for (int start = 0; start < count; start++) {
            long sum = 0;
            int distinct = 0;
            int singletons = 0;
            for (int offset = 0; offset < width; offset++) {
                int at = start + offset;
                sum += values[at];
                boolean first = true;
                for (int earlier = start; earlier < at; earlier++) {
                    if (values[earlier] == values[at]) { first = false; break; }
                }
                if (!first) continue;
                int occurrences = 0;
                for (int other = start; other < start + width; other++) {
                    if (values[other] == values[at]) occurrences++;
                }
                distinct++;
                if (occurrences == 1) singletons++;
            }
            answer.add(new Window(start, start + width, sum, distinct, singletons));
        }
        return List.copyOf(answer);
    }

    /** Signed inputs are allowed. Absence is not confused with a zero optimum. */
    public static OptionalLong maximumDistinctSum(int[] values, int width) {
        int count = outputLength(values, width);
        if (count == 0) return OptionalLong.empty();
        Map<Integer, Integer> frequency = new HashMap<>();
        long sum = 0;
        long best = 0;
        boolean found = false;
        for (int right = 0; right < values.length; right++) {
            if (right >= width) {
                int outgoing = values[right - width];
                sum -= outgoing;
                change(frequency, outgoing, -1);
            }
            sum += values[right];
            change(frequency, values[right], 1);
            if (right >= width - 1 && frequency.size() == width) {
                if (!found || sum > best) best = sum;
                found = true;
            }
        }
        return found ? OptionalLong.of(best) : OptionalLong.empty();
    }
}
