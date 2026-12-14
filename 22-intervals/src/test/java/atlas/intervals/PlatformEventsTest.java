package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PlatformEventsTest {

    private static final int[] ARRIVALS = {900, 940, 950, 1100, 1500, 1800};
    private static final int[] DEPARTURES = {910, 1200, 1120, 1130, 1900, 2000};

    @Test
    void theLessonNeedsThreePlatforms() {
        assertEquals(3, PlatformEvents.minPlatformsByEvents(ARRIVALS, DEPARTURES));
        assertEquals(3, PlatformEvents.minPlatformsByPointers(ARRIVALS, DEPARTURES));
    }

    @Test
    void theLessonIsBusiestAtElevenHundred() {
        assertEquals(1100, PlatformEvents.busiestMoment(ARRIVALS, DEPARTURES));
    }

    @Test
    void aDepartureFreesItsPlatformBeforeAnArrivalAtTheSameInstant() {
        int[] arrivals = {1000, 1030};
        int[] departures = {1030, 1100};
        assertEquals(1, PlatformEvents.minPlatformsByEvents(arrivals, departures));
        assertEquals(1, PlatformEvents.minPlatformsByPointers(arrivals, departures));
        assertEquals(2, PlatformEvents.minPlatformsByEventsArrivalFirst(arrivals, departures));
    }

    @Test
    void trainsThatNeverMeetNeedOnePlatform() {
        assertEquals(1, PlatformEvents.minPlatformsByEvents(new int[] {900, 1200}, new int[] {1000, 1300}));
        assertEquals(1, PlatformEvents.minPlatformsByPointers(new int[] {900, 1200}, new int[] {1000, 1300}));
    }

    @Test
    void anEmptyTimetableNeedsNoPlatforms() {
        assertEquals(0, PlatformEvents.minPlatformsByEvents(new int[0], new int[0]));
        assertEquals(0, PlatformEvents.minPlatformsByPointers(new int[0], new int[0]));
        assertEquals(0, PlatformEvents.minPlatformsByEventsArrivalFirst(new int[0], new int[0]));
        assertEquals(0, PlatformEvents.minPlatformsClosed(new int[0][]));
        assertEquals(0, PlatformEvents.busiestMoment(new int[0], new int[0]));
    }

    @Test
    void threeTrainsAtTheSameTimeNeedThreePlatforms() {
        assertEquals(3, PlatformEvents.minPlatformsByEvents(new int[] {800, 800, 800}, new int[] {900, 900, 900}));
        assertEquals(3, PlatformEvents.minPlatformsByPointers(new int[] {800, 800, 800}, new int[] {900, 900, 900}));
    }

    @Test
    void oneTrainNeedsOnePlatform() {
        assertEquals(1, PlatformEvents.minPlatformsByEvents(new int[] {500}, new int[] {600}));
        assertEquals(500, PlatformEvents.busiestMoment(new int[] {500}, new int[] {600}));
    }

    @Test
    void theClosedReadingChargesTheSharedInstantToBoth() {
        int[][] timetable = {{1000, 1030}, {1030, 1100}};
        assertEquals(2, PlatformEvents.minPlatformsClosed(timetable));
        assertEquals(1, PlatformEvents.minPlatformsByEvents(new int[] {1000, 1030}, new int[] {1030, 1100}));
    }

    @Test
    void theTwoReadingsAgreeOnRandomTimetables() {
        Random random = new Random(2208);
        for (int i = 0; i < 200; i++) {
            int[][] timetable = pairs(random);
            int[] arrivals = timetable[0];
            int[] departures = timetable[1];
            int byEvents = PlatformEvents.minPlatformsByEvents(arrivals, departures);
            assertEquals(byEvents, PlatformEvents.minPlatformsByPointers(arrivals, departures));
            assertTrue(PlatformEvents.minPlatformsByEventsArrivalFirst(arrivals, departures) >= byEvents);
        }
    }

    @Test
    void theClosedReadingMatchesMarkingEveryInstant() {
        Random random = new Random(8208);
        for (int i = 0; i < 200; i++) {
            int[][] timetable = randomIntervals(random);
            assertEquals(marked(timetable), PlatformEvents.minPlatformsClosed(timetable));
        }
    }

    @Test
    void theBusiestMomentCarriesTheLargestCount() {
        Random random = new Random(9208);
        for (int i = 0; i < 200; i++) {
            int[][] timetable = pairs(random);
            int[] arrivals = timetable[0];
            int[] departures = timetable[1];
            int moment = PlatformEvents.busiestMoment(arrivals, departures);
            int standing = 0;
            for (int i2 = 0; i2 < arrivals.length; i2++) {
                if (arrivals[i2] <= moment && moment < departures[i2]) {
                    standing++;
                }
            }
            assertEquals(PlatformEvents.minPlatformsByEvents(arrivals, departures), standing);
        }
    }

    @Test
    void aDepartureAtTheSameInstantAsAnotherArrivalKeepsTheCountFlat() {
        int[] arrivals = {100, 200, 300};
        int[] departures = {200, 300, 400};
        assertEquals(1, PlatformEvents.minPlatformsByEvents(arrivals, departures));
        assertEquals(1, PlatformEvents.minPlatformsByPointers(arrivals, departures));
    }

    @Test
    void manyTrainsOverOneLongStandNeedManyPlatforms() {
        int[] arrivals = {100, 110, 120, 130};
        int[] departures = {500, 510, 520, 530};
        assertEquals(4, PlatformEvents.minPlatformsByEvents(arrivals, departures));
        assertEquals(4, PlatformEvents.minPlatformsClosed(new int[][] {{100, 500}, {110, 510}, {120, 520}, {130, 530}}));
    }

    @Test
    void unsortedTimetablesGiveTheSameAnswer() {
        assertEquals(3, PlatformEvents.minPlatformsByPointers(new int[] {950, 900, 1800, 1100, 1500, 940}, DEPARTURES));
        assertEquals(3, PlatformEvents.minPlatformsByEvents(new int[] {1800, 1500, 1100, 950, 940, 900}, DEPARTURES));
    }

    private static int[][] pairs(Random random) {
        int count = random.nextInt(5);
        int[] arrivals = new int[count];
        int[] departures = new int[count];
        for (int i = 0; i < count; i++) {
            arrivals[i] = random.nextInt(10);
            departures[i] = arrivals[i] + 1 + random.nextInt(3);
        }
        return new int[][] {arrivals, departures};
    }

    private static int[][] randomIntervals(Random random) {
        int count = random.nextInt(5);
        int[][] timetable = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(10);
            timetable[i] = new int[] {start, start + random.nextInt(3)};
        }
        return timetable;
    }

    private static int marked(int[][] timetable) {
        int best = 0;
        for (int point = 0; point <= 12; point++) {
            int standing = 0;
            for (int[] interval : timetable) {
                if (interval[0] <= point && point <= interval[1]) {
                    standing++;
                }
            }
            best = Math.max(best, standing);
        }
        return best;
    }
}
