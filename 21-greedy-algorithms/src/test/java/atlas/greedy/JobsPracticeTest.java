package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class JobsPracticeTest {

    @Test
    void thePracticeReadingsMatchTheOfficialExamples() {
        assertEquals(4, Q2037.minMovesToSeat(new int[] {3, 1, 5}, new int[] {2, 7, 4}));
        assertEquals(7, Q2037.minMovesToSeat(new int[] {4, 1, 5, 9}, new int[] {1, 3, 2, 6}));
        assertEquals(4, Q2037.minMovesToSeat(new int[] {2, 2, 6, 6}, new int[] {1, 3, 2, 6}));
        assertEquals(8, Q1665.minimumEffort(new int[][] {{1, 2}, {2, 4}, {4, 8}}));
        assertEquals(32, Q1665.minimumEffort(
                new int[][] {{1, 3}, {2, 4}, {10, 11}, {10, 12}, {8, 9}}));
        assertEquals(27, Q1665.minimumEffort(
                new int[][] {{1, 7}, {2, 8}, {3, 9}, {4, 10}, {5, 11}, {6, 12}}));
    }

    @Test
    void theSeatingMatchesTheSearchOnSmallRooms() {
        Random random = new Random(2108);
        for (int trial = 0; trial < 120; trial++) {
            int n = 1 + random.nextInt(5);
            int[] seats = new int[n];
            int[] students = new int[n];
            for (int i = 0; i < n; i++) {
                seats[i] = random.nextInt(12);
                students[i] = random.nextInt(12);
            }
            assertEquals(bruteMoves(seats, students), Q2037.minMovesToSeat(seats, students));
        }
    }

    @Test
    void theEnergyMatchesTheSearchOnSmallTaskLists() {
        Random random = new Random(2109);
        for (int trial = 0; trial < 120; trial++) {
            int n = 1 + random.nextInt(5);
            int[][] tasks = new int[n][2];
            for (int i = 0; i < n; i++) {
                int actual = 1 + random.nextInt(6);
                tasks[i][0] = actual;
                tasks[i][1] = actual + random.nextInt(6);
            }
            assertEquals(bruteEnergy(tasks), Q1665.minimumEffort(tasks));
        }
    }

    @Test
    void emptyRoomsAndEmptyTaskListsNeedNothing() {
        assertEquals(0, Q2037.minMovesToSeat(new int[] {}, new int[] {}));
        assertEquals(0, Q1665.minimumEffort(new int[][] {}));
    }

    private static int bruteMoves(int[] seats, int[] students) {
        return bestMoves(seats, students, new boolean[students.length], 0, 0);
    }

    private static int bestMoves(int[] seats, int[] students, boolean[] used, int at, int cost) {
        if (at == seats.length) {
            return cost;
        }
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < students.length; i++) {
            if (!used[i]) {
                used[i] = true;
                best = Math.min(best, bestMoves(seats, students, used, at + 1,
                        cost + Math.abs(seats[at] - students[i])));
                used[i] = false;
            }
        }
        return best;
    }

    private static int bruteEnergy(int[][] tasks) {
        return bestEnergy(tasks, new boolean[tasks.length], 0, 0, 0);
    }

    private static int bestEnergy(int[][] tasks, boolean[] used, int at, long spent, long needed) {
        if (at == tasks.length) {
            return (int) needed;
        }
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < tasks.length; i++) {
            if (!used[i]) {
                used[i] = true;
                long raised = Math.max(needed, spent + tasks[i][1]);
                best = Math.min(best, bestEnergy(tasks, used, at + 1, spent + tasks[i][0], raised));
                used[i] = false;
            }
        }
        return best;
    }
}
