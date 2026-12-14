package atlas.divisible;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DivisiblePracticeTest {
    @Test
    void officialExamples() {
        assertEquals(7, new SubarraySumsDivisible().subarraysDivByK(new int[] {4, 5, 0, -2, -3, 1}, 5));
        assertEquals(0, new SubarraySumsDivisible().subarraysDivByK(new int[] {5}, 9));
        assertTrue(new ContinuousSubarray().checkSubarraySum(new int[] {23, 2, 4, 6, 7}, 6));
        assertTrue(new ContinuousSubarray().checkSubarraySum(new int[] {23, 2, 6, 4, 7}, 6));
        assertFalse(new ContinuousSubarray().checkSubarraySum(new int[] {23, 2, 6, 4, 7}, 13));
        assertEquals(1, new MinRemoval().minSubarray(new int[] {3, 1, 4, 2}, 6));
        assertEquals(2, new MinRemoval().minSubarray(new int[] {6, 3, 5, 2}, 9));
        assertEquals(0, new MinRemoval().minSubarray(new int[] {1, 2, 3}, 3));
    }

    @Test
    void subarraysDivByKMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(2905);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(21) - 10;
            int k = 2 + rnd.nextInt(8);
            long want = DivisibleOracle.countDivisible(nums, k);
            assertEquals(want, DivisibleSubarrays.countDivisible(nums, k));
            assertEquals((int) want, new SubarraySumsDivisible().subarraysDivByK(nums, k));
        }
        int[] big = new int[30000];
        for (int i = 0; i < big.length; i++) big[i] = i % 7 - 3;
        assertEquals(DivisibleSubarrays.countDivisible(big, 7), new SubarraySumsDivisible().subarraysDivByK(big, 7));
    }

    @Test
    void checkSubarraySumMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(2906);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(10);
            int k = 1 + rnd.nextInt(9);
            boolean want = DivisibleOracle.hasGoodSubarray(nums, k);
            assertEquals(want, DivisibleSubarrays.hasGoodSubarray(nums, k));
            assertEquals(want, new ContinuousSubarray().checkSubarraySum(nums, k));
        }
        int[] big = new int[100000];
        java.util.Arrays.fill(big, 1000000000);
        assertEquals(DivisibleSubarrays.hasGoodSubarray(big, 2147483647), new ContinuousSubarray().checkSubarraySum(big, 2147483647));
        assertTrue(new ContinuousSubarray().checkSubarraySum(new int[] {0, 0}, 1));
    }

    @Test
    void minSubarrayMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(2907);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(9);
            int p = 1 + rnd.nextInt(9);
            int want = DivisibleOracle.minRemoval(nums, p);
            assertEquals(want, DivisibleSubarrays.minRemoval(nums, p));
            assertEquals(want, new MinRemoval().minSubarray(nums, p));
        }
        int[] big = new int[100000];
        java.util.Arrays.fill(big, 1000000000);
        assertEquals(0, DivisibleSubarrays.minRemoval(big, 1000000000));
        assertEquals(0, new MinRemoval().minSubarray(big, 1000000000));
        assertEquals(-1, new MinRemoval().minSubarray(new int[] {1}, 2));
    }
}
