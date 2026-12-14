package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RoomSchedulingTest {

    private static final int[][] LESSON = {{0, 30}, {5, 10}, {15, 20}};

    @Test
    void theLessonNeedsTwoRooms() {
        assertEquals(2, RoomScheduling.minRooms(LESSON));
        assertEquals(2, RoomScheduling.minRoomsBySweep(LESSON));
        assertEquals(2, RoomScheduling.minRoomsByEvents(LESSON));
        assertEquals(2, RoomScheduling.minRoomsClosed(LESSON));
    }

    @Test
    void touchingIntervalsShareOneRoomButNotUnderTheClosedReading() {
        int[][] touching = {{1, 5}, {5, 8}};
        assertEquals(1, RoomScheduling.minRooms(touching));
        assertEquals(1, RoomScheduling.minRoomsBySweep(touching));
        assertEquals(1, RoomScheduling.minRoomsByEvents(touching));
        assertEquals(2, RoomScheduling.minRoomsClosed(touching));
    }

    @Test
    void apartIntervalsNeedOneRoom() {
        int[][] apart = {{7, 10}, {2, 4}};
        assertEquals(1, RoomScheduling.minRooms(apart));
        assertEquals(1, RoomScheduling.minRoomsBySweep(apart));
        assertEquals(1, RoomScheduling.minRoomsByEvents(apart));
    }

    @Test
    void anEmptyListNeedsNoRooms() {
        assertEquals(0, RoomScheduling.minRooms(new int[0][]));
        assertEquals(0, RoomScheduling.minRoomsBySweep(new int[0][]));
        assertEquals(0, RoomScheduling.minRoomsByEvents(new int[0][]));
        assertEquals(0, RoomScheduling.minRoomsClosed(new int[0][]));
        assertEquals(0, RoomScheduling.busiestMoment(new int[0][]));
    }

    @Test
    void threeCopiesNeedThreeRooms() {
        int[][] copies = {{1, 3}, {1, 3}, {1, 3}};
        assertEquals(3, RoomScheduling.minRooms(copies));
        assertEquals(3, RoomScheduling.minRoomsBySweep(copies));
        assertEquals(3, RoomScheduling.minRoomsClosed(copies));
    }

    @Test
    void aNestedIntervalNeedsASecondRoom() {
        int[][] nested = {{1, 10}, {2, 4}, {5, 6}};
        assertEquals(2, RoomScheduling.minRooms(nested));
        assertEquals(2, RoomScheduling.minRoomsBySweep(nested));
        assertEquals(2, RoomScheduling.minRoomsByEvents(nested));
    }

    @Test
    void oneIntervalNeedsOneRoom() {
        assertEquals(1, RoomScheduling.minRooms(new int[][] {{4, 9}}));
        assertEquals(4, RoomScheduling.busiestMoment(new int[][] {{4, 9}}));
    }

    @Test
    void theBusiestMomentIsTheEarliestMaximum() {
        assertEquals(5, RoomScheduling.busiestMoment(LESSON));
        assertEquals(1, RoomScheduling.busiestMoment(new int[][] {{1, 5}, {5, 8}}));
    }

    @Test
    void theThreeReadingsAgreeOnRandomCases() {
        Random random = new Random(2207);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            int heap = RoomScheduling.minRooms(cases);
            assertEquals(heap, RoomScheduling.minRoomsBySweep(cases), java.util.Arrays.deepToString(cases));
            assertEquals(heap, RoomScheduling.minRoomsByEvents(cases), java.util.Arrays.deepToString(cases));
            assertTrue(RoomScheduling.minRoomsClosed(cases) >= heap, java.util.Arrays.deepToString(cases));
        }
    }

    @Test
    void theClosedReadingMatchesPointMarking() {
        Random random = new Random(7207);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            assertEquals(pointMarking(cases), RoomScheduling.minRoomsClosed(cases),
                    java.util.Arrays.deepToString(cases));
        }
    }

    @Test
    void theSweepAgreesWithTheHeapWhenStartsRepeat() {
        int[][] cases = {{0, 2}, {0, 2}, {2, 4}, {2, 4}, {4, 6}};
        assertEquals(2, RoomScheduling.minRooms(cases));
        assertEquals(2, RoomScheduling.minRoomsBySweep(cases));
        assertEquals(2, RoomScheduling.minRoomsByEvents(cases));
    }

    @Test
    void theEventsCloseBeforeTheyOpenAtASharedMoment() {
        int[][] chain = {{0, 1}, {1, 2}, {2, 3}, {3, 4}};
        assertEquals(1, RoomScheduling.minRoomsByEvents(chain));
        assertEquals(1, RoomScheduling.minRooms(chain));
    }

    @Test
    void theHeapFreesRoomsBeforeItCountsTheNewInterval() {
        int[][] reuse = {{0, 10}, {1, 2}, {2, 3}, {3, 4}};
        assertEquals(2, RoomScheduling.minRooms(reuse));
        assertEquals(1, RoomScheduling.minRooms(new int[][] {{0, 1}, {1, 2}, {2, 3}}));
    }

    @Test
    void aLongIntervalUnderShortOnesSetsTheDepth() {
        int[][] cases = {{0, 100}, {10, 20}, {20, 30}, {30, 40}};
        assertEquals(2, RoomScheduling.minRooms(cases));
        assertEquals(3, RoomScheduling.minRoomsClosed(cases));
        assertEquals(10, RoomScheduling.busiestMoment(cases));
    }

    private static int pointMarking(int[][] cases) {
        int best = 0;
        for (int point = 0; point <= 12; point++) {
            int open = 0;
            for (int[] interval : cases) {
                if (interval[0] <= point && point <= interval[1]) {
                    open++;
                }
            }
            best = Math.max(best, open);
        }
        return best;
    }

    private static int[][] randomCases(Random random) {
        int count = random.nextInt(6);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(10);
            cases[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return cases;
    }
}
