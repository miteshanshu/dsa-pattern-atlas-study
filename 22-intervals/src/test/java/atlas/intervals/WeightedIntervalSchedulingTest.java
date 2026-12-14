package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the row's own class against hand cases and against trying every subset. */
class WeightedIntervalSchedulingTest {

    @Test
    void sortsByEndAndKeepsWeights() {
        int[][] sorted = WeightedIntervalScheduling.sortByEnd(new int[][] {{2, 5, 20}, {1, 3, 50}, {6, 7, 60}});
        assertEquals(3, sorted.length);
        assertEquals(3, sorted[0][1]);
        assertEquals(5, sorted[1][1]);
        assertEquals(7, sorted[2][1]);
        assertEquals(50, sorted[0][2]);
        int[][] unit = WeightedIntervalScheduling.sortByEnd(new int[][] {{1, 2}});
        assertEquals(1, unit[0][2]);
    }

    @Test
    void lastCompatibleFindsTheRightmostIntervalThatFits() {
        int[][] sorted = WeightedIntervalScheduling.sortByEnd(
                new int[][] {{1, 3, 50}, {2, 5, 20}, {4, 6, 70}, {6, 7, 60}});
        assertEquals(-1, WeightedIntervalScheduling.lastCompatible(sorted, 0));
        assertEquals(-1, WeightedIntervalScheduling.lastCompatible(sorted, 1));
        assertEquals(0, WeightedIntervalScheduling.lastCompatible(sorted, 2));
        assertEquals(2, WeightedIntervalScheduling.lastCompatible(sorted, 3));
    }

    @Test
    void bestProfitTakesTheWeightedSet() {
        assertEquals(180, WeightedIntervalScheduling.bestProfit(new int[][] {{1, 3, 50}, {2, 5, 20}, {4, 6, 70}, {6, 7, 60}}));
        assertEquals(10, WeightedIntervalScheduling.bestProfit(new int[][] {{1, 5, 10}}));
        assertEquals(90, WeightedIntervalScheduling.bestProfit(new int[][] {{1, 3, 40}, {3, 5, 50}}));
        assertEquals(110, WeightedIntervalScheduling.bestProfit(new int[][] {{1, 10, 100}, {2, 3, 50}, {4, 5, 60}}));
        assertEquals(0, WeightedIntervalScheduling.bestProfit(new int[][] {}));
    }

    @Test
    void bestCountIgnoresWeights() {
        assertEquals(3, WeightedIntervalScheduling.bestCount(new int[][] {{1, 3, 50}, {2, 5, 20}, {4, 6, 70}, {6, 7, 60}}));
        assertEquals(2, WeightedIntervalScheduling.bestCount(new int[][] {{1, 10, 100}, {2, 3, 50}, {4, 5, 60}}));
        assertEquals(0, WeightedIntervalScheduling.bestCount(new int[][] {}));
    }

    @Test
    void bestProfitMatchesTryingEverySubsetOnTwoHundredRandomJobSets() {
        Random random = new Random(2213);
        for (int trial = 0; trial < 200; trial++) {
            int n = random.nextInt(9);
            int[][] jobs = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = random.nextInt(10);
                int end = start + 1 + random.nextInt(4);
                jobs[i] = new int[] {start, end, 1 + random.nextInt(9)};
            }
            int best = 0;
            for (int mask = 0; mask < (1 << n); mask++) {
                boolean fits = true;
                int profit = 0;
                int previousEnd = -1;
                int[] order = new int[n];
                int count = 0;
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        order[count++] = i;
                    }
                }
                for (int a = 0; a < count; a++) {
                    for (int b = a + 1; b < count; b++) {
                        if (jobs[order[a]][0] > jobs[order[b]][0]) {
                            int swap = order[a];
                            order[a] = order[b];
                            order[b] = swap;
                        }
                    }
                }
                for (int a = 0; a < count; a++) {
                    int[] job = jobs[order[a]];
                    if (job[0] < previousEnd) {
                        fits = false;
                        break;
                    }
                    profit += job[2];
                    previousEnd = job[1];
                }
                if (fits) {
                    best = Math.max(best, profit);
                }
            }
            assertEquals(best, WeightedIntervalScheduling.bestProfit(jobs), "trial " + trial);
        }
    }

    @Test
    void bestCountNeverExceedsTheNumberOfIntervals() {
        int[][] intervals = {{1, 3}, {2, 4}, {3, 5}, {7, 9}};
        int count = WeightedIntervalScheduling.bestCount(intervals);
        assertTrue(count >= 2 && count <= intervals.length);
        assertEquals(3, count);
    }
}
