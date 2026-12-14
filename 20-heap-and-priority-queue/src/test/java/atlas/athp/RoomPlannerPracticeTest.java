package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RoomPlannerPracticeTest {

    @Test
    void minIntervalMatchesTheFirstExample() {
        int[][] intervals = {{1, 4}, {2, 4}, {3, 6}, {4, 4}};
        assertArrayEquals(new int[] {3, 3, 1, 4}, Q1851.minInterval(intervals, new int[] {2, 3, 4, 5}));
    }

    @Test
    void minIntervalMatchesTheSecondExample() {
        int[][] intervals = {{2, 3}, {2, 5}, {1, 8}, {20, 25}};
        assertArrayEquals(new int[] {2, -1, 4, 6}, Q1851.minInterval(intervals, new int[] {2, 19, 5, 22}));
    }

    @Test
    void minIntervalAnswersQueriesOutOfOrder() {
        int[][] intervals = {{1, 10}, {4, 5}};
        assertArrayEquals(new int[] {10, 2}, Q1851.minInterval(intervals, new int[] {7, 5}));
    }

    @Test
    void minIntervalMatchesASearchOverEveryInterval() {
        Random random = new Random(1851);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(6);
            int[][] intervals = new int[n][2];
            for (int i = 0; i < n; i++) {
                int left = random.nextInt(12);
                intervals[i] = new int[] {left, left + random.nextInt(5)};
            }
            int q = 1 + random.nextInt(5);
            int[] queries = new int[q];
            for (int i = 0; i < q; i++) {
                queries[i] = random.nextInt(16);
            }
            assertArrayEquals(smallestCovering(intervals, queries), Q1851.minInterval(intervals, queries),
                    Arrays.deepToString(intervals) + " " + Arrays.toString(queries));
        }
    }

    @Test
    void carPoolingRefusesTheFirstExample() {
        int[][] trips = {{2, 1, 5}, {3, 3, 7}};
        assertFalse(Q1094.carPooling(trips, 4));
    }

    @Test
    void carPoolingAllowsTheSecondExample() {
        int[][] trips = {{2, 1, 5}, {3, 3, 7}};
        assertTrue(Q1094.carPooling(trips, 5));
    }

    @Test
    void carPoolingMatchesAPlainRideOverTheRoute() {
        Random random = new Random(1094);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(5);
            int[][] trips = new int[n][3];
            for (int i = 0; i < n; i++) {
                int from = random.nextInt(8);
                trips[i] = new int[] {1 + random.nextInt(3), from, from + 1 + random.nextInt(4)};
            }
            int capacity = 1 + random.nextInt(6);
            assertEquals(plainRide(trips, capacity), Q1094.carPooling(trips, capacity),
                    Arrays.deepToString(trips) + " capacity " + capacity);
        }
    }

    private static int[] smallestCovering(int[][] intervals, int[] queries) {
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int best = Integer.MAX_VALUE;
            for (int[] interval : intervals) {
                if (interval[0] <= queries[i] && queries[i] <= interval[1]) {
                    best = Math.min(best, interval[1] - interval[0] + 1);
                }
            }
            answer[i] = best == Integer.MAX_VALUE ? -1 : best;
        }
        return answer;
    }

    private static boolean plainRide(int[][] trips, int capacity) {
        int low = Integer.MAX_VALUE;
        int high = 0;
        for (int[] trip : trips) {
            low = Math.min(low, trip[1]);
            high = Math.max(high, trip[2]);
        }
        for (int place = low; place < high; place++) {
            int load = 0;
            for (int[] trip : trips) {
                if (trip[1] <= place && place < trip[2]) {
                    load += trip[0];
                }
            }
            if (load > capacity) {
                return false;
            }
        }
        return true;
    }
}
