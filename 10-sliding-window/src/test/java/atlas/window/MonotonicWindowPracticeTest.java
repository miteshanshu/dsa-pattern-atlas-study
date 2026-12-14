package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MonotonicWindowPracticeTest {
    @Test void windowMaximumsExamplesAndDirectOracle() {
        var solver = new WindowMaximums();
        assertArrayEquals(new int[] {3, 3, 5, 5, 6, 7}, solver.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3));
        assertArrayEquals(new int[] {1}, solver.maxSlidingWindow(new int[] {1}, 1));
        Random random = new Random(2390);
        for (int test = 0; test < 3000; test++) {
            int[] nums = new int[random.nextInt(15) + 1];
            for (int i = 0; i < nums.length; i++) nums[i] = random.nextInt(9) - 4;
            int k = random.nextInt(nums.length) + 1;
            int[] expected = new int[nums.length - k + 1];
            for (int s = 0; s < expected.length; s++) {
                int best = nums[s];
                for (int i = s; i < s + k; i++) best = Math.max(best, nums[i]);
                expected[s] = best;
            }
            assertArrayEquals(expected, solver.maxSlidingWindow(nums, k));
        }
    }

    @Test void spreadLimitExamplesAndDirectRangeOracle() {
        var solver = new SpreadLimitWindow();
        assertEquals(2, solver.longestSubarray(new int[] {8, 2, 4, 7}, 4));
        assertEquals(4, solver.longestSubarray(new int[] {10, 1, 2, 4, 7, 2}, 5));
        assertEquals(3, solver.longestSubarray(new int[] {4, 2, 2, 2, 4, 4, 2, 2}, 0));
        assertEquals(2, solver.longestSubarray(new int[] {1, 1000000000}, 999999999));
        assertEquals(1, solver.longestSubarray(new int[] {1, 1000000000}, 999999998));
        Random random = new Random(1438);
        for (int test = 0; test < 3000; test++) {
            int[] nums = new int[random.nextInt(14) + 1];
            for (int i = 0; i < nums.length; i++) nums[i] = random.nextInt(8) + 1;
            int limit = random.nextInt(6), best = 0;
            for (int l = 0; l < nums.length; l++) for (int r = l; r < nums.length; r++) {
                int hi = 0, lo = 99;
                for (int i = l; i <= r; i++) { hi = Math.max(hi, nums[i]); lo = Math.min(lo, nums[i]); }
                if (hi - lo <= limit) best = Math.max(best, r - l + 1);
            }
            assertEquals(best, solver.longestSubarray(nums, limit));
        }
    }

    @Test void jumpScoreExamplesLongDpOracleAndLargeReach() {
        var solver = new JumpScoreWindow();
        assertEquals(7, solver.maxResult(new int[] {1, -1, -2, 4, -7, 3}, 2));
        assertEquals(17, solver.maxResult(new int[] {10, -5, -2, 4, 0, 3}, 3));
        assertEquals(0, solver.maxResult(new int[] {1, -5, -20, 4, -1, 3, -6, -3}, 2));
        int[] big = new int[100000];
        Arrays.fill(big, -10000);
        assertEquals(-10000 * 2, solver.maxResult(big, 100000));
        Random random = new Random(1696);
        for (int test = 0; test < 3000; test++) {
            int[] nums = new int[random.nextInt(14) + 1];
            for (int i = 0; i < nums.length; i++) nums[i] = random.nextInt(9) - 4;
            int k = random.nextInt(nums.length + 3) + 1;
            long[] best = new long[nums.length];
            for (int i = 0; i < nums.length; i++) {
                long m = i == 0 ? 0 : Long.MIN_VALUE;
                for (int j = Math.max(0, i - k); j < i; j++) m = Math.max(m, best[j]);
                best[i] = nums[i] + m;
            }
            assertEquals(best[nums.length - 1], solver.maxResult(nums, k));
        }
    }
}
