package atlas.longestsum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LongestSubarrayPracticeTest {
    @Test
    void officialExamples() {
        assertArrayEquals(new int[] {2, 3, 4}, new LimitedSumQueries().answerQueries(new int[] {4, 5, 2, 1}, new int[] {3, 10, 21}));
        assertArrayEquals(new int[] {0}, new LimitedSumQueries().answerQueries(new int[] {2, 3, 4, 5}, new int[] {1}));
        assertEquals(3, new WellPerformingIntervals().longestWPI(new int[] {9, 9, 6, 0, 6, 6, 9}));
        assertEquals(0, new WellPerformingIntervals().longestWPI(new int[] {6, 6, 6}));
        assertEquals(3, new MedianKSubarrays().countSubarrays(new int[] {3, 2, 1, 4, 5}, 4));
        assertEquals(1, new MedianKSubarrays().countSubarrays(new int[] {2, 3, 1}, 3));
    }

    @Test
    void limitedSumQueriesMatchTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2705);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(10);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(20);
            int[] queries = new int[1 + rnd.nextInt(4)];
            for (int q = 0; q < queries.length; q++) queries[q] = rnd.nextInt(61);
            int[] want = LongestSubarrayOracle.answerLimitedSumQueries(nums, queries);
            assertArrayEquals(want, LongestSubarraySum.answerLimitedSumQueries(nums, queries));
            assertArrayEquals(want, new LimitedSumQueries().answerQueries(nums, queries));
        }
        int[] ones = new int[1000];
        java.util.Arrays.fill(ones, 1);
        assertArrayEquals(new int[] {1000, 500, 0}, new LimitedSumQueries().answerQueries(ones, new int[] {1000, 500, 0}));
        assertArrayEquals(new int[] {1000, 500, 0}, LongestSubarraySum.answerLimitedSumQueries(ones, new int[] {1000, 500, 0}));
    }

    @Test
    void wellPerformingMatchesTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2706);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(13);
            int[] hours = new int[n];
            for (int i = 0; i < n; i++) hours[i] = rnd.nextInt(17);
            int want = LongestSubarrayOracle.longestWellPerforming(hours);
            assertEquals(want, LongestSubarraySum.longestWellPerforming(hours));
            assertEquals(want, new WellPerformingIntervals().longestWPI(hours));
        }
        int[] nines = new int[10000];
        java.util.Arrays.fill(nines, 9);
        assertEquals(10000, new WellPerformingIntervals().longestWPI(nines));
        int[] sixes = new int[10000];
        java.util.Arrays.fill(sixes, 6);
        assertEquals(0, new WellPerformingIntervals().longestWPI(sixes));
    }

    @Test
    void medianKMatchesTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2707);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(9);
            int[] perm = new int[n];
            for (int i = 0; i < n; i++) perm[i] = i + 1;
            for (int i = n - 1; i > 0; i--) {
                int j = rnd.nextInt(i + 1);
                int t = perm[i]; perm[i] = perm[j]; perm[j] = t;
            }
            int k = 1 + rnd.nextInt(n);
            int want = LongestSubarrayOracle.countMedianK(perm, k);
            assertEquals(want, LongestSubarraySum.countMedianK(perm, k));
            assertEquals(want, new MedianKSubarrays().countSubarrays(perm, k));
        }
        int[] big = new int[100000];
        for (int i = 0; i < 100000; i++) big[i] = i + 1;
        assertEquals(LongestSubarraySum.countMedianK(big, 50000), new MedianKSubarrays().countSubarrays(big, 50000));
        assertEquals(1, new MedianKSubarrays().countSubarrays(new int[] {1}, 1));
    }
}
