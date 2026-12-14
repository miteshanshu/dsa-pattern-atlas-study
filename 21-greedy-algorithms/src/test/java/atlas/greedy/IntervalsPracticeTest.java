package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalsPracticeTest {

    @Test
    void thePracticeReadingsMatchTheOfficialExamples() {
        assertEquals(1, Q435.eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 3}}));
        assertEquals(2, Q435.eraseOverlapIntervals(new int[][] {{1, 2}, {1, 2}, {1, 2}}));
        assertEquals(0, Q435.eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}}));
        assertEquals(2, Q452.findMinArrowShots(new int[][] {{10, 16}, {2, 8}, {1, 6}, {7, 12}}));
        assertEquals(4, Q452.findMinArrowShots(new int[][] {{1, 2}, {3, 4}, {5, 6}, {7, 8}}));
        assertEquals(2, Q452.findMinArrowShots(new int[][] {{1, 2}, {2, 3}, {3, 4}, {4, 5}}));
    }

    @Test
    void theRemovalCountMatchesTheSearchOnRandomLists() {
        Random random = new Random(2107);
        for (int trial = 0; trial < 300; trial++) {
            int[][] intervals = randomIntervals(random, 1 + random.nextInt(8), 12);
            assertEquals(intervals.length - Intervals.bruteKeep(intervals),
                    Q435.eraseOverlapIntervals(intervals));
        }
    }

    @Test
    void theArrowCountMatchesTheSearchOnRandomLists() {
        Random random = new Random(2108);
        for (int trial = 0; trial < 200; trial++) {
            int[][] intervals = randomIntervals(random, 1 + random.nextInt(6), 9);
            assertEquals(Intervals.brutePoints(intervals), Q452.findMinArrowShots(intervals));
        }
    }

    @Test
    void aWideCoordinateStillCountsOneArrow() {
        assertEquals(1, Q452.findMinArrowShots(
                new int[][] {{-2147483648, 2147483647}, {-2147483648, 2147483647}}));
        assertEquals(0, Q452.findMinArrowShots(new int[][] {}));
        assertEquals(0, Q435.eraseOverlapIntervals(new int[][] {}));
    }

    private static int[][] randomIntervals(Random random, int n, int bound) {
        int[][] intervals = new int[n][2];
        for (int i = 0; i < n; i++) {
            int start = random.nextInt(bound);
            intervals[i][0] = start;
            intervals[i][1] = start + 1 + random.nextInt(bound);
        }
        return intervals;
    }
}
