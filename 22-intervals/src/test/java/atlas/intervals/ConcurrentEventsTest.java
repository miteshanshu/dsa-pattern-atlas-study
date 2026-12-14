package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ConcurrentEventsTest {

    private static final int[][] LESSON = {{1, 4}, {2, 6}, {5, 8}, {7, 10}};

    @Test
    void theLessonRunsTwoAtOnce() {
        assertEquals(2, ConcurrentEvents.maxConcurrent(LESSON));
    }

    @Test
    void theLessonIsBusiestAtTwo() {
        assertEquals(2, ConcurrentEvents.maxConcurrentMoment(LESSON));
    }

    @Test
    void theCountAtEachLessonInstant() {
        assertArrayEquals(new int[] {1, 2, 2, 1, 2, 1, 2, 1, 1, 0}, ConcurrentEvents.countsPerInstant(LESSON));
    }

    @Test
    void theFirstMomentTwoRunAtOnce() {
        assertEquals(2, ConcurrentEvents.firstMomentReaching(LESSON, 2));
        assertEquals(1, ConcurrentEvents.firstMomentReaching(LESSON, 1));
        assertEquals(-1, ConcurrentEvents.firstMomentReaching(LESSON, 3));
    }

    @Test
    void touchingEventsNeverRunTogether() {
        int[][] touching = {{1, 3}, {3, 5}};
        assertEquals(1, ConcurrentEvents.maxConcurrent(touching));
        assertEquals(1, ConcurrentEvents.countAt(touching, 3));
    }

    @Test
    void apartEventsNeverMeet() {
        assertEquals(1, ConcurrentEvents.maxConcurrent(new int[][] {{1, 2}, {4, 5}}));
        assertEquals(0, ConcurrentEvents.countAt(new int[][] {{1, 2}, {4, 5}}, 3));
    }

    @Test
    void copiesOfOneEventAllRunTogether() {
        int[][] copies = {{2, 4}, {2, 4}, {2, 4}};
        assertEquals(3, ConcurrentEvents.maxConcurrent(copies));
        assertEquals(3, ConcurrentEvents.countAt(copies, 3));
        assertEquals(2, ConcurrentEvents.firstMomentReaching(copies, 3));
    }

    @Test
    void aLongEventKeepsOneRunningThroughout() {
        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        assertEquals(2, ConcurrentEvents.maxConcurrent(nested));
        assertEquals(1, ConcurrentEvents.countAt(nested, 6));
    }

    @Test
    void anEmptyListRunsNothing() {
        assertEquals(0, ConcurrentEvents.maxConcurrent(new int[0][]));
        assertEquals(0, ConcurrentEvents.maxConcurrentMoment(new int[0][]));
        assertEquals(0, ConcurrentEvents.countAt(new int[0][], 5));
        assertEquals(-1, ConcurrentEvents.firstMomentReaching(new int[0][], 1));
        assertEquals(0, ConcurrentEvents.countsPerInstant(new int[0][]).length);
    }

    @Test
    void oneEventRunsOnce() {
        assertEquals(1, ConcurrentEvents.maxConcurrent(new int[][] {{4, 9}}));
        assertEquals(4, ConcurrentEvents.maxConcurrentMoment(new int[][] {{4, 9}}));
        assertEquals(0, ConcurrentEvents.countAt(new int[][] {{4, 9}}, 9));
    }

    @Test
    void theMaximumMatchesMarkingEveryInstant() {
        Random random = new Random(2211);
        for (int i = 0; i < 200; i++) {
            int[][] events = randomEvents(random);
            assertEquals(markedMax(events), ConcurrentEvents.maxConcurrent(events),
                    java.util.Arrays.deepToString(events));
        }
    }

    @Test
    void theProfileMatchesMarkingEveryInstant() {
        Random random = new Random(3211);
        for (int i = 0; i < 200; i++) {
            int[][] events = randomEvents(random);
            int[] counts = ConcurrentEvents.countsPerInstant(events);
            if (events.length == 0) {
                continue;
            }
            int low = Integer.MAX_VALUE;
            for (int[] event : events) {
                low = Math.min(low, event[0]);
            }
            for (int at = 0; at < counts.length; at++) {
                int moment = low + at;
                int expected = 0;
                for (int[] event : events) {
                    if (event[0] <= moment && moment < event[1]) {
                        expected++;
                    }
                }
                assertEquals(expected, counts[at], java.util.Arrays.deepToString(events));
            }
        }
    }

    @Test
    void theBusiestMomentCarriesTheMaximum() {
        Random random = new Random(4211);
        for (int i = 0; i < 200; i++) {
            int[][] events = randomEvents(random);
            int moment = ConcurrentEvents.maxConcurrentMoment(events);
            int count = ConcurrentEvents.countAt(events, moment);
            assertEquals(ConcurrentEvents.maxConcurrent(events), count, java.util.Arrays.deepToString(events));
        }
    }

    @Test
    void theFirstMomentReachingNeverComesAfterTheBusiestOne() {
        Random random = new Random(5211);
        for (int i = 0; i < 200; i++) {
            int[][] events = randomEvents(random);
            int best = ConcurrentEvents.maxConcurrent(events);
            if (best == 0) {
                continue;
            }
            int first = ConcurrentEvents.firstMomentReaching(events, best);
            assertEquals(ConcurrentEvents.maxConcurrentMoment(events), first,
                    java.util.Arrays.deepToString(events));
        }
    }

    private static int markedMax(int[][] events) {
        if (events.length == 0) {
            return 0;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] event : events) {
            low = Math.min(low, event[0]);
            high = Math.max(high, event[1]);
        }
        int best = 0;
        for (int moment = low; moment <= high; moment++) {
            int running = 0;
            for (int[] event : events) {
                if (event[0] <= moment && moment < event[1]) {
                    running++;
                }
            }
            best = Math.max(best, running);
        }
        return best;
    }

    private static int[][] randomEvents(Random random) {
        int count = random.nextInt(5);
        int[][] events = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(8);
            events[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return events;
    }
}
