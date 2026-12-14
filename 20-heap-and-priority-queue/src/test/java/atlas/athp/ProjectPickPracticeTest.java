package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The twentieth row's practice: 1383 and 2402, both sort first and then read a heap. */
class ProjectPickPracticeTest {

    @Test
    void teamExamplesGiveSixtySixtyEightAndSeventyTwo() {
        int[] speed = {2, 10, 3, 1, 5, 8};
        int[] efficiency = {5, 4, 3, 9, 7, 2};
        assertEquals(60, Q1383.maxPerformance(6, speed, efficiency, 2));
        assertEquals(68, Q1383.maxPerformance(6, speed, efficiency, 3));
        assertEquals(72, Q1383.maxPerformance(6, speed, efficiency, 4));
    }

    @Test
    void teamMatchesTheBestSubset() {
        Random random = new Random(1383);
        for (int trial = 0; trial < 120; trial++) {
            int n = 1 + random.nextInt(6);
            int[] speed = new int[n];
            int[] efficiency = new int[n];
            for (int i = 0; i < n; i++) {
                speed[i] = 1 + random.nextInt(9);
                efficiency[i] = 1 + random.nextInt(9);
            }
            int k = 1 + random.nextInt(n);
            assertEquals(bestTeam(n, speed, efficiency, k), Q1383.maxPerformance(n, speed, efficiency, k),
                    Arrays.toString(speed) + " " + Arrays.toString(efficiency) + " k=" + k);
        }
    }

    @Test
    void oneEngineerIsTheirOwnTeam() {
        assertEquals(24, Q1383.maxPerformance(1, new int[] {6}, new int[] {4}, 1));
        assertEquals(20, Q1383.maxPerformance(1, new int[] {5}, new int[] {4}, 3));
    }

    @Test
    void roomExamplesGiveZeroAndOne() {
        assertEquals(0, Q2402.mostBooked(2, new int[][] {{0, 10}, {1, 5}, {2, 7}, {3, 4}}));
        assertEquals(1, Q2402.mostBooked(3, new int[][] {{1, 20}, {2, 10}, {3, 5}, {4, 9}, {6, 8}}));
    }

    @Test
    void roomsMatchThePlainSimulation() {
        Random random = new Random(2402);
        for (int trial = 0; trial < 120; trial++) {
            int rooms = 1 + random.nextInt(3);
            int count = 1 + random.nextInt(5);
            int[][] meetings = new int[count][2];
            int clock = 0;
            for (int i = 0; i < count; i++) {
                clock += 1 + random.nextInt(3);
                meetings[i][0] = clock;
                meetings[i][1] = clock + 1 + random.nextInt(4);
            }
            assertEquals(plainRooms(rooms, meetings), Q2402.mostBooked(rooms, meetings),
                    rooms + " " + Arrays.deepToString(meetings));
        }
    }

    @Test
    void oneRoomTakesEveryMeeting() {
        assertEquals(0, Q2402.mostBooked(1, new int[][] {{0, 2}, {1, 3}, {2, 4}}));
        assertEquals(0, Q2402.mostBooked(2, new int[][] {{0, 1}, {1, 2}}));
    }

    private static int bestTeam(int n, int[] speed, int[] efficiency, int k) {
        long best = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            int picked = Integer.bitCount(mask);
            if (picked > k) {
                continue;
            }
            long sum = 0;
            int least = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += speed[i];
                    least = Math.min(least, efficiency[i]);
                }
            }
            best = Math.max(best, sum * least);
        }
        return (int) (best % 1_000_000_007L);
    }

    private static int plainRooms(int rooms, int[][] meetings) {
        long[] free = new long[rooms];
        int[] hosted = new int[rooms];
        int[][] byStart = meetings.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        for (int[] meeting : byStart) {
            long start = meeting[0];
            long length = meeting[1] - meeting[0];
            int room = -1;
            for (int i = 0; i < rooms; i++) {
                if (free[i] <= start) {
                    room = i;
                    break;
                }
            }
            if (room < 0) {
                long earliest = Long.MAX_VALUE;
                for (int i = 0; i < rooms; i++) {
                    if (free[i] < earliest) {
                        earliest = free[i];
                        room = i;
                    }
                }
                free[room] += length;
            } else {
                free[room] = start + length;
            }
            hosted[room]++;
        }
        int best = 0;
        for (int i = 1; i < rooms; i++) {
            if (hosted[i] > hosted[best]) {
                best = i;
            }
        }
        return best;
    }
}
