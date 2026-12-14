package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ActivityPracticeTest {

    @Test
    void longestChainMatchesTheFirstExample() {
        assertEquals(2, Q646.findLongestChain(new int[][] {{1, 2}, {2, 3}, {3, 4}}));
    }

    @Test
    void longestChainMatchesTheSecondExample() {
        assertEquals(3, Q646.findLongestChain(new int[][] {{1, 2}, {7, 8}, {4, 5}}));
    }

    @Test
    void longestChainMatchesEverySubset() {
        Random random = new Random(646);
        for (int trial = 0; trial < 60; trial++) {
            int n = 1 + random.nextInt(6);
            int[][] pairs = new int[n][2];
            for (int i = 0; i < n; i++) {
                int left = random.nextInt(8);
                pairs[i] = new int[] {left, left + 1 + random.nextInt(3)};
            }
            assertEquals(bestChain(pairs), Q646.findLongestChain(pairs), "n=" + n);
        }
    }

    @Test
    void jobSchedulingMatchesTheFirstExample() {
        assertEquals(120, Q1235.jobScheduling(new int[] {1, 2, 3, 3}, new int[] {3, 4, 5, 6},
                new int[] {50, 10, 40, 70}));
    }

    @Test
    void jobSchedulingMatchesTheSecondExample() {
        assertEquals(150, Q1235.jobScheduling(new int[] {1, 2, 3, 4, 6}, new int[] {3, 5, 10, 6, 9},
                new int[] {20, 20, 100, 70, 60}));
    }

    @Test
    void jobSchedulingMatchesTheThirdExample() {
        assertEquals(6, Q1235.jobScheduling(new int[] {1, 1, 1}, new int[] {2, 3, 4}, new int[] {5, 6, 4}));
    }

    @Test
    void jobSchedulingMatchesEverySubset() {
        Random random = new Random(1235);
        for (int trial = 0; trial < 60; trial++) {
            int n = 1 + random.nextInt(6);
            int[] start = new int[n];
            int[] end = new int[n];
            int[] profit = new int[n];
            for (int i = 0; i < n; i++) {
                start[i] = random.nextInt(8);
                end[i] = start[i] + 1 + random.nextInt(4);
                profit[i] = 1 + random.nextInt(20);
            }
            assertEquals(bestProfit(start, end, profit), Q1235.jobScheduling(start, end, profit), "n=" + n);
        }
    }

    private static int bestChain(int[][] pairs) {
        int best = 0;
        for (int mask = 0; mask < (1 << pairs.length); mask++) {
            int[] chosen = new int[Integer.bitCount(mask)];
            int at = 0;
            for (int i = 0; i < pairs.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    chosen[at++] = i;
                }
            }
            java.util.Arrays.sort(chosen);
            boolean ok = true;
            int count = 0;
            int last = Integer.MIN_VALUE;
            for (int i = 0; i < pairs.length && ok; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                if (pairs[i][0] > last) {
                    count++;
                    last = pairs[i][1];
                }
            }
            for (int a = 0; a < chosen.length && ok; a++) {
                for (int b = a + 1; b < chosen.length && ok; b++) {
                    if (pairs[chosen[a]][1] >= pairs[chosen[b]][0] && pairs[chosen[b]][1] >= pairs[chosen[a]][0]) {
                        ok = false;
                    }
                }
            }
            if (ok) {
                best = Math.max(best, chosen.length);
            }
        }
        return best;
    }

    private static int bestProfit(int[] start, int[] end, int[] profit) {
        int best = 0;
        for (int mask = 0; mask < (1 << start.length); mask++) {
            boolean ok = true;
            int total = 0;
            for (int i = 0; i < start.length && ok; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                total += profit[i];
                for (int j = i + 1; j < start.length && ok; j++) {
                    if ((mask & (1 << j)) == 0) {
                        continue;
                    }
                    if (start[i] < end[j] && start[j] < end[i]) {
                        ok = false;
                    }
                }
            }
            if (ok) {
                best = Math.max(best, total);
            }
        }
        return best;
    }
}
