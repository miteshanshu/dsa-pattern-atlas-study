package atlas.diffarray;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DifferenceArrayTest {
    @Test
    void ledgerExampleMatchesHand() {
        int[][] updates = {{0, 2, 3}, {1, 4, 1}, {3, 5, 2}};
        assertArrayEquals(new long[] {3, 4, 4, 3, 3, 2}, DifferenceArray.applyUpdates(6, updates));
        assertArrayEquals(new long[0], DifferenceArray.applyUpdates(0, new int[0][]));
        assertArrayEquals(new long[] {0, 0, 0}, DifferenceArray.applyUpdates(3, new int[0][]));
    }

    @Test
    void updatesMatchDirectMarksOnRandomBatches() {
        Random rnd = new Random(3301);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(10);
            int m = rnd.nextInt(12);
            int[][] updates = new int[m][3];
            for (int i = 0; i < m; i++) {
                int l = rnd.nextInt(n), r = l + rnd.nextInt(n - l);
                updates[i][0] = l;
                updates[i][1] = r;
                updates[i][2] = rnd.nextInt(21) - 10;
            }
            assertArrayEquals(DifferenceArrayOracle.applyUpdates(n, updates), DifferenceArray.applyUpdates(n, updates));
        }
    }

    @Test
    void validationRejectsBadInput() {
        assertThrows(NullPointerException.class, () -> DifferenceArray.applyUpdates(3, null));
        assertThrows(IllegalArgumentException.class, () -> DifferenceArray.applyUpdates(-1, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> DifferenceArray.applyUpdates(3, new int[][] {{0, 2}}));
        assertThrows(IllegalArgumentException.class, () -> DifferenceArray.applyUpdates(3, new int[][] {{-1, 1, 5}}));
        assertThrows(IllegalArgumentException.class, () -> DifferenceArray.applyUpdates(3, new int[][] {{2, 1, 5}}));
        assertThrows(IllegalArgumentException.class, () -> DifferenceArray.applyUpdates(3, new int[][] {{0, 3, 5}}));
        assertThrows(IllegalArgumentException.class, () -> DifferenceArray.coverages(3, new int[][] {{0, 1, 2}}));
    }

    @Test
    void coveragesMatchDirectWalks() {
        Random rnd = new Random(3302);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(9);
            int m = rnd.nextInt(10);
            int[][] ranges = new int[m][2];
            for (int i = 0; i < m; i++) {
                int l = rnd.nextInt(n);
                ranges[i][0] = l;
                ranges[i][1] = l + rnd.nextInt(n - l);
            }
            assertArrayEquals(DifferenceArrayOracle.coverages(n, ranges), DifferenceArray.coverages(n, ranges));
        }
    }

    @Test
    void coveredMatchesOracle() {
        Random rnd = new Random(3303);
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
            assertEquals(DifferenceArrayOracle.isCovered(ranges, left, right), DifferenceArray.isCovered(ranges, left, right));
        }
    }

    @Test
    void canZeroMatchesOracle() {
        Random rnd = new Random(3304);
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
            assertEquals(DifferenceArrayOracle.canZero(nums, queries), DifferenceArray.canZero(nums, queries));
        }
    }

    @Test
    void maxSumMatchesOracle() {
        Random rnd = new Random(3305);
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
            assertEquals(DifferenceArrayOracle.maxSumAfterPermutation(nums, requests), DifferenceArray.maxSumAfterPermutation(nums, requests));
        }
    }
}
