package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class WindowFeasibilityTest {
    private static final long[] SAMPLE = {2, 1, 3, 1, 1, 2, 4};

    @Test void workedSampleMatchesTheNote() {
        WindowFeasibility.Trace t = WindowFeasibility.trace(SAMPLE, 5);
        assertEquals(3, t.best());
        assertEquals(List.of(4, 2, 3), t.probes());
        assertEquals(3, WindowFeasibility.longestWithinBudgetTwoPointers(SAMPLE, 5));
        assertEquals(3, WindowFeasibilityOracle.longestWithinBudget(SAMPLE, 5));
    }

    @Test void largestFeasibleFindsTheEdgeAndProbesLogarithmically() {
        for (int n = 0; n <= 60; n++) {
            int maxProbes = 32 - Integer.numberOfLeadingZeros(n);
            for (int edge = 0; edge <= n; edge++) {
                final int e = edge;
                int[] calls = {0};
                assertEquals(e, WindowFeasibility.largestFeasible(n, v -> { calls[0]++; return v <= e; }));
                assertTrue(calls[0] <= maxProbes, n + " " + e + " " + calls[0]);
            }
        }
    }

    @Test void emptyArrayAndZeroBudget() {
        assertEquals(0, WindowFeasibility.longestWithinBudget(new long[0], 7));
        assertEquals(2, WindowFeasibility.longestWithinBudget(new long[] {0, 0, 5, 0}, 0));
        assertEquals(0, WindowFeasibility.longestWithinBudget(new long[] {5, 6}, 4));
        assertEquals(2, WindowFeasibility.longestWithinBudget(new long[] {5, 6}, 11));
    }

    @Test void randomAgainstOracleWithZerosAndTies() {
        Random r = new Random(1020);
        for (int round = 0; round < 3000; round++) {
            int n = r.nextInt(19);
            int span = new int[] {1, 2, 5, 40}[r.nextInt(4)];
            long[] cost = new long[n];
            for (int i = 0; i < n; i++) cost[i] = r.nextInt(span);
            long budget = r.nextInt(span * 4);
            int want = WindowFeasibilityOracle.longestWithinBudget(cost, budget);
            assertEquals(want, WindowFeasibility.longestWithinBudget(cost, budget));
            assertEquals(want, WindowFeasibility.longestWithinBudgetTwoPointers(cost, budget));
        }
    }

    @Test void lengthFeasibilityIsMonotone() {
        Random r = new Random(77);
        for (int round = 0; round < 500; round++) {
            int n = 1 + r.nextInt(15);
            long[] cost = new long[n];
            long[] pre = new long[n + 1];
            for (int i = 0; i < n; i++) { cost[i] = r.nextInt(6); pre[i + 1] = pre[i] + cost[i]; }
            long budget = r.nextInt(20);
            boolean seenNo = false;
            for (int len = 0; len <= n; len++) {
                boolean fits = WindowFeasibility.someWindowFits(pre, len, budget);
                if (!fits) seenNo = true;
                else assertFalse(seenNo, "a longer length fit after a shorter one failed");
            }
        }
    }

    @Test void largeCostsStayInLongAndProbesStayFew() {
        long[] cost = new long[100_000];
        java.util.Arrays.fill(cost, 1_000_000_000_000L);
        WindowFeasibility.Trace t = WindowFeasibility.trace(cost, 50_000L * 1_000_000_000_000L);
        assertEquals(50_000, t.best());
        assertTrue(t.probes().size() <= 17, "at most 17 probes for 100000 lengths");
    }

    @Test void rejectsBadInput() {
        assertThrows(NullPointerException.class, () -> WindowFeasibility.longestWithinBudget(null, 1));
        assertThrows(NullPointerException.class, () -> WindowFeasibility.largestFeasible(3, null));
        assertThrows(IllegalArgumentException.class, () -> WindowFeasibility.longestWithinBudget(SAMPLE, -1));
        assertThrows(IllegalArgumentException.class, () -> WindowFeasibility.longestWithinBudget(new long[] {1, -2}, 5));
        assertThrows(IllegalArgumentException.class, () -> WindowFeasibility.largestFeasible(-1, v -> true));
        assertThrows(ArithmeticException.class, () -> WindowFeasibility.longestWithinBudget(new long[] {Long.MAX_VALUE, 1}, 5));
    }
}
