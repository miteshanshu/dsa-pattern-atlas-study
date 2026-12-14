package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PlatformsTest {

    private static final int[] LESSON_ARRIVALS = {900, 940, 950, 1100, 1500, 1800};
    private static final int[] LESSON_DEPARTURES = {910, 1200, 1120, 1130, 1900, 2000};

    @Test
    void theLessonTimetableNeedsThreePlatforms() {
        assertEquals(3, Platforms.byTwoPointers(LESSON_ARRIVALS, LESSON_DEPARTURES).platforms());
        assertEquals(10, Platforms.byTwoPointers(LESSON_ARRIVALS, LESSON_DEPARTURES).steps());
    }

    @Test
    void aDepartureAtTheArrivalInstantNeedsTwoOrOne() {
        int[] arrivals = {900, 910};
        int[] departures = {910, 950};
        assertEquals(2, Platforms.byTwoPointers(arrivals, departures).platforms());
        assertEquals(1, Platforms.byHandover(arrivals, departures).platforms());
    }

    @Test
    void oneTrainAndNoTrains() {
        assertEquals(1, Platforms.byTwoPointers(new int[] {1000}, new int[] {1030}).platforms());
        assertEquals(0, Platforms.byTwoPointers(new int[] {}, new int[] {}).platforms());
        assertEquals(0, Platforms.byHandover(new int[] {}, new int[] {}).platforms());
    }

    @Test
    void threeTrainsInTheSameWindowNeedThree() {
        int[] arrivals = {1000, 1000, 1000};
        int[] departures = {1010, 1010, 1010};
        assertEquals(3, Platforms.byTwoPointers(arrivals, departures).platforms());
        assertEquals(3, Platforms.byEvents(arrivals, departures).platforms());
        assertEquals(3, Platforms.byBuckets(arrivals, departures, 1010).platforms());
    }

    @Test
    void theEventsAndTheBucketsAgreeWithThePointers() {
        Random random = new Random(2106);
        for (int trial = 0; trial < 300; trial++) {
            int[] arrivals = new int[1 + random.nextInt(9)];
            int[] departures = new int[arrivals.length];
            for (int i = 0; i < arrivals.length; i++) {
                arrivals[i] = random.nextInt(40);
                departures[i] = arrivals[i] + 1 + random.nextInt(10);
            }
            int pointers = Platforms.byTwoPointers(arrivals, departures).platforms();
            assertEquals(pointers, Platforms.byEvents(arrivals, departures).platforms(), "events");
            assertEquals(pointers, Platforms.byBuckets(arrivals, departures, 50).platforms(), "buckets");
            assertEquals(pointers, Platforms.brute(arrivals, departures), "search");
        }
    }

    @Test
    void theHandoverReadingMatchesItsOwnSearch() {
        Random random = new Random(2107);
        for (int trial = 0; trial < 300; trial++) {
            int[] arrivals = new int[1 + random.nextInt(9)];
            int[] departures = new int[arrivals.length];
            for (int i = 0; i < arrivals.length; i++) {
                arrivals[i] = random.nextInt(20);
                departures[i] = arrivals[i] + 1 + random.nextInt(8);
            }
            assertEquals(Platforms.bruteHandover(arrivals, departures),
                    Platforms.byHandover(arrivals, departures).platforms(), "handover");
        }
    }

    @Test
    void aThousandTrainsAgreeAcrossTheReadings() {
        Random random = new Random(2106);
        int[] arrivals = new int[1000];
        int[] departures = new int[1000];
        for (int i = 0; i < arrivals.length; i++) {
            arrivals[i] = random.nextInt(1000);
            departures[i] = arrivals[i] + 1 + random.nextInt(60);
        }
        Platforms.Run pointers = Platforms.byTwoPointers(arrivals, departures);
        assertEquals(46, pointers.platforms());
        assertEquals(1967, pointers.steps());
        assertEquals(2000, Platforms.byEvents(arrivals, departures).steps());
        assertEquals(1061, Platforms.byBuckets(arrivals, departures, 1060).steps());
        assertEquals(46, Platforms.brute(arrivals, departures));
        assertTrue(pointers.platforms() <= arrivals.length);
    }
}
