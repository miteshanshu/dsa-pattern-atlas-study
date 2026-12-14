package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalOrderPracticeTest {

    @Test
    void theFirstGroupingExample() {
        assertEquals(2, Q2580.countWays(new int[][] {{6, 10}, {5, 15}}));
        assertEquals(2, Q2580.brute(new int[][] {{6, 10}, {5, 15}}));
    }

    @Test
    void theSecondGroupingExample() {
        int[][] ranges = {{1, 3}, {10, 20}, {2, 5}, {4, 8}};
        assertEquals(4, Q2580.countWays(ranges));
        assertEquals(4, Q2580.brute(ranges));
    }

    @Test
    void theThirdGroupingExample() {
        int[][] ranges = {{1, 3}, {10, 20}};
        assertEquals(4, Q2580.countWays(ranges));
        assertEquals(4, Q2580.brute(ranges));
    }

    @Test
    void aSingleRangeHasTwoGroupings() {
        assertEquals(2, Q2580.countWays(new int[][] {{1, 5}}));
        assertEquals(2, Q2580.brute(new int[][] {{1, 5}}));
    }

    @Test
    void touchingRangesBelongTogether() {
        int[][] ranges = {{1, 3}, {3, 5}};
        assertEquals(2, Q2580.countWays(ranges));
        assertEquals(2, Q2580.brute(ranges));
    }

    @Test
    void randomGroupingsAgreeWithTheSearch() {
        Random random = new Random(2202);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(5);
            int[][] ranges = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(8);
                ranges[i] = new int[] {start, start + random.nextInt(4)};
            }
            assertEquals(Q2580.countWays(ranges), Q2580.brute(ranges));
        }
    }

    @Test
    void theFirstFloorExample() {
        assertEquals(3, Q2274.maxConsecutive(2, 9, new int[] {4, 6}));
        assertEquals(3, Q2274.brute(2, 9, new int[] {4, 6}));
    }

    @Test
    void theSecondFloorExample() {
        assertEquals(0, Q2274.maxConsecutive(6, 8, new int[] {7, 6, 8}));
        assertEquals(0, Q2274.brute(6, 8, new int[] {7, 6, 8}));
    }

    @Test
    void aSpecialFloorAtEachEndLeavesTheMiddle() {
        assertEquals(8, Q2274.maxConsecutive(1, 10, new int[] {1, 10}));
        assertEquals(8, Q2274.brute(1, 10, new int[] {1, 10}));
    }

    @Test
    void noSpecialFloorsLeaveTheWholeRange() {
        assertEquals(5, Q2274.maxConsecutive(3, 7, new int[] {}));
        assertEquals(5, Q2274.brute(3, 7, new int[] {}));
    }

    @Test
    void randomFloorCasesAgreeWithTheMarking() {
        Random random = new Random(2202);
        for (int trial = 0; trial < 100; trial++) {
            int bottom = 1 + random.nextInt(5);
            int top = bottom + random.nextInt(12);
            int count = random.nextInt(Math.min(4, top - bottom + 1) + 1);
            java.util.List<Integer> floors = new java.util.ArrayList<>();
            while (floors.size() < count) {
                int floor = bottom + random.nextInt(top - bottom + 1);
                if (!floors.contains(floor)) {
                    floors.add(floor);
                }
            }
            int[] special = floors.stream().mapToInt(Integer::intValue).toArray();
            assertEquals(Q2274.maxConsecutive(bottom, top, special), Q2274.brute(bottom, top, special));
        }
    }
}
