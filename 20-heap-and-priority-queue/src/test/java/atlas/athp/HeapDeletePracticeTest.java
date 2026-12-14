package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: a heap of k that drops its smallest, and one that drops its largest. */
class HeapDeletePracticeTest {

    @Test
    void q2542AnswersTheOfficialExamples() {
        assertEquals(12, Q2542.maxScore(new int[] {1, 3, 3, 2}, new int[] {2, 1, 3, 4}, 3));
        assertEquals(30, Q2542.maxScore(new int[] {4, 2, 3, 1, 1}, new int[] {7, 5, 10, 9, 6}, 1));
    }

    @Test
    void q2542WithOneChosen() {
        assertEquals(30, Q2542.maxScore(new int[] {4, 2, 3, 1, 1}, new int[] {7, 5, 10, 9, 6}, 1));
    }

    @Test
    void q2542AgreesWithEverySubset() {
        Random random = new Random(25422542L);
        for (int round = 0; round < 80; round++) {
            int n = 1 + random.nextInt(6);
            int[] first = new int[n];
            int[] second = new int[n];
            for (int i = 0; i < n; i++) {
                first[i] = 1 + random.nextInt(9);
                second[i] = 1 + random.nextInt(9);
            }
            int k = 1 + random.nextInt(n);
            assertEquals(bestScore(first, second, k), Q2542.maxScore(first, second, k), "round " + round);
        }
    }

    private static long bestScore(int[] first, int[] second, int k) {
        long best = 0;
        for (int mask = 0; mask < (1 << first.length); mask++) {
            if (Integer.bitCount(mask) != k) {
                continue;
            }
            long sum = 0;
            int smallest = Integer.MAX_VALUE;
            for (int i = 0; i < first.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += first[i];
                    smallest = Math.min(smallest, second[i]);
                }
            }
            best = Math.max(best, sum * smallest);
        }
        return best;
    }

    @Test
    void q857AnswersTheOfficialExamples() {
        assertEquals(105.0, Q857.mincostToHireWorkers(new int[] {10, 20, 5}, new int[] {70, 50, 30}, 2), 1e-6);
        assertEquals(30.666666666666664,
                Q857.mincostToHireWorkers(new int[] {3, 1, 10, 10, 1}, new int[] {4, 8, 2, 2, 7}, 3), 1e-6);
    }

    @Test
    void q857WithOneWorkerIsTheCheapestWage() {
        assertEquals(50.0, Q857.mincostToHireWorkers(new int[] {10, 20}, new int[] {70, 50}, 1), 1e-6);
    }

    @Test
    void q857AgreesWithEveryGroup() {
        Random random = new Random(857857L);
        for (int round = 0; round < 60; round++) {
            int n = 1 + random.nextInt(5);
            int[] quality = new int[n];
            int[] wage = new int[n];
            for (int i = 0; i < n; i++) {
                quality[i] = 1 + random.nextInt(9);
                wage[i] = 1 + random.nextInt(30);
            }
            int k = 1 + random.nextInt(n);
            assertEquals(bestCost(quality, wage, k), Q857.mincostToHireWorkers(quality, wage, k), 1e-6,
                    "round " + round);
        }
    }

    private static double bestCost(int[] quality, int[] wage, int k) {
        double best = Double.MAX_VALUE;
        for (int mask = 0; mask < (1 << quality.length); mask++) {
            if (Integer.bitCount(mask) != k) {
                continue;
            }
            double rate = 0;
            long total = 0;
            for (int i = 0; i < quality.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    rate = Math.max(rate, (double) wage[i] / quality[i]);
                    total += quality[i];
                }
            }
            best = Math.min(best, total * rate);
        }
        return best;
    }
}
