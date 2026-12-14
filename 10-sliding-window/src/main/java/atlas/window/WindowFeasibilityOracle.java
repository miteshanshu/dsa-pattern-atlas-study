package atlas.window;

import java.util.Objects;

/** Reference answer: try every window. Quadratic, used only to check the faster classes. */
public final class WindowFeasibilityOracle {
    private WindowFeasibilityOracle() { }

    public static int longestWithinBudget(long[] cost, long budget) {
        Objects.requireNonNull(cost, "cost");
        int best = 0;
        for (int start = 0; start < cost.length; start++) {
            long sum = 0;
            for (int end = start; end < cost.length; end++) {
                sum += cost[end];
                if (sum <= budget) best = Math.max(best, end - start + 1);
            }
        }
        return best;
    }
}
