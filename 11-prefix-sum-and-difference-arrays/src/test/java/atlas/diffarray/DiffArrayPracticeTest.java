package atlas.diffarray;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DiffArrayPracticeTest {
    @Test
    void officialExamples() {
        assertTrue(new CoveredRanges().isCovered(new int[][] {{1, 2}, {3, 4}, {5, 6}}, 2, 5));
        assertFalse(new CoveredRanges().isCovered(new int[][] {{1, 10}, {10, 20}}, 21, 21));
        assertTrue(new ZeroArrayTransform().isZeroArray(new int[] {1, 0, 1}, new int[][] {{0, 2}}));
        assertFalse(new ZeroArrayTransform().isZeroArray(new int[] {4, 3, 2, 1}, new int[][] {{1, 3}, {0, 2}}));
        assertEquals(19, new MaxPermutationSum().maxSumRangeQuery(new int[] {1, 2, 3, 4, 5}, new int[][] {{1, 3}, {0, 1}}));
        assertEquals(11, new MaxPermutationSum().maxSumRangeQuery(new int[] {1, 2, 3, 4, 5, 6}, new int[][] {{0, 1}}));
        assertEquals(47, new MaxPermutationSum().maxSumRangeQuery(new int[] {1, 2, 3, 4, 5, 10}, new int[][] {{0, 2}, {1, 3}, {1, 1}}));
    }

    @Test
    void coveredMatchesTheMainClass() {
        Random rnd = new Random(3306);
        for (int round = 0; round < 2000; round++) {
            int m = 1 + rnd.nextInt(8);
            int[][] ranges = new int[m][2];
            for (int i = 0; i < m; i++) {
                int l = 1 + rnd.nextInt(50);
                ranges[i][0] = l;
                ranges[i][1] = l + rnd.nextInt(51 - l);
            }
            int left = 1 + rnd.nextInt(50);
            int right = left + rnd.nextInt(51 - left);
            boolean want = DifferenceArrayOracle.isCovered(ranges, left, right);
            assertEquals(want, DifferenceArray.isCovered(ranges, left, right));
            assertEquals(want, new CoveredRanges().isCovered(ranges, left, right));
        }
    }

    @Test
    void zeroMatchesTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3307);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(8);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(6);
            int m = rnd.nextInt(8);
            int[][] queries = new int[m][2];
            for (int i = 0; i < m; i++) {
                int l = rnd.nextInt(n);
                queries[i][0] = l;
                queries[i][1] = l + rnd.nextInt(n - l);
            }
            boolean want = DifferenceArrayOracle.canZero(nums, queries);
            assertEquals(want, DifferenceArray.canZero(nums, queries));
            assertEquals(want, new ZeroArrayTransform().isZeroArray(nums, queries));
        }
        int n = 100000;
        int[] big = new int[n];
        int[][] q = new int[100000][2];
        Random rnd2 = new Random(33071);
        for (int i = 0; i < n; i++) big[i] = rnd2.nextInt(3);
        for (int i = 0; i < q.length; i++) {
            int l = rnd2.nextInt(n);
            q[i][0] = l;
            q[i][1] = l + rnd2.nextInt(n - l);
        }
        assertEquals(DifferenceArray.canZero(big, q), new ZeroArrayTransform().isZeroArray(big, q));
    }

    @Test
    void maxSumMatchesTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3308);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(8);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(10);
            int m = rnd.nextInt(8);
            int[][] requests = new int[m][2];
            for (int i = 0; i < m; i++) {
                int l = rnd.nextInt(n);
                requests[i][0] = l;
                requests[i][1] = l + rnd.nextInt(n - l);
            }
            int want = DifferenceArrayOracle.maxSumAfterPermutation(nums, requests);
            assertEquals(want, DifferenceArray.maxSumAfterPermutation(nums, requests));
            assertEquals(want, new MaxPermutationSum().maxSumRangeQuery(nums, requests));
        }
        int n = 100000;
        int[] big = new int[n];
        int[][] req = new int[100000][2];
        Random rnd2 = new Random(33081);
        for (int i = 0; i < n; i++) big[i] = rnd2.nextInt(100001);
        for (int i = 0; i < req.length; i++) {
            int l = rnd2.nextInt(n);
            req[i][0] = l;
            req[i][1] = l + rnd2.nextInt(n - l);
        }
        assertEquals(DifferenceArray.maxSumAfterPermutation(big, req), new MaxPermutationSum().maxSumRangeQuery(big, req));
    }
}
