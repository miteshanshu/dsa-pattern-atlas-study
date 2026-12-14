package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the two practice problems against their official examples and against a second reading. */
class StabbingPointsPracticeTest {

    @Test
    void poisonedDurationAnswersItsExamples() {
        assertEquals(4, Q495.findPoisonedDuration(new int[] {1, 4}, 2));
        assertEquals(3, Q495.findPoisonedDuration(new int[] {1, 2}, 2));
        assertEquals(9, Q495.findPoisonedDuration(new int[] {1, 2, 3, 4, 5}, 5));
        assertEquals(0, Q495.findPoisonedDuration(new int[] {}, 3));
        assertEquals(2, Q495.findPoisonedDuration(new int[] {7}, 2));
    }

    @Test
    void poisonedDurationAgreesWithMarkingEverySecond() {
        Random random = new Random(2221L);
        for (int trial = 0; trial < 200; trial++) {
            int count = 1 + random.nextInt(5);
            int[] times = new int[count];
            int at = 0;
            for (int i = 0; i < count; i++) {
                at += 1 + random.nextInt(3);
                times[i] = at;
            }
            int duration = 1 + random.nextInt(4);
            assertEquals(bySeconds(times, duration), Q495.findPoisonedDuration(times, duration), Arrays.toString(times) + " " + duration);
        }
    }

    @Test
    void rectanglesAnswerItsExamples() {
        assertEquals(2, Q3111.minRectanglesToCoverPoints(new int[][] {{2, 1}, {1, 0}, {1, 4}, {1, 8}, {3, 5}, {4, 6}}, 1));
        assertEquals(3, Q3111.minRectanglesToCoverPoints(new int[][] {{0, 0}, {1, 1}, {2, 2}, {3, 3}, {4, 4}, {5, 5}, {6, 6}}, 2));
        assertEquals(2, Q3111.minRectanglesToCoverPoints(new int[][] {{2, 3}, {1, 2}}, 0));
        assertEquals(1, Q3111.minRectanglesToCoverPoints(new int[][] {{1, 5}}, 0));
        assertEquals(2, Q3111.minRectanglesToCoverPoints(new int[][] {{1, 1}, {3, 1}}, 1));
    }

    @Test
    void rectanglesAgreeWithASearchOverTheLeftEdges() {
        Random random = new Random(2222L);
        for (int trial = 0; trial < 200; trial++) {
            int count = 1 + random.nextInt(6);
            int[][] points = new int[count][];
            for (int i = 0; i < count; i++) {
                points[i] = new int[] {random.nextInt(10), random.nextInt(10)};
            }
            int w = random.nextInt(4);
            assertEquals(byLeftEdges(points, w), Q3111.minRectanglesToCoverPoints(points, w), Arrays.deepToString(points) + " " + w);
        }
    }

    @Test
    void thePracticesCarryTheRowsTwoBoundaries() {
        assertEquals(4, Q495.findPoisonedDuration(new int[] {1, 3}, 2));
        assertEquals(2, Q3111.minRectanglesToCoverPoints(new int[][] {{1, 1}, {2, 1}, {3, 1}}, 1));
        assertEquals(1, StabbingPoints.minPoints(new int[][] {{1, 2}, {2, 3}}));
    }

    private static int bySeconds(int[] times, int duration) {
        int last = times[times.length - 1] + duration;
        boolean[] covered = new boolean[last + 1];
        for (int time : times) {
            for (int second = time; second < time + duration; second++) {
                covered[second] = true;
            }
        }
        int total = 0;
        for (boolean second : covered) {
            if (second) {
                total++;
            }
        }
        return total;
    }

    private static int byLeftEdges(int[][] points, int w) {
        int[] xs = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            xs[i] = points[i][0];
        }
        java.util.TreeSet<Integer> set = new java.util.TreeSet<>();
        for (int x : xs) {
            set.add(x - w);
        }
        int[] lefts = new int[set.size()];
        int at = 0;
        for (int left : set) {
            lefts[at++] = left;
        }
        for (int size = 1; size <= xs.length; size++) {
            if (coversWith(xs, lefts, w, size, 0, new int[size], 0)) {
                return size;
            }
        }
        return xs.length;
    }

    private static boolean coversWith(int[] xs, int[] lefts, int w, int size, int from, int[] chosen, int filled) {
        if (filled == size) {
            for (int x : xs) {
                boolean hit = false;
                for (int left : chosen) {
                    if (x >= left && x <= left + w) {
                        hit = true;
                        break;
                    }
                }
                if (!hit) {
                    return false;
                }
            }
            return true;
        }
        for (int i = from; i < lefts.length; i++) {
            chosen[filled] = lefts[i];
            if (coversWith(xs, lefts, w, size, i + 1, chosen, filled + 1)) {
                return true;
            }
        }
        return false;
    }
}
