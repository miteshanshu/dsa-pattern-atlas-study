package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BestCandidatePracticeTest {

    @Test
    void thePassRatioLessonCase() {
        int[][] classes = {{1, 2}, {3, 5}, {2, 2}};
        assertEquals(0.78333, Q1792.maxAverageRatio(classes, 2), 1e-5);
        assertEquals(Q1792.maxAverageRatio(classes, 2), Q1792.brute(classes, 2), 1e-9);
    }

    @Test
    void theOfficialPassRatioExamples() {
        assertEquals(0.78333, Q1792.maxAverageRatio(new int[][] {{1, 2}, {3, 5}, {2, 2}}, 2), 1e-5);
        int[][] four = {{2, 4}, {3, 9}, {4, 5}, {2, 10}};
        assertEquals(0.53485, Q1792.maxAverageRatio(four, 4), 1e-5);
        assertEquals(Q1792.maxAverageRatio(four, 4), Q1792.brute(four, 4), 1e-9);
    }

    @Test
    void theOfficialSeatExample() {
        String[] operations = {"reserve", "reserve", "unreserve", "reserve", "reserve", "reserve", "reserve",
            "unreserve"};
        int[] arguments = {0, 0, 2, 0, 0, 0, 0, 5};
        assertArrayEquals(new int[] {1, 2, -1, 2, 3, 4, 5, -1}, Q1845.simulate(5, operations, arguments));
        assertArrayEquals(Q1845.simulate(5, operations, arguments), Q1845.brute(5, operations, arguments));
    }

    @Test
    void thePassRatioSecondCase() {
        int[][] classes = {{2, 4}, {3, 9}, {4, 5}};
        assertEquals(0.57778, Q1792.maxAverageRatio(classes, 1), 1e-5);
        assertEquals(Q1792.maxAverageRatio(classes, 1), Q1792.brute(classes, 1), 1e-9);
    }

    @Test
    void oneClassTakesEveryStudent() {
        int[][] classes = {{1, 3}};
        assertEquals(0.5, Q1792.maxAverageRatio(classes, 1), 1e-9);
        assertEquals(0.75, Q1792.maxAverageRatio(classes, 5), 1e-9);
    }

    @Test
    void aFinishedClassCannotImprove() {
        int[][] classes = {{2, 2}, {1, 5}};
        assertEquals(0.75, Q1792.maxAverageRatio(classes, 3), 1e-9);
        assertEquals(0.75, Q1792.brute(classes, 3), 1e-9);
    }

    @Test
    void noExtraStudentsKeepsTheAverage() {
        int[][] classes = {{1, 2}, {3, 5}};
        assertEquals(0.55, Q1792.maxAverageRatio(classes, 0), 1e-9);
        assertEquals(0.55, Q1792.brute(classes, 0), 1e-9);
    }

    @Test
    void randomPassRatioCasesAgreeWithTheSearch() {
        Random random = new Random(2123);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(4);
            int[][] classes = new int[n][];
            for (int i = 0; i < n; i++) {
                int total = 1 + random.nextInt(6);
                classes[i] = new int[] {random.nextInt(total + 1), total};
            }
            int extra = random.nextInt(4);
            assertEquals(Q1792.maxAverageRatio(classes, extra), Q1792.brute(classes, extra), 1e-9);
        }
    }

    @Test
    void theSeatLessonCase() {
        String[] operations = {"reserve", "reserve", "unreserve", "reserve", "reserve"};
        int[] arguments = {0, 0, 2, 0, 0};
        assertArrayEquals(new int[] {1, 2, -1, 2, 3}, Q1845.simulate(3, operations, arguments));
        assertArrayEquals(Q1845.simulate(3, operations, arguments), Q1845.brute(3, operations, arguments));
    }

    @Test
    void aReleasedSeatIsHandedOutAgain() {
        String[] operations = {"reserve", "reserve", "unreserve", "unreserve", "reserve", "reserve"};
        int[] arguments = {0, 0, 1, 2, 0, 0};
        assertArrayEquals(new int[] {1, 2, -1, -1, 1, 2}, Q1845.simulate(2, operations, arguments));
        assertArrayEquals(Q1845.simulate(2, operations, arguments), Q1845.brute(2, operations, arguments));
    }

    @Test
    void aFullTheatreReturnsMinusOne() {
        String[] operations = {"reserve", "reserve", "reserve"};
        int[] arguments = {0, 0, 0};
        assertArrayEquals(new int[] {1, 2, -1}, Q1845.simulate(2, operations, arguments));
    }

    @Test
    void theSmallestSeatWinsAfterAnUnreserve() {
        String[] operations = {"reserve", "reserve", "reserve", "unreserve", "reserve"};
        int[] arguments = {0, 0, 0, 1, 0};
        assertArrayEquals(new int[] {1, 2, 3, -1, 1}, Q1845.simulate(3, operations, arguments));
        assertArrayEquals(Q1845.simulate(3, operations, arguments), Q1845.brute(3, operations, arguments));
    }

    @Test
    void randomSeatCasesAgreeWithTheScan() {
        Random random = new Random(2123);
        for (int trial = 0; trial < 100; trial++) {
            int seats = 1 + random.nextInt(4);
            int steps = 1 + random.nextInt(8);
            String[] operations = new String[steps];
            int[] arguments = new int[steps];
            boolean[] taken = new boolean[seats + 1];
            int free = seats;
            for (int i = 0; i < steps; i++) {
                boolean release = free < seats && random.nextBoolean();
                if (release) {
                    int pick = -1;
                    while (pick < 0) {
                        int seat = 1 + random.nextInt(seats);
                        if (taken[seat]) {
                            pick = seat;
                        }
                    }
                    taken[pick] = false;
                    free++;
                    operations[i] = "unreserve";
                    arguments[i] = pick;
                } else {
                    operations[i] = "reserve";
                    arguments[i] = 0;
                    if (free > 0) {
                        for (int seat = 1; seat <= seats; seat++) {
                            if (!taken[seat]) {
                                taken[seat] = true;
                                free--;
                                break;
                            }
                        }
                    }
                }
            }
            assertArrayEquals(Q1845.simulate(seats, operations, arguments),
                    Q1845.brute(seats, operations, arguments));
        }
    }
}
