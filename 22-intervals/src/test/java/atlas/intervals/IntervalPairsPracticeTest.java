package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalPairsPracticeTest {

    @Test
    void theFirstFreeDaysExample() {
        int[][] meetings = {{5, 7}, {1, 3}, {9, 10}};
        assertEquals(2L, Q3169.countDays(10, meetings));
        assertEquals(2L, Q3169.brute(10, meetings));
    }

    @Test
    void theSecondFreeDaysExample() {
        int[][] meetings = {{2, 4}, {1, 3}};
        assertEquals(1L, Q3169.countDays(5, meetings));
        assertEquals(1L, Q3169.brute(5, meetings));
    }

    @Test
    void aMeetingOnEveryDayLeavesNothing() {
        assertEquals(0L, Q3169.countDays(6, new int[][] {{1, 6}}));
        assertEquals(0L, Q3169.brute(6, new int[][] {{1, 6}}));
    }

    @Test
    void noMeetingsLeavesEveryDay() {
        assertEquals(9L, Q3169.countDays(9, new int[0][]));
        assertEquals(9L, Q3169.brute(9, new int[0][]));
    }

    @Test
    void aSharedDayCountsOnce() {
        int[][] meetings = {{1, 3}, {3, 5}};
        assertEquals(1L, Q3169.countDays(6, meetings));
        assertEquals(1L, Q3169.brute(6, meetings));
    }

    @Test
    void randomFreeDaysAgreeWithMarking() {
        Random random = new Random(2201);
        for (int trial = 0; trial < 100; trial++) {
            int days = 5 + random.nextInt(15);
            int n = 1 + random.nextInt(4);
            int[][] meetings = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(days);
                int end = start + random.nextInt(days - start + 1);
                meetings[i] = new int[] {start, end};
            }
            assertEquals(Q3169.countDays(days, meetings), Q3169.brute(days, meetings));
        }
    }

    @Test
    void eventsMeetingAtOneMomentConflict() {
        String[] one = {"01:15", "02:00"};
        String[] two = {"02:00", "03:00"};
        assertTrue(Q2446.haveConflict(one, two));
        assertTrue(Q2446.brute(one, two));
    }

    @Test
    void anEventInsideAnotherConflicts() {
        String[] one = {"01:00", "02:00"};
        String[] two = {"01:20", "03:00"};
        assertTrue(Q2446.haveConflict(one, two));
        assertTrue(Q2446.brute(one, two));
    }

    @Test
    void eventsApartDoNotConflict() {
        String[] one = {"10:00", "11:00"};
        String[] two = {"14:00", "15:00"};
        assertFalse(Q2446.haveConflict(one, two));
        assertFalse(Q2446.brute(one, two));
    }

    @Test
    void minutesAreHoursTimesSixtyPlusMinutes() {
        assertEquals(0, Q2446.minutes("00:00"));
        assertEquals(585, Q2446.minutes("09:45"));
        assertEquals(1439, Q2446.minutes("23:59"));
    }

    @Test
    void randomEventPairsAgreeWithTheWalk() {
        Random random = new Random(2201);
        for (int trial = 0; trial < 100; trial++) {
            String[] one = randomEvent(random);
            String[] two = randomEvent(random);
            assertEquals(Q2446.haveConflict(one, two), Q2446.brute(one, two));
        }
    }

    private static String[] randomEvent(Random random) {
        int start = random.nextInt(23 * 60);
        int end = start + random.nextInt(120);
        return new String[] {clock(start), clock(end)};
    }

    private static String clock(int minutes) {
        return String.format("%02d:%02d", minutes / 60, minutes % 60);
    }
}
