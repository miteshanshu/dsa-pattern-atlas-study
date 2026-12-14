package atlas.longestsum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LongestSubarraySumTest {
    @Test
    void longestOnTheLessonArrayAndSmallCases() {
        assertEquals(5, LongestSubarraySum.longestWithSum(new int[] {2, -1, 4, -3, 1, 5}, 3));
        assertEquals(2, LongestSubarraySum.longestWithSum(new int[] {1, 2, 3}, 3));
        assertEquals(1, LongestSubarraySum.longestWithSum(new int[] {5}, 5));
        assertEquals(0, LongestSubarraySum.longestWithSum(new int[] {1, 2}, 5));
    }

    @Test
    void zeroTargetEmptyArrayAndNull() {
        assertEquals(3, LongestSubarraySum.longestWithSum(new int[] {0, 0, 0}, 0));
        assertEquals(0, LongestSubarraySum.longestWithSum(new int[0], 0));
        assertThrows(NullPointerException.class, () -> LongestSubarraySum.longestWithSum(null, 1));
        assertThrows(NullPointerException.class, () -> LongestSubarraySum.answerLimitedSumQueries(null, new int[] {1}));
        assertThrows(NullPointerException.class, () -> LongestSubarraySum.longestWellPerforming(null));
        assertThrows(NullPointerException.class, () -> LongestSubarraySum.countMedianK(null, 1));
    }

    @Test
    void longestMatchesTheDirectWindows() {
        Random rnd = new Random(2701);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(13);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(7) - 3;
            long k = rnd.nextInt(9) - 4;
            assertEquals(LongestSubarrayOracle.longestWithSum(a, k), LongestSubarraySum.longestWithSum(a, k));
        }
    }

    @Test
    void limitedSumQueriesOfficialExamplesAndSubsets() {
        assertArrayEquals(new int[] {2, 3, 4}, LongestSubarraySum.answerLimitedSumQueries(new int[] {4, 5, 2, 1}, new int[] {3, 10, 21}));
        assertArrayEquals(new int[] {0}, LongestSubarraySum.answerLimitedSumQueries(new int[] {2, 3, 4, 5}, new int[] {1}));
        Random rnd = new Random(2702);
        for (int round = 0; round < 2000; round++) {
            int n = rnd.nextInt(11);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(20);
            int[] queries = new int[1 + rnd.nextInt(4)];
            for (int q = 0; q < queries.length; q++) queries[q] = rnd.nextInt(61);
            assertArrayEquals(LongestSubarrayOracle.answerLimitedSumQueries(nums, queries), LongestSubarraySum.answerLimitedSumQueries(nums, queries));
        }
    }

    @Test
    void wellPerformingOfficialExamplesAndIntervals() {
        assertEquals(3, LongestSubarraySum.longestWellPerforming(new int[] {9, 9, 6, 0, 6, 6, 9}));
        assertEquals(0, LongestSubarraySum.longestWellPerforming(new int[] {6, 6, 6}));
        assertEquals(1, LongestSubarraySum.longestWellPerforming(new int[] {9}));
        Random rnd = new Random(2703);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(13);
            int[] hours = new int[n];
            for (int i = 0; i < n; i++) hours[i] = rnd.nextInt(17);
            assertEquals(LongestSubarrayOracle.longestWellPerforming(hours), LongestSubarraySum.longestWellPerforming(hours));
        }
    }

    @Test
    void medianKOfficialExamplesAndSortedWindows() {
        assertEquals(3, LongestSubarraySum.countMedianK(new int[] {3, 2, 1, 4, 5}, 4));
        assertEquals(1, LongestSubarraySum.countMedianK(new int[] {2, 3, 1}, 3));
        assertEquals(0, LongestSubarraySum.countMedianK(new int[] {2, 3, 1}, 4));
        Random rnd = new Random(2704);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(9);
            int[] perm = new int[n];
            for (int i = 0; i < n; i++) perm[i] = i + 1;
            for (int i = n - 1; i > 0; i--) {
                int j = rnd.nextInt(i + 1);
                int t = perm[i]; perm[i] = perm[j]; perm[j] = t;
            }
            int k = 1 + rnd.nextInt(n);
            assertEquals(LongestSubarrayOracle.countMedianK(perm, k), LongestSubarraySum.countMedianK(perm, k));
        }
    }

    @Test
    void longSumsStayLongAndTheInputIsNotChanged() {
        int m = Integer.MAX_VALUE;
        assertEquals(3, LongestSubarraySum.longestWithSum(new int[] {m, m, m}, 3L * m));
        assertEquals(4, LongestSubarraySum.longestWithSum(new int[] {m, -m, m, m}, 2L * m));
        int[] a = {2, -1, 4, -3, 1, 5};
        LongestSubarraySum.longestWithSum(a, 3);
        int[] q = {3, 10, 21};
        LongestSubarraySum.answerLimitedSumQueries(a, q);
        LongestSubarraySum.longestWellPerforming(a);
        int[] perm = {3, 2, 1, 4, 5};
        LongestSubarraySum.countMedianK(perm, 4);
        assertArrayEquals(new int[] {2, -1, 4, -3, 1, 5}, a);
        assertArrayEquals(new int[] {3, 10, 21}, q);
        assertArrayEquals(new int[] {3, 2, 1, 4, 5}, perm);
    }
}
