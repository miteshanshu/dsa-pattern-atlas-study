package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ArrowsPracticeTest {

    @Test
    void theOwnProblemMatchesItsStatementExample() {
        int[][] points = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        assertEquals(2, Q452.findMinArrowShots(points));
        assertEquals(2, Arrows.minArrowsByChain(points));
        assertEquals(2, Arrows.brute(points));
    }

    @Test
    void theOwnProblemNeedsOneArrowForOneBalloon() {
        assertEquals(1, Q452.findMinArrowShots(new int[][] {{1, 2}}));
    }

    @Test
    void theOwnProblemAgreesWithTheSearchOnRandomSets() {
        Random random = new Random(2120);
        for (int trial = 0; trial < 100; trial++) {
            int count = 1 + random.nextInt(4);
            int[][] points = new int[count][2];
            for (int i = 0; i < count; i++) {
                int a = random.nextInt(7);
                points[i] = new int[] {a, a + random.nextInt(3)};
            }
            assertEquals(Arrows.brute(points), Q452.findMinArrowShots(points));
        }
    }

    @Test
    void theFirstEventExampleTakesTwoEvents() {
        int[][] events = {{1, 3, 2}, {4, 5, 2}, {2, 4, 3}};
        assertEquals(4, Q2054.maxTwoEvents(events));
        assertEquals(4, Q2054.brute(events));
    }

    @Test
    void theSecondEventExampleTakesOneEvent() {
        int[][] events = {{1, 3, 2}, {4, 5, 2}, {1, 5, 5}};
        assertEquals(5, Q2054.maxTwoEvents(events));
        assertEquals(5, Q2054.brute(events));
    }

    @Test
    void theThirdEventExampleTakesOneOfThreeCopies() {
        int[][] events = {{1, 5, 3}, {1, 5, 3}, {1, 5, 3}};
        assertEquals(3, Q2054.maxTwoEvents(events));
        assertEquals(3, Q2054.brute(events));
    }

    @Test
    void eventsThatTouchStillOverlap() {
        int[][] events = {{1, 2, 5}, {2, 3, 6}};
        assertEquals(6, Q2054.maxTwoEvents(events));
    }

    @Test
    void eventsThatAreApartAreBothTaken() {
        int[][] events = {{1, 2, 5}, {3, 4, 6}};
        assertEquals(11, Q2054.maxTwoEvents(events));
        assertEquals(11, Q2054.brute(events));
    }

    @Test
    void theEventAnswerAgreesWithTheSearchOnRandomInput() {
        Random random = new Random(2120);
        for (int trial = 0; trial < 100; trial++) {
            int count = 1 + random.nextInt(5);
            int[][] events = new int[count][];
            for (int i = 0; i < count; i++) {
                int a = random.nextInt(8);
                events[i] = new int[] {a, a + random.nextInt(3), 1 + random.nextInt(9)};
            }
            assertEquals(Q2054.brute(events), Q2054.maxTwoEvents(events));
        }
    }

    @Test
    void theTapExamplesMatchTheStatement() {
        assertEquals(1, Q1326.minTaps(5, new int[] {3, 4, 1, 1, 0, 0}));
        assertEquals(-1, Q1326.minTaps(3, new int[] {0, 0, 0, 0}));
        assertEquals(3, Q1326.minTaps(7, new int[] {1, 2, 1, 0, 2, 1, 0, 1}));
    }

    @Test
    void theTapAnswerAgreesWithTheSearchOnSmallGardens() {
        Random random = new Random(2120);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(5);
            int[] ranges = new int[n + 1];
            for (int i = 0; i <= n; i++) {
                ranges[i] = random.nextInt(3);
            }
            assertEquals(Q1326.brute(n, ranges), Q1326.minTaps(n, ranges));
        }
    }

    @Test
    void aGapNoTapCanCrossLeavesTheGardenDry() {
        assertEquals(-1, Q1326.minTaps(4, new int[] {0, 1, 0, 0, 0}));
        assertEquals(1, Q1326.minTaps(4, new int[] {0, 0, 5, 0, 0}));
    }
}
