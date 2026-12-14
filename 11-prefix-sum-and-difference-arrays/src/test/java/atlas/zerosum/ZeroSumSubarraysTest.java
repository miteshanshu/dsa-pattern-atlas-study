package atlas.zerosum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ZeroSumSubarraysTest {
    @Test
    void zeroSumOnTheLessonArrayAndSmallCases() {
        assertEquals(3, ZeroSumSubarrays.countZeroSum(new int[] {1, -1, 2, -2, 3}));
        assertEquals(2, ZeroSumSubarrays.countZeroSum(new int[] {1, -1, 1}));
        assertEquals(1, ZeroSumSubarrays.countZeroSum(new int[] {0}));
        assertEquals(6, ZeroSumSubarrays.countZeroSum(new int[] {0, 0, 0}));
        assertEquals(0, ZeroSumSubarrays.countZeroSum(new int[] {1, 2, 3}));
        assertEquals(0, ZeroSumSubarrays.countZeroSum(new int[0]));
    }

    @Test
    void nullChecksAndEmptyTree() {
        assertThrows(NullPointerException.class, () -> ZeroSumSubarrays.countZeroSum(null));
        assertThrows(NullPointerException.class, () -> ZeroSumSubarrays.goodPairs(null));
        assertThrows(NullPointerException.class, () -> ZeroSumSubarrays.countBadPairs(null));
        assertEquals(0, ZeroSumSubarrays.countPaths(null, 5));
        assertEquals(1, ZeroSumSubarrays.countPaths(new TreeNode(5), 5));
        assertEquals(0, ZeroSumSubarrays.countPaths(new TreeNode(5), 4));
    }

    @Test
    void zeroSumMatchesTheDirectRuns() {
        Random rnd = new Random(2801);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(13);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(7) - 3;
            assertEquals(ZeroSumOracle.countZeroSum(a), ZeroSumSubarrays.countZeroSum(a));
        }
    }

    @Test
    void goodPairsMatchTheDirectPairs() {
        Random rnd = new Random(2802);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(20);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(10);
            assertEquals(ZeroSumOracle.goodPairs(nums), ZeroSumSubarrays.goodPairs(nums));
        }
    }

    @Test
    void badPairsMatchTheDirectPairs() {
        Random rnd = new Random(2803);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(30);
            assertEquals(ZeroSumOracle.countBadPairs(nums), ZeroSumSubarrays.countBadPairs(nums));
        }
    }

    @Test
    void pathSumMatchesTheDirectWalks() {
        Random rnd = new Random(2804);
        for (int round = 0; round < 3000; round++) {
            TreeNode root = randomTree(rnd, rnd.nextInt(11));
            int target = rnd.nextInt(9) - 4;
            assertEquals(ZeroSumOracle.countPaths(root, target), ZeroSumSubarrays.countPaths(root, target));
        }
    }

    @Test
    void longSumsStayLongAndTheInputIsNotChanged() {
        int m = Integer.MAX_VALUE;
        assertEquals(2, ZeroSumSubarrays.countZeroSum(new int[] {m, m, -m, -m}));
        assertEquals(1, ZeroSumSubarrays.goodPairs(new int[] {m, m}));
        assertEquals(1, ZeroSumSubarrays.countBadPairs(new int[] {1000000000, 1000000000}));
        TreeNode tall = TreeNode.fromLevelOrder(1000000000, 1000000000);
        assertEquals(2, ZeroSumSubarrays.countPaths(tall, 1000000000));
        int[] a = {1, -1, 2, -2, 3};
        ZeroSumSubarrays.countZeroSum(a);
        ZeroSumSubarrays.goodPairs(a);
        ZeroSumSubarrays.countBadPairs(a);
        assertArrayEquals(new int[] {1, -1, 2, -2, 3}, a);
    }

    private static TreeNode randomTree(Random rnd, int nodes) {
        if (nodes == 0) return null;
        TreeNode root = new TreeNode(rnd.nextInt(7) - 3);
        List<TreeNode> open = new ArrayList<>();
        open.add(root);
        int made = 1;
        while (made < nodes) {
            TreeNode node = open.remove(rnd.nextInt(open.size()));
            node.left = new TreeNode(rnd.nextInt(7) - 3);
            open.add(node.left);
            made++;
            if (made < nodes) {
                node.right = new TreeNode(rnd.nextInt(7) - 3);
                open.add(node.right);
                made++;
            }
        }
        return root;
    }
}
