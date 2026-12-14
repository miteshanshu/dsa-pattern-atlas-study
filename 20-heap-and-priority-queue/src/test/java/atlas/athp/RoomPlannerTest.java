package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RoomPlannerTest {

    @Test
    void threeOverlappingMeetingsNeedTwoRooms() {
        int[][] meetings = {{0, 30}, {5, 10}, {15, 20}};
        assertEquals(2, RoomPlanner.byHeap(meetings).rooms());
        assertEquals(2, RoomPlanner.bySweep(meetings).rooms());
    }

    @Test
    void touchingEndsShareOneRoom() {
        int[][] meetings = {{1, 2}, {2, 3}};
        assertEquals(1, RoomPlanner.byHeap(meetings).rooms());
        assertEquals(1, RoomPlanner.bySweep(meetings).rooms());
    }

    @Test
    void meetingsThatAllStartTogetherNeedOneRoomEach() {
        int[][] meetings = {{1, 5}, {1, 5}, {1, 5}};
        assertEquals(3, RoomPlanner.byHeap(meetings).rooms());
        assertEquals(3, RoomPlanner.bySweep(meetings).rooms());
    }

    @Test
    void noMeetingsNeedNoRoom() {
        int[][] meetings = {};
        assertEquals(0, RoomPlanner.byHeap(meetings).rooms());
        assertEquals(0, RoomPlanner.bySweep(meetings).rooms());
    }

    @Test
    void theHeapPushesEveryMeetingAndFreesTheRoomsThatEnded() {
        int[][] meetings = {{0, 30}, {5, 10}, {15, 20}};
        RoomPlanner.Run run = RoomPlanner.byHeap(meetings);
        assertEquals(3, run.pushes());
        assertEquals(1, run.pops());
        assertEquals(4, RoomPlanner.bySweep(meetings).moves());
    }

    @Test
    void bothReadingsAgreeOnRandomLists() {
        Random random = new Random(2021);
        for (int trial = 0; trial < 100; trial++) {
            int n = random.nextInt(12);
            int[][] meetings = new int[n][2];
            for (int i = 0; i < n; i++) {
                int start = random.nextInt(20);
                meetings[i] = new int[] {start, start + 1 + random.nextInt(6)};
            }
            assertEquals(RoomPlanner.byHeap(meetings).rooms(), RoomPlanner.bySweep(meetings).rooms(),
                    "n=" + n);
        }
    }

    @Test
    void bothReadingsMatchTheLargestOverlap() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int n = random.nextInt(9);
            int[][] meetings = new int[n][2];
            for (int i = 0; i < n; i++) {
                int start = random.nextInt(10);
                meetings[i] = new int[] {start, start + 1 + random.nextInt(5)};
            }
            int expected = overlap(meetings);
            assertEquals(expected, RoomPlanner.byHeap(meetings).rooms(), "heap n=" + n);
            assertEquals(expected, RoomPlanner.bySweep(meetings).rooms(), "sweep n=" + n);
            assertTrue(RoomPlanner.byHeap(meetings).rooms() >= 0);
        }
    }

    private static int overlap(int[][] meetings) {
        int best = 0;
        for (int[] meeting : meetings) {
            int moment = meeting[0];
            int count = 0;
            for (int[] other : meetings) {
                if (other[0] <= moment && other[1] > moment) {
                    count++;
                }
            }
            best = Math.max(best, count);
        }
        return best;
    }
}
