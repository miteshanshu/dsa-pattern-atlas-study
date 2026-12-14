package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalMergeTest {

    @Test
    void theLessonMergesIntoThreePieces() {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}}, IntervalMerge.merge(lesson));
    }

    @Test
    void aTouchingPairIsOnePiece() {
        int[][] touching = {{1, 2}, {2, 3}, {4, 5}};
        assertArrayEquals(new int[][] {{1, 3}, {4, 5}}, IntervalMerge.merge(touching));
    }

    @Test
    void nestedIntervalsCollapseIntoTheirCover() {
        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        assertArrayEquals(new int[][] {{1, 10}}, IntervalMerge.merge(nested));
    }

    @Test
    void apartIntervalsStayApart() {
        int[][] apart = {{1, 2}, {4, 5}, {7, 8}};
        assertArrayEquals(new int[][] {{1, 2}, {4, 5}, {7, 8}}, IntervalMerge.merge(apart));
    }

    @Test
    void anEmptyListHasNoPieces() {
        assertEquals(0, IntervalMerge.merge(new int[][] {}).length);
        assertEquals(0, IntervalMerge.mergeByRepair(new int[][] {}).length);
        assertEquals(0, IntervalMerge.coveredPoints(new int[][] {}));
    }

    @Test
    void theCoveredPointsCountASharedPointOnce() {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        assertEquals(13, IntervalMerge.coveredPoints(lesson));
        assertEquals(IntervalMerge.coveredPointsByMarking(lesson), IntervalMerge.coveredPoints(lesson));
    }

    @Test
    void theInsertJoinsBothSides() {
        assertArrayEquals(new int[][] {{1, 5}, {6, 9}},
                IntervalMerge.insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5}));
    }

    @Test
    void theInsertSwallowsWhatItCovers() {
        int[][] merged = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        assertArrayEquals(new int[][] {{1, 2}, {3, 10}, {12, 16}}, IntervalMerge.insert(merged, new int[] {4, 8}));
    }

    @Test
    void theInsertAfterEverythingAddsOnePiece() {
        int[][] merged = {{1, 2}, {4, 5}};
        assertArrayEquals(new int[][] {{1, 2}, {4, 5}, {7, 8}}, IntervalMerge.insert(merged, new int[] {7, 8}));
    }

    @Test
    void theDepthOfTheLessonIsTwo() {
        assertEquals(2, IntervalMerge.maxDepth(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}));
        assertEquals(2, IntervalMerge.maxDepth(new int[][] {{1, 10}, {2, 3}, {4, 5}}));
        assertEquals(3, IntervalMerge.maxDepth(new int[][] {{1, 10}, {2, 9}, {3, 8}}));
        assertEquals(0, IntervalMerge.maxDepth(new int[][] {}));
    }

    @Test
    void theRepairReadingAgreesOnEverySmallCase() {
        int[][] pool = {{0, 1}, {1, 2}, {2, 3}, {0, 3}, {4, 6}, {5, 5}};
        for (int i = 0; i < pool.length; i++) {
            for (int j = 0; j < pool.length; j++) {
                for (int k = 0; k < pool.length; k++) {
                    int[][] cases = {pool[i], pool[j], pool[k]};
                    assertArrayEquals(IntervalMerge.mergeByRepair(cases), IntervalMerge.merge(cases));
                    assertEquals(IntervalMerge.coveredPointsByMarking(cases), IntervalMerge.coveredPoints(cases));
                }
            }
        }
    }

    @Test
    void twoHundredRandomCollectionsAgree() {
        Random random = new Random(2203);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            assertArrayEquals(IntervalMerge.mergeByRepair(cases), IntervalMerge.merge(cases));
            assertEquals(IntervalMerge.coveredPointsByMarking(cases), IntervalMerge.coveredPoints(cases));
        }
    }

    @Test
    void theInputListIsLeftAlone() {
        int[][] lesson = {{3, 5}, {1, 4}};
        int[][] copy = {{3, 5}, {1, 4}};
        IntervalMerge.merge(lesson);
        assertArrayEquals(copy, lesson);
    }

    private static int[][] randomCases(Random random) {
        int count = 1 + random.nextInt(6);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(12);
            cases[i] = new int[] {start, start + random.nextInt(4)};
        }
        return cases;
    }
}
