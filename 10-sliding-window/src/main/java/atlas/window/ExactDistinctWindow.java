package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Counts nonempty contiguous ranges, keeping distinct values separate from copies. */
public final class ExactDistinctWindow {
    private ExactDistinctWindow() { }

    /** Exactly-k starts at this right endpoint are [leftK, leftFewer). */
    public record Step(int right, int token, int leftK, int leftFewer,
                       int contribution, long total) {
        public Step {
            if (right < 0 || leftK < 0 || leftFewer < leftK || leftFewer > right + 1
                    || contribution != leftFewer - leftK || total < contribution)
                throw new IllegalArgumentException("Invalid settled step");
        }
    }

    private record Scan(long total, List<Step> steps) { }

    private static void check(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        if (k < 0) throw new IllegalArgumentException("Negative distinct target");
    }

    /** Expected linear time with two independently repaired frequency maps. */
    public static long count(int[] values, int k) {
        check(values, k);
        return scan(values, k, 0).total;
    }

    /** The same partition identity, evaluated in two complete at-most passes. */
    public static long twoPass(int[] values, int k) {
        check(values, k);
        if (k == 0) return 0;
        return atMost(values, k) - atMost(values, k - 1);
    }

    public static long countAtMost(int[] values, int k) {
        check(values, k);
        return atMost(values, k);
    }

    /** Per-start frequency baseline; input values may include both int extremes. */
    public static long quadratic(int[] values, int k) {
        check(values, k);
        if (k == 0) return 0;
        long total = 0;
        for (int start = 0; start < values.length; start++) {
            Map<Integer,Integer> counts = new HashMap<>();
            for (int end = start; end < values.length; end++) {
                add(counts, values[end]);
                if (counts.size() > k) break;
                if (counts.size() == k) total++;
            }
        }
        return total;
    }

    /** Cap bounds retained events, not the scan. Caller must not mutate during copying. */
    public static List<Step> trace(int[] values, int k, int cap) {
        check(values, k);
        if (cap < 0) throw new IllegalArgumentException("Negative trace cap");
        return scan(values.clone(), k, cap).steps;
    }

    private static Scan scan(int[] values, int k, int cap) {
        List<Step> steps = new ArrayList<>();
        if (k == 0) {
            for (int right = 0; right < values.length; right++)
                if (steps.size() < cap)
                    steps.add(new Step(right, values[right], right + 1, right + 1, 0, 0));
            return new Scan(0, List.copyOf(steps));
        }
        Map<Integer,Integer> wide = new HashMap<>();
        Map<Integer,Integer> narrow = new HashMap<>();
        int leftK = 0, leftFewer = 0;
        long total = 0;
        for (int right = 0; right < values.length; right++) {
            add(wide, values[right]);
            add(narrow, values[right]);
            while (wide.size() > k) remove(wide, values[leftK++]);
            while (narrow.size() > k - 1) remove(narrow, values[leftFewer++]);
            int contribution = leftFewer - leftK;
            total += contribution;
            if (steps.size() < cap)
                steps.add(new Step(right, values[right], leftK, leftFewer, contribution, total));
        }
        return new Scan(total, List.copyOf(steps));
    }

    private static long atMost(int[] values, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0;
        long total = 0;
        for (int right = 0; right < values.length; right++) {
            add(counts, values[right]);
            while (counts.size() > k) remove(counts, values[left++]);
            total += right - left + 1;
        }
        return total;
    }

    private static void add(Map<Integer,Integer> counts, int value) {
        counts.put(value, counts.getOrDefault(value, 0) + 1);
    }

    private static void remove(Map<Integer,Integer> counts, int value) {
        int remaining = counts.get(value) - 1;
        if (remaining == 0) counts.remove(value);
        else counts.put(value, remaining);
    }
}
