package atlas.subarraysum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubarraySumCountsTest {
    @Test
    void countOnTheLessonArrayAndOfficialExamples() {
        assertEquals(4, SubarraySumCounts.countWithSum(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7));
        assertEquals(2, SubarraySumCounts.countWithSum(new int[] {1, 1, 1}, 2));
        assertEquals(2, SubarraySumCounts.countWithSum(new int[] {1, 2, 3}, 3));
    }

    @Test
    void zeroTargetEmptyArrayAndNull() {
        assertEquals(6, SubarraySumCounts.countWithSum(new int[] {0, 0, 0}, 0));
        assertEquals(0, SubarraySumCounts.countWithSum(new int[0], 0));
        assertEquals(1, SubarraySumCounts.countWithSum(new int[] {5, -5}, 0));
        assertThrows(NullPointerException.class, () -> SubarraySumCounts.countWithSum(null, 1));
        assertThrows(NullPointerException.class, () -> SubarraySumCounts.oddSumSubarrays(null));
    }

    @Test
    void countMatchesTheDirectWindows() {
        Random rnd = new Random(2601);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(13);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(7) - 3;
            long k = rnd.nextInt(9) - 4;
            assertEquals(SubarraySumOracle.countWithSum(a, k), SubarraySumCounts.countWithSum(a, k));
        }
    }

    @Test
    void oddSumMatchesTheDirectWindows() {
        assertEquals(4, SubarraySumCounts.oddSumSubarrays(new int[] {1, 3, 5}));
        assertEquals(0, SubarraySumCounts.oddSumSubarrays(new int[] {2, 4, 6}));
        assertEquals(16, SubarraySumCounts.oddSumSubarrays(new int[] {1, 2, 3, 4, 5, 6, 7}));
        assertEquals(0, SubarraySumCounts.oddSumSubarrays(new int[0]));
        Random rnd = new Random(2602);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            assertEquals(SubarraySumOracle.oddSumSubarrays(a), SubarraySumCounts.oddSumSubarrays(a));
        }
    }

    @Test
    void nonOverlappingMatchesTheDynamicProgram() {
        assertEquals(2, SubarraySumCounts.maxNonOverlapping(new int[] {1, 1, 1, 1, 1}, 2));
        assertEquals(2, SubarraySumCounts.maxNonOverlapping(new int[] {-1, 3, 5, 1, 4, 2, -9}, 6));
        assertEquals(3, SubarraySumCounts.maxNonOverlapping(new int[] {0, 0, 0}, 0));
        Random rnd = new Random(2603);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(13);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(7) - 3;
            long target = rnd.nextInt(5);
            assertEquals(SubarraySumOracle.maxNonOverlapping(a, target), SubarraySumCounts.maxNonOverlapping(a, target));
        }
    }

    @Test
    void twoWindowsMatchTheDirectPairs() {
        assertEquals(2, SubarraySumCounts.minTwoLengths(new int[] {3, 2, 2, 4, 3}, 3));
        assertEquals(2, SubarraySumCounts.minTwoLengths(new int[] {7, 3, 4, 7}, 7));
        assertEquals(-1, SubarraySumCounts.minTwoLengths(new int[] {4, 3, 2, 6, 2, 3, 4}, 6));
        assertEquals(-1, SubarraySumCounts.minTwoLengths(new int[0], 1));
        Random rnd = new Random(2604);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(7) - 2;
            long target = rnd.nextInt(7) - 2;
            assertEquals(SubarraySumOracle.minTwoLengths(a, target), SubarraySumCounts.minTwoLengths(a, target));
        }
    }

    @Test
    void largeSumsStayLongAndTheInputIsNotChanged() {
        int m = Integer.MAX_VALUE;
        assertEquals(2, SubarraySumCounts.countWithSum(new int[] {m, m, m}, 2L * m));
        assertEquals(1, SubarraySumCounts.countWithSum(new int[] {m, m, m}, 3L * m));
        int[] a = {3, 4, 7, 2, -3, 1, 4, 2};
        SubarraySumCounts.countWithSum(a, 7);
        SubarraySumCounts.oddSumSubarrays(a);
        SubarraySumCounts.maxNonOverlapping(a, 7);
        SubarraySumCounts.minTwoLengths(a, 7);
        assertArrayEquals(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, a);
    }
}
