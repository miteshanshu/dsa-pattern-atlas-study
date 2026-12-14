package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;

/** Window feasibility checking: binary search over a window length or an answer, with a scan that answers one yes or no question. */
public final class WindowFeasibility {
    private WindowFeasibility() { }

    /** The longest window length found, and every length that was probed, in order. */
    public record Trace(int best, List<Integer> probes) {
        public Trace {
            probes = List.copyOf(probes);
            if (best < 0) throw new IllegalArgumentException("trace shape");
        }
    }

    /**
     * The largest value in [0, n] for which feasible is true. Value 0 is taken as feasible without a call.
     * The predicate must be monotone: if it holds for v it holds for every smaller value.
     */
    public static int largestFeasible(int n, IntPredicate feasible) {
        Objects.requireNonNull(feasible, "feasible");
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        int lo = 0, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (feasible.test(mid)) lo = mid; else hi = mid - 1;
        }
        return lo;
    }

    private static long[] prefix(long[] cost) {
        long[] pre = new long[cost.length + 1];
        for (int i = 0; i < cost.length; i++) {
            if (cost[i] < 0) throw new IllegalArgumentException("costs must not be negative");
            pre[i + 1] = Math.addExact(pre[i], cost[i]);
        }
        return pre;
    }

    /** True when some window of exactly len costs at most budget. One scan over the prefix sums. */
    static boolean someWindowFits(long[] pre, int len, long budget) {
        for (int start = 0; start + len < pre.length; start++) {
            if (pre[start + len] - pre[start] <= budget) return true;
        }
        return false;
    }

    /** Longest window with total cost at most budget, found by binary search on the length, with the probes recorded. */
    public static Trace trace(long[] cost, long budget) {
        Objects.requireNonNull(cost, "cost");
        if (budget < 0) throw new IllegalArgumentException("budget must not be negative");
        long[] pre = prefix(cost);
        List<Integer> probes = new ArrayList<>();
        int best = largestFeasible(cost.length, len -> {
            probes.add(len);
            return someWindowFits(pre, len, budget);
        });
        return new Trace(best, probes);
    }

    public static int longestWithinBudget(long[] cost, long budget) {
        return trace(cost, budget).best();
    }

    /** The same answer with one pass of two moving edges, for comparison. */
    public static int longestWithinBudgetTwoPointers(long[] cost, long budget) {
        Objects.requireNonNull(cost, "cost");
        if (budget < 0) throw new IllegalArgumentException("budget must not be negative");
        prefix(cost);
        int best = 0, left = 0;
        long sum = 0;
        for (int right = 0; right < cost.length; right++) {
            sum += cost[right];
            while (sum > budget) sum -= cost[left++];
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
