package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the row's own class against hand cases and against a matching oracle. */
class MaximumEventsTest {

    @Test
    void sortsByStartAndKeepsBothEnds() {
        int[][] sorted = MaximumEvents.sortByStart(new int[][] {{3, 4}, {1, 2}, {1, 5}});
        assertArrayEquals(new int[] {1, 2}, sorted[0]);
        assertArrayEquals(new int[] {1, 5}, sorted[1]);
        assertArrayEquals(new int[] {3, 4}, sorted[2]);
    }

    @Test
    void attendsOneEventADay() {
        assertEquals(3, MaximumEvents.maxEvents(new int[][] {{1, 2}, {2, 3}, {3, 4}}));
        assertEquals(2, MaximumEvents.maxEvents(new int[][] {{1, 2}, {1, 2}, {1, 2}}));
        assertEquals(1, MaximumEvents.maxEvents(new int[][] {{1, 1}}));
        assertEquals(0, MaximumEvents.maxEvents(new int[][] {}));
    }

    @Test
    void theDaysAttendedAreInsideTheirEvents() {
        int[][] events = {{1, 2}, {2, 3}, {3, 4}};
        assertArrayEquals(new int[] {1, 2, 3}, MaximumEvents.attendedDays(events));
        int[][] crowded = {{1, 2}, {1, 2}, {1, 5}, {2, 3}};
        int[] days = MaximumEvents.attendedDays(crowded);
        assertEquals(4, days.length);
        for (int day : days) {
            assertTrue(day >= 1 && day <= 5);
        }
    }

    @Test
    void capacityPerDayRaisesTheCount() {
        int[][] copies = {{1, 2}, {1, 2}, {1, 2}};
        assertEquals(2, MaximumEvents.maxEvents(copies));
        assertEquals(3, MaximumEvents.attend(MaximumEvents.sortByStart(copies), 2).length);
        assertEquals(3, MaximumEvents.attend(MaximumEvents.sortByStart(copies), 5).length);
    }

    @Test
    void maxEventsMatchesAMatchingOracleOnTwoHundredRandomSets() {
        Random random = new Random(2214);
        for (int trial = 0; trial < 200; trial++) {
            int n = random.nextInt(8);
            int[][] events = new int[n][];
            int lastDay = 1;
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(6);
                int end = start + random.nextInt(4);
                events[i] = new int[] {start, end};
                lastDay = Math.max(lastDay, end);
            }
            assertEquals(matchingCount(events, lastDay), MaximumEvents.maxEvents(events), "trial " + trial);
        }
    }

    /** Maximum bipartite matching between events and the days they cover, as an independent oracle. */
    private static int matchingCount(int[][] events, int lastDay) {
        int[] dayOwner = new int[lastDay + 1];
        java.util.Arrays.fill(dayOwner, -1);
        int matched = 0;
        for (int event = 0; event < events.length; event++) {
            boolean[] seen = new boolean[lastDay + 1];
            if (augment(event, events, dayOwner, seen)) {
                matched++;
            }
        }
        return matched;
    }

    private static boolean augment(int event, int[][] events, int[] dayOwner, boolean[] seen) {
        for (int day = events[event][0]; day <= events[event][1]; day++) {
            if (seen[day]) {
                continue;
            }
            seen[day] = true;
            if (dayOwner[day] == -1 || augment(dayOwner[day], events, dayOwner, seen)) {
                dayOwner[day] = event;
                return true;
            }
        }
        return false;
    }
}
