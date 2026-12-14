package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalIntersectionTest {

    private static final int[][] LESSON_FIRST = {{0, 2}, {5, 10}, {13, 23}, {24, 25}};
    private static final int[][] LESSON_SECOND = {{1, 5}, {8, 12}, {15, 24}, {25, 26}};

    @Test
    void theLessonSharesSixStretches() {
        List<int[]> shared = IntervalIntersection.intersect(LESSON_FIRST, LESSON_SECOND);
        assertEquals(6, shared.size());
        assertArrayEquals(new int[] {1, 2}, shared.get(0));
        assertArrayEquals(new int[] {5, 5}, shared.get(1));
        assertArrayEquals(new int[] {8, 10}, shared.get(2));
        assertArrayEquals(new int[] {15, 23}, shared.get(3));
        assertArrayEquals(new int[] {24, 24}, shared.get(4));
        assertArrayEquals(new int[] {25, 25}, shared.get(5));
    }

    @Test
    void theLessonCountsAndLengthsAddUp() {
        assertEquals(6, IntervalIntersection.intersectCount(LESSON_FIRST, LESSON_SECOND));
        assertEquals(1 + 0 + 2 + 8 + 0 + 0, IntervalIntersection.coveredLength(LESSON_FIRST, LESSON_SECOND));
    }

    @Test
    void listsThatNeverMeetShareNothing() {
        assertTrue(IntervalIntersection.intersect(new int[][] {{1, 2}}, new int[][] {{3, 4}}).isEmpty());
        assertEquals(0, IntervalIntersection.intersectCount(new int[][] {{1, 2}}, new int[][] {{3, 4}}));
        assertEquals(0, IntervalIntersection.coveredLength(new int[][] {{1, 2}}, new int[][] {{3, 4}}));
    }

    @Test
    void intervalsThatTouchAtOnePointShareIt() {
        List<int[]> shared = IntervalIntersection.intersect(new int[][] {{1, 5}}, new int[][] {{5, 8}});
        assertEquals(1, shared.size());
        assertArrayEquals(new int[] {5, 5}, shared.get(0));
        assertEquals(0, IntervalIntersection.coveredLength(new int[][] {{1, 5}}, new int[][] {{5, 8}}));
    }

    @Test
    void theHalfOpenReadingDropsTheTouchingPoint() {
        assertTrue(IntervalIntersection.intersectHalfOpen(new int[][] {{1, 5}}, new int[][] {{5, 8}}).isEmpty());
        assertEquals(1, IntervalIntersection.intersectHalfOpen(new int[][] {{1, 6}}, new int[][] {{5, 8}}).size());
    }

    @Test
    void anEmptyListSharesNothing() {
        assertTrue(IntervalIntersection.intersect(new int[0][], new int[][] {{1, 2}}).isEmpty());
        assertTrue(IntervalIntersection.intersect(new int[][] {{1, 2}}, new int[0][]).isEmpty());
        assertEquals(0, IntervalIntersection.intersectCount(new int[0][], new int[0][]));
    }

    @Test
    void aContainedIntervalSharesItsWholeSelf() {
        List<int[]> shared = IntervalIntersection.intersect(new int[][] {{1, 10}}, new int[][] {{2, 3}, {4, 5}});
        assertEquals(2, shared.size());
        assertArrayEquals(new int[] {2, 3}, shared.get(0));
        assertArrayEquals(new int[] {4, 5}, shared.get(1));
        assertEquals(2, IntervalIntersection.coveredLength(new int[][] {{1, 10}}, new int[][] {{2, 3}, {4, 5}}));
    }

    @Test
    void theFirstSharedStretchComesFromTheWalk() {
        assertArrayEquals(new int[] {1, 2}, IntervalIntersection.firstShared(LESSON_FIRST, LESSON_SECOND));
        assertEquals(0, IntervalIntersection.firstShared(new int[][] {{1, 2}}, new int[][] {{3, 4}}).length);
    }

    @Test
    void theWalkMatchesABruteForceOnRandomLists() {
        Random random = new Random(2209);
        for (int i = 0; i < 200; i++) {
            int[][] first = randomIntervals(random);
            int[][] second = randomIntervals(random);
            assertSame(IntervalIntersection.intersect(first, second), bruteForce(first, second));
        }
    }

    @Test
    void theCountAndTheLengthAgreeWithTheList() {
        Random random = new Random(9209);
        for (int i = 0; i < 200; i++) {
            int[][] first = randomIntervals(random);
            int[][] second = randomIntervals(random);
            List<int[]> shared = IntervalIntersection.intersect(first, second);
            assertEquals(shared.size(), IntervalIntersection.intersectCount(first, second));
            int total = 0;
            for (int[] stretch : shared) {
                total += stretch[1] - stretch[0];
            }
            assertEquals(total, IntervalIntersection.coveredLength(first, second));
        }
    }

    @Test
    void thePointerThatEndsFirstIsTheOneThatMoves() {
        int[][] first = {{0, 1}, {2, 3}};
        int[][] second = {{0, 5}};
        List<int[]> shared = IntervalIntersection.intersect(first, second);
        assertEquals(2, shared.size());
        assertArrayEquals(new int[] {0, 1}, shared.get(0));
        assertArrayEquals(new int[] {2, 3}, shared.get(1));
    }

    @Test
    void oneLongIntervalMeetsManyShortOnes() {
        int[][] shortOnes = {{1, 1}, {3, 3}, {5, 5}};
        List<int[]> shared = IntervalIntersection.intersect(new int[][] {{0, 6}}, shortOnes);
        assertEquals(3, shared.size());
        assertEquals(0, IntervalIntersection.coveredLength(new int[][] {{0, 6}}, shortOnes));
    }

    @Test
    void theHalfOpenReadingKeepsTheSameOrder() {
        Random random = new Random(3209);
        for (int i = 0; i < 200; i++) {
            int[][] first = randomIntervals(random);
            int[][] second = randomIntervals(random);
            List<int[]> closed = IntervalIntersection.intersect(first, second);
            List<int[]> halfOpen = IntervalIntersection.intersectHalfOpen(first, second);
            int expected = 0;
            for (int[] stretch : closed) {
                if (stretch[0] < stretch[1]) {
                    expected++;
                }
            }
            assertEquals(expected, halfOpen.size());
        }
    }

    @Test
    void identicalListsShareThemselves() {
        List<int[]> shared = IntervalIntersection.intersect(LESSON_FIRST, LESSON_FIRST);
        assertEquals(LESSON_FIRST.length, shared.size());
        assertEquals(2 + 5 + 10 + 1, IntervalIntersection.coveredLength(LESSON_FIRST, LESSON_FIRST));
    }

    private static int[][] randomIntervals(Random random) {
        int count = 1 + random.nextInt(3);
        int[][] intervals = new int[count][];
        int start = random.nextInt(6);
        for (int i = 0; i < count; i++) {
            int end = start + random.nextInt(3);
            intervals[i] = new int[] {start, end};
            start = end + 1 + random.nextInt(3);
        }
        return intervals;
    }

    private static List<int[]> bruteForce(int[][] first, int[][] second) {
        List<int[]> shared = new ArrayList<>();
        for (int[] a : first) {
            for (int[] b : second) {
                int start = Math.max(a[0], b[0]);
                int end = Math.min(a[1], b[1]);
                if (start <= end) {
                    shared.add(new int[] {start, end});
                }
            }
        }
        shared.sort((x, y) -> x[0] != y[0] ? Integer.compare(x[0], y[0]) : Integer.compare(x[1], y[1]));
        return shared;
    }

    private static void assertSame(List<int[]> one, List<int[]> other) {
        assertEquals(one.size(), other.size());
        for (int i = 0; i < one.size(); i++) {
            assertArrayEquals(one.get(i), other.get(i));
        }
    }
}
