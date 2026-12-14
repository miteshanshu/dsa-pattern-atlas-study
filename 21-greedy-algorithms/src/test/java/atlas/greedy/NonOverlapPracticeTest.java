package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class NonOverlapPracticeTest {

    @Test
    void coveredOfficialFirst() {
        int[][] intervals = {{1, 4}, {3, 6}, {2, 8}};
        assertEquals(2, Q1288.removeCoveredIntervals(intervals));
        assertEquals(2, Q1288.brute(intervals));
    }

    @Test
    void coveredOfficialSecond() {
        int[][] intervals = {{1, 4}, {2, 3}};
        assertEquals(1, Q1288.removeCoveredIntervals(intervals));
        assertEquals(1, Q1288.brute(intervals));
    }

    @Test
    void coveredSingle() {
        assertEquals(1, Q1288.removeCoveredIntervals(new int[][] {{1, 2}}));
        assertEquals(1, Q1288.brute(new int[][] {{1, 2}}));
    }

    @Test
    void coveredDuplicates() {
        int[][] intervals = {{1, 4}, {1, 4}};
        assertEquals(1, Q1288.removeCoveredIntervals(intervals));
        assertEquals(1, Q1288.brute(intervals));
    }

    @Test
    void coveredChain() {
        int[][] intervals = {{1, 10}, {2, 9}, {3, 8}, {4, 7}};
        assertEquals(1, Q1288.removeCoveredIntervals(intervals));
        assertEquals(1, Q1288.brute(intervals));
    }

    @Test
    void coveredAgreesWithTheSearch() {
        Random random = new Random(2119);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(7) + 1;
            int[][] intervals = new int[size][2];
            for (int i = 0; i < size; i++) {
                int start = random.nextInt(15);
                intervals[i][0] = start;
                intervals[i][1] = start + random.nextInt(8) + 1;
            }
            assertEquals(Q1288.brute(intervals), Q1288.removeCoveredIntervals(intervals));
        }
    }

    @Test
    void pointsOfficialFirst() {
        int[][] intervals = {{1, 3}, {3, 7}, {8, 9}};
        assertEquals(5, Q757.intersectionSizeTwo(intervals));
        assertEquals(5, Q757.brute(intervals));
    }

    @Test
    void pointsOfficialSecond() {
        int[][] intervals = {{1, 3}, {1, 4}, {2, 5}, {3, 5}};
        assertEquals(3, Q757.intersectionSizeTwo(intervals));
        assertEquals(3, Q757.brute(intervals));
    }

    @Test
    void pointsSingleWideInterval() {
        int[][] intervals = {{1, 5}};
        assertEquals(2, Q757.intersectionSizeTwo(intervals));
        assertEquals(2, Q757.brute(intervals));
    }

    @Test
    void pointsSharedInterval() {
        int[][] intervals = {{1, 4}, {2, 5}};
        assertEquals(2, Q757.intersectionSizeTwo(intervals));
        assertEquals(2, Q757.brute(intervals));
    }

    @Test
    void pointsAgreesWithTheSearch() {
        Random random = new Random(2120);
        for (int trial = 0; trial < 150; trial++) {
            int size = random.nextInt(3) + 1;
            int[][] intervals = new int[size][2];
            for (int i = 0; i < size; i++) {
                int start = random.nextInt(8);
                intervals[i][0] = start;
                intervals[i][1] = start + random.nextInt(4) + 1;
            }
            assertEquals(Q757.brute(intervals), Q757.intersectionSizeTwo(intervals));
        }
    }
}
