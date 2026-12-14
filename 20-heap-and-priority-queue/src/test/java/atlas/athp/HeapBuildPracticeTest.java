package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: barcodes that may not touch, and intervals that may not share. */
class HeapBuildPracticeTest {

    @Test
    void q1054AnswersTheOfficialExamples() {
        assertTrue(valid(new int[] {1, 1, 1, 2, 2, 2}, Q1054.rearrangeBarcodes(new int[] {1, 1, 1, 2, 2, 2})));
        assertTrue(valid(new int[] {1, 1, 1, 1, 2, 2, 3, 3},
                Q1054.rearrangeBarcodes(new int[] {1, 1, 1, 1, 2, 2, 3, 3})));
    }

    @Test
    void q1054OnASingleValue() {
        assertEquals(1, Q1054.rearrangeBarcodes(new int[] {1}).length);
    }

    @Test
    void q1054NeverPutsTwoEqualNeighbours() {
        Random random = new Random(10541054L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(10);
            int[] codes = new int[size];
            for (int i = 0; i < size; i++) {
                codes[i] = 1 + random.nextInt(3);
            }
            int most = 0;
            for (int code = 1; code <= 3; code++) {
                int here = 0;
                for (int value : codes) {
                    if (value == code) {
                        here++;
                    }
                }
                most = Math.max(most, here);
            }
            if (most > (codes.length + 1) / 2) {
                continue;
            }
            assertTrue(valid(codes, Q1054.rearrangeBarcodes(codes)), "round " + round);
        }
    }

    private static boolean valid(int[] original, int[] rearranged) {
        if (original.length != rearranged.length) {
            return false;
        }
        int[] left = original.clone();
        int[] right = rearranged.clone();
        Arrays.sort(left);
        Arrays.sort(right);
        if (!Arrays.equals(left, right)) {
            return false;
        }
        for (int i = 1; i < rearranged.length; i++) {
            if (rearranged[i] == rearranged[i - 1]) {
                return false;
            }
        }
        return true;
    }

    @Test
    void q2406AnswersTheOfficialExamples() {
        assertEquals(3, Q2406.minGroups(new int[][] {{5, 10}, {6, 8}, {1, 5}, {2, 3}, {1, 10}}));
        assertEquals(1, Q2406.minGroups(new int[][] {{1, 3}, {5, 6}, {8, 10}, {11, 13}}));
    }

    @Test
    void q2406OnOneInterval() {
        assertEquals(1, Q2406.minGroups(new int[][] {{1, 2}}));
    }

    @Test
    void q2406ReusesAGroupThatEndsBeforeTheNextStarts() {
        assertEquals(2, Q2406.minGroups(new int[][] {{1, 2}, {2, 3}}));
        assertEquals(2, Q2406.minGroups(new int[][] {{1, 2}, {1, 2}}));
        assertEquals(1, Q2406.minGroups(new int[][] {{1, 2}, {3, 4}}));
    }

    @Test
    void q2406AgreesWithTheBusiestPoint() {
        Random random = new Random(24062406L);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(6);
            int[][] intervals = new int[n][2];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(9);
                intervals[i][0] = start;
                intervals[i][1] = start + random.nextInt(4);
            }
            assertEquals(busiest(intervals), Q2406.minGroups(intervals), "round " + round);
        }
    }

    private static int busiest(int[][] intervals) {
        int best = 0;
        for (int point = 0; point <= 14; point++) {
            int here = 0;
            for (int[] interval : intervals) {
                if (interval[0] <= point && point <= interval[1]) {
                    here++;
                }
            }
            best = Math.max(best, here);
        }
        return best;
    }
}
