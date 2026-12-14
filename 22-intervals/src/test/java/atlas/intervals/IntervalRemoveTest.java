package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalRemoveTest {

    @Test
    void theLessonKeepsTwoOfFour() {
        int[][] lesson = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        assertEquals(2, IntervalRemove.maxKeep(lesson));
        assertEquals(2, IntervalRemove.removeCount(lesson));
        assertEquals(2, IntervalRemove.maxKeepBrute(lesson));
    }

    @Test
    void intervalsThatShareAPointCannotBothStay() {
        int[][] touching = {{1, 2}, {2, 3}};
        assertEquals(1, IntervalRemove.maxKeep(touching));
        assertEquals(1, IntervalRemove.removeCount(touching));
    }

    @Test
    void apartIntervalsAllStay() {
        int[][] apart = {{1, 2}, {4, 5}, {7, 8}};
        assertEquals(3, IntervalRemove.maxKeep(apart));
        assertEquals(0, IntervalRemove.removeCount(apart));
    }

    @Test
    void threeCopiesKeepOne() {
        int[][] same = {{1, 3}, {1, 3}, {1, 3}};
        assertEquals(1, IntervalRemove.maxKeep(same));
        assertEquals(2, IntervalRemove.removeCount(same));
    }

    @Test
    void nestedIntervalsKeepTwo() {
        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        assertEquals(2, IntervalRemove.maxKeep(nested));
        assertEquals(1, IntervalRemove.removeCount(nested));
        assertEquals(2, IntervalRemove.maxKeepBrute(nested));
    }

    @Test
    void anEmptyListKeepsNothing() {
        assertEquals(0, IntervalRemove.maxKeep(new int[][] {}));
        assertEquals(0, IntervalRemove.removeCount(new int[][] {}));
    }

    @Test
    void theWeightedReadingAgreesWithTheScan() {
        int[][] weighted = {{1, 3}, {2, 5}, {4, 6}, {6, 9}};
        int[] weight = {5, 6, 5, 4};
        assertEquals(IntervalRemove.maxWeightByScan(weighted, weight, false),
                IntervalRemove.maxWeight(weighted, weight, false));
        assertEquals(IntervalRemove.maxWeightByScan(weighted, weight, true),
                IntervalRemove.maxWeight(weighted, weight, true));
    }

    @Test
    void theBoundaryDecidesTheWeightedAnswer() {
        int[][] pair = {{1, 2}, {2, 3}};
        int[] weight = {1, 1};
        assertEquals(1, IntervalRemove.maxWeight(pair, weight, false));
        assertEquals(2, IntervalRemove.maxWeight(pair, weight, true));
    }

    @Test
    void theBudgetLimitsTheWeightedAnswer() {
        int[][] weighted = {{1, 3}, {2, 5}, {4, 6}, {6, 9}};
        int[] weight = {5, 6, 5, 4};
        assertEquals(6, IntervalRemove.maxWeightAtMost(weighted, weight, 1));
        assertEquals(IntervalRemove.maxWeight(weighted, weight, false),
                IntervalRemove.maxWeightAtMost(weighted, weight, 4));
    }

    @Test
    void theSubsetReadingAgreesOnEverySmallCase() {
        int[][] pool = {{0, 1}, {1, 2}, {2, 3}, {0, 3}, {4, 6}};
        for (int i = 0; i < pool.length; i++) {
            for (int j = 0; j < pool.length; j++) {
                for (int k = 0; k < pool.length; k++) {
                    int[][] cases = {pool[i], pool[j], pool[k]};
                    assertEquals(IntervalRemove.maxKeepBrute(cases), IntervalRemove.maxKeep(cases));
                }
            }
        }
    }

    @Test
    void twoHundredRandomCollectionsAgree() {
        Random random = new Random(2205);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            assertEquals(IntervalRemove.maxKeepBrute(cases), IntervalRemove.maxKeep(cases));
        }
    }

    @Test
    void theKeptCountAndTheRemovedCountAddUp() {
        Random random = new Random(2206);
        for (int i = 0; i < 100; i++) {
            int[][] cases = randomCases(random);
            assertEquals(cases.length, IntervalRemove.maxKeep(cases) + IntervalRemove.removeCount(cases));
        }
    }

    @Test
    void theInputListIsLeftAlone() {
        int[][] lesson = {{1, 3}, {2, 2}};
        int[][] copy = {{1, 3}, {2, 2}};
        IntervalRemove.maxKeep(lesson);
        assertEquals(copy.length, lesson.length);
        assertEquals(1, lesson[0][0]);
        assertEquals(3, lesson[0][1]);
        assertEquals(2, lesson[1][0]);
        assertEquals(2, lesson[1][1]);
    }

    private static int[][] randomCases(Random random) {
        int count = 1 + random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(9);
            cases[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return cases;
    }
}
