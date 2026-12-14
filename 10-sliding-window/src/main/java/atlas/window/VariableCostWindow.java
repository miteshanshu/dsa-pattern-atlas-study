package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Nonnegative integer costs. Intervals use original half-open boundaries. */
public final class VariableCostWindow {
    private VariableCostWindow() { }

    public record Range(int start, int end, long sum) {
        public Range {
            if (start < 0 || end < start || sum < 0 || (start == end && sum != 0)) {
                throw new IllegalArgumentException("invalid range shape");
            }
        }
        public int length() { return end - start; }
    }

    /** One settled upper-budget window, after all required removals. */
    public record Step(int right, int left, long sum, int removed, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || left < 0 || left > right + 1 || sum < 0
                    || removed < 0 || removed > left || best.end() > right + 1) {
                throw new IllegalArgumentException("invalid step shape");
            }
            if (left == right + 1 && sum != 0) {
                throw new IllegalArgumentException("empty window has zero sum");
            }
        }
    }

    private static void validate(int[] costs) {
        Objects.requireNonNull(costs, "costs");
        for (int cost : costs) {
            if (cost < 0) throw new IllegalArgumentException("nonnegative costs required");
        }
    }

    private static void requireTarget(long target) {
        if (target <= 0) throw new IllegalArgumentException("positive target required");
    }

    private static Range longer(Range best, int start, int end, long sum) {
        int length = end - start;
        if (length > best.length() || (length == best.length() && start < best.start())) {
            return new Range(start, end, sum);
        }
        return best;
    }

    private static Range shorter(Range best, int start, int end, long sum) {
        int length = end - start;
        if (best == null || length < best.length()
                || (length == best.length() && start < best.start())) {
            return new Range(start, end, sum);
        }
        return best;
    }

    public static Range longestAtMost(int[] costs, long budget) {
        validate(costs);
        Range best = new Range(0, 0, 0);
        if (budget < 0) return best;
        int left = 0;
        long sum = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            while (sum > budget) sum -= costs[left++];
            best = longer(best, left, right + 1, sum);
        }
        return best;
    }

    public static Optional<Range> shortestAtLeast(int[] costs, long target) {
        validate(costs);
        requireTarget(target);
        Range best = null;
        int left = 0;
        long sum = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            while (sum >= target) {
                best = shorter(best, left, right + 1, sum);
                sum -= costs[left++];
            }
        }
        return Optional.ofNullable(best);
    }

    public static long countAtMost(int[] costs, long budget) {
        validate(costs);
        if (budget < 0) return 0;
        int left = 0;
        long sum = 0, count = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            while (sum > budget) sum -= costs[left++];
            count += right - left + 1L;
        }
        return count;
    }

    public static Range quadraticLongest(int[] costs, long budget) {
        validate(costs);
        Range best = new Range(0, 0, 0);
        for (int start = 0; start < costs.length; start++) {
            long sum = 0;
            for (int end = start; end < costs.length; end++) {
                sum += costs[end];
                if (sum <= budget) best = longer(best, start, end + 1, sum);
            }
        }
        return best;
    }

    public static Optional<Range> quadraticShortest(int[] costs, long target) {
        validate(costs);
        requireTarget(target);
        Range best = null;
        for (int start = 0; start < costs.length; start++) {
            long sum = 0;
            for (int end = start; end < costs.length; end++) {
                sum += costs[end];
                if (sum >= target) best = shorter(best, start, end + 1, sum);
            }
        }
        return Optional.ofNullable(best);
    }

    public static long quadraticCount(int[] costs, long budget) {
        validate(costs);
        long count = 0;
        for (int start = 0; start < costs.length; start++) {
            long sum = 0;
            for (int end = start; end < costs.length; end++) {
                sum += costs[end];
                if (sum <= budget) count++;
            }
        }
        return count;
    }

    /** Scans the complete array, retaining at most maxSteps settled frames. */
    public static List<Step> traceLongest(int[] costs, long budget, int maxSteps) {
        validate(costs);
        if (budget < 0) throw new IllegalArgumentException("trace needs nonnegative budget");
        if (maxSteps < 0) throw new IllegalArgumentException("negative frame limit");
        List<Step> out = new ArrayList<>();
        Range best = new Range(0, 0, 0);
        int left = 0;
        long sum = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            int before = left;
            while (sum > budget) sum -= costs[left++];
            best = longer(best, left, right + 1, sum);
            if (out.size() < maxSteps) out.add(new Step(right, left, sum, left - before, best));
        }
        return List.copyOf(out);
    }
}
