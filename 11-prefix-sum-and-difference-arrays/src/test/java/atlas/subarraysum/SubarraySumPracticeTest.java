package atlas.subarraysum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubarraySumPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(4, new OddSumSubarrays().numOfSubarrays(new int[] {1, 3, 5}));
        assertEquals(0, new OddSumSubarrays().numOfSubarrays(new int[] {2, 4, 6}));
        assertEquals(16, new OddSumSubarrays().numOfSubarrays(new int[] {1, 2, 3, 4, 5, 6, 7}));
        assertEquals(2, new NonOverlappingSums().maxNonOverlapping(new int[] {1, 1, 1, 1, 1}, 2));
        assertEquals(2, new NonOverlappingSums().maxNonOverlapping(new int[] {-1, 3, 5, 1, 4, 2, -9}, 6));
        assertEquals(2, new TwoTargetWindows().minSumOfLengths(new int[] {3, 2, 2, 4, 3}, 3));
        assertEquals(2, new TwoTargetWindows().minSumOfLengths(new int[] {7, 3, 4, 7}, 7));
        assertEquals(-1, new TwoTargetWindows().minSumOfLengths(new int[] {4, 3, 2, 6, 2, 3, 4}, 6));
    }

    @Test
    void oddSumMatchesTheOracleAndTheLargeCountWraps() {
        Random rnd = new Random(2605);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(100);
            int want = SubarraySumOracle.oddSumSubarrays(a);
            assertEquals(want, SubarraySumCounts.oddSumSubarrays(a));
            assertEquals(want, new OddSumSubarrays().numOfSubarrays(a));
        }
        int[] ones = new int[100000];
        java.util.Arrays.fill(ones, 1);
        long ways = 0;
        for (long len = 1; len <= 100000; len += 2) ways += 100000 - len + 1;
        assertEquals((int) (ways % 1_000_000_007L), new OddSumSubarrays().numOfSubarrays(ones));
        assertEquals((int) (ways % 1_000_000_007L), SubarraySumCounts.oddSumSubarrays(ones));
    }

    @Test
    void nonOverlappingMatchesTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2606);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(13);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(9) - 4;
            int target = rnd.nextInt(6);
            int want = SubarraySumOracle.maxNonOverlapping(a, target);
            assertEquals(want, SubarraySumCounts.maxNonOverlapping(a, target));
            assertEquals(want, new NonOverlappingSums().maxNonOverlapping(a, target));
        }
        int[] ones = new int[100000];
        java.util.Arrays.fill(ones, 1);
        assertEquals(50000, new NonOverlappingSums().maxNonOverlapping(ones, 2));
    }

    @Test
    void twoWindowsMatchTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2607);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(5);
            int target = 1 + rnd.nextInt(8);
            int want = SubarraySumOracle.minTwoLengths(a, target);
            assertEquals(want, SubarraySumCounts.minTwoLengths(a, target));
            assertEquals(want, new TwoTargetWindows().minSumOfLengths(a, target));
        }
        int[] ones = new int[100000];
        java.util.Arrays.fill(ones, 1);
        assertEquals(100000, new TwoTargetWindows().minSumOfLengths(ones, 50000));
        assertEquals(2, new TwoTargetWindows().minSumOfLengths(ones, 1));
    }
}
