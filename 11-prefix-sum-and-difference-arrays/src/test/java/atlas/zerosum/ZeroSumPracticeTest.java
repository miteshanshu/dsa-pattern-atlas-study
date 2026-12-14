package atlas.zerosum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ZeroSumPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(4, new GoodPairs().numIdenticalPairs(new int[] {1, 2, 3, 1, 1, 3}));
        assertEquals(6, new GoodPairs().numIdenticalPairs(new int[] {1, 1, 1, 1}));
        assertEquals(0, new GoodPairs().numIdenticalPairs(new int[] {1, 2, 3}));
        assertEquals(5, new BadPairsCounter().countBadPairs(new int[] {4, 1, 3, 3}));
        assertEquals(0, new BadPairsCounter().countBadPairs(new int[] {1, 2, 3, 4, 5}));
        TreeNode first = TreeNode.fromLevelOrder(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1);
        assertEquals(3, new PathSumCounter().pathSum(first, 8));
        TreeNode second = TreeNode.fromLevelOrder(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1);
        assertEquals(3, new PathSumCounter().pathSum(second, 22));
    }

    @Test
    void goodPairsMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(2805);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(20);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(10);
            int want = ZeroSumOracle.goodPairs(nums);
            assertEquals(want, ZeroSumSubarrays.goodPairs(nums));
            assertEquals(want, new GoodPairs().numIdenticalPairs(nums));
        }
        int[] sevens = new int[100];
        Arrays.fill(sevens, 7);
        assertEquals(4950, new GoodPairs().numIdenticalPairs(sevens));
        assertEquals(4950, ZeroSumSubarrays.goodPairs(sevens));
    }

    @Test
    void badPairsMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(2806);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(30);
            long want = ZeroSumOracle.countBadPairs(nums);
            assertEquals(want, ZeroSumSubarrays.countBadPairs(nums));
            assertEquals(want, new BadPairsCounter().countBadPairs(nums));
        }
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = i + 1;
        assertEquals(0, new BadPairsCounter().countBadPairs(big));
        assertEquals(0, ZeroSumSubarrays.countBadPairs(big));
    }

    @Test
    void pathSumMatchesTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(2807);
        for (int round = 0; round < 3000; round++) {
            TreeNode root = randomTree(rnd, rnd.nextInt(11));
            int target = rnd.nextInt(9) - 4;
            int want = ZeroSumOracle.countPaths(root, target);
            assertEquals(want, ZeroSumSubarrays.countPaths(root, target));
            assertEquals(want, new PathSumCounter().pathSum(root, target));
        }
        TreeNode chain = null;
        for (int i = 0; i < 1000; i++) {
            TreeNode node = new TreeNode(i % 2 == 0 ? 1 : -1);
            node.left = chain;
            chain = node;
        }
        assertEquals(ZeroSumSubarrays.countPaths(chain, 0), new PathSumCounter().pathSum(chain, 0));
    }

    private static TreeNode randomTree(Random rnd, int nodes) {
        if (nodes == 0) return null;
        TreeNode root = new TreeNode(rnd.nextInt(7) - 3);
        java.util.List<TreeNode> open = new java.util.ArrayList<>();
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
