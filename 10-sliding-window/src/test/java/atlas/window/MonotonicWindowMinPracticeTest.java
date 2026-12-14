package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MonotonicWindowMinPracticeTest {
    private static long continuousBrute(int[] a) {
        long count = 0;
        for (int i = 0; i < a.length; i++) {
            int lo = a[i], hi = a[i];
            for (int j = i; j < a.length; j++) {
                lo = Math.min(lo, a[j]); hi = Math.max(hi, a[j]);
                if ((long) hi - lo <= 2) count++; else break;
            }
        }
        return count;
    }

    private static int robotsBrute(int[] c, int[] r, long budget) {
        int best = 0;
        for (int i = 0; i < c.length; i++) {
            long sum = 0; int hi = 0;
            for (int j = i; j < c.length; j++) {
                sum += r[j]; hi = Math.max(hi, c[j]);
                if (hi + (long) (j - i + 1) * sum <= budget) best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }

    private static long equationBrute(int[][] p, int k) {
        long best = Long.MIN_VALUE;
        for (int i = 0; i < p.length; i++)
            for (int j = i + 1; j < p.length && p[j][0] - p[i][0] <= k; j++)
                best = Math.max(best, (long) p[i][1] + p[j][1] + p[j][0] - p[i][0]);
        return best;
    }

    @Test void officialExamples() {
        assertEquals(8, new ContinuousSubarraysWindow().continuousSubarrays(new int[] {5, 4, 2, 4}));
        assertEquals(6, new ContinuousSubarraysWindow().continuousSubarrays(new int[] {1, 2, 3}));
        assertEquals(3, new RobotBudgetWindow().maximumRobots(new int[] {3, 6, 1, 3, 4}, new int[] {2, 1, 3, 4, 5}, 25));
        assertEquals(0, new RobotBudgetWindow().maximumRobots(new int[] {11, 12, 19}, new int[] {10, 8, 7}, 19));
        assertEquals(4, new PointEquationWindow().findMaxValueOfEquation(new int[][] {{1, 3}, {2, 0}, {5, 10}, {6, -10}}, 1));
        assertEquals(3, new PointEquationWindow().findMaxValueOfEquation(new int[][] {{0, 0}, {3, 0}, {9, 2}}, 3));
    }

    @Test void randomAgainstBruteForce() {
        Random random = new Random(2762);
        for (int test = 0; test < 4000; test++) {
            int n = random.nextInt(30) + 2;
            int[] a = new int[n], c = new int[n], r = new int[n];
            int[][] p = new int[n][2];
            int x = random.nextInt(5);
            for (int i = 0; i < n; i++) {
                a[i] = random.nextInt(8) + 1; c[i] = random.nextInt(12) + 1; r[i] = random.nextInt(6) + 1;
                x += random.nextInt(4) + 1; p[i][0] = x; p[i][1] = random.nextInt(21) - 10;
            }
            assertEquals(continuousBrute(a), new ContinuousSubarraysWindow().continuousSubarrays(a));
            long budget = random.nextInt(120) + 1;
            assertEquals(robotsBrute(c, r, budget), new RobotBudgetWindow().maximumRobots(c, r, budget));
            int k = random.nextInt(12);
            long expected = equationBrute(p, k);
            if (expected != Long.MIN_VALUE) assertEquals(expected, new PointEquationWindow().findMaxValueOfEquation(p, k));
        }
    }

    @Test void extremeValuesDoNotOverflow() {
        int[] big = new int[1000];
        java.util.Arrays.fill(big, 1_000_000_000);
        assertEquals(500500L, new ContinuousSubarraysWindow().continuousSubarrays(big));
        int[] c = new int[50000], r = new int[50000];
        java.util.Arrays.fill(c, 100000); java.util.Arrays.fill(r, 100000);
        assertEquals(50000, new RobotBudgetWindow().maximumRobots(c, r, 1_000_000_000_000_000L));
        assertEquals(400_000_000, new PointEquationWindow().findMaxValueOfEquation(new int[][] {{-100000000, 100000000}, {100000000, 100000000}}, 200000000));
    }
}
