package atlas.window;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class WindowFeasibilityDemo {
    public static void main(String[] args) {
        long[] cost = {2, 1, 3, 1, 1, 2, 4};
        long budget = 5;
        WindowFeasibility.Trace t = WindowFeasibility.trace(cost, budget);
        System.out.println("cost=" + Arrays.toString(cost) + " budget=" + budget);
        System.out.println("best=" + t.best() + " probes=" + t.probes());
        System.out.println("twoPointers=" + WindowFeasibility.longestWithinBudgetTwoPointers(cost, budget));
        System.out.println("oracle=" + WindowFeasibilityOracle.longestWithinBudget(cost, budget));
    }
}
