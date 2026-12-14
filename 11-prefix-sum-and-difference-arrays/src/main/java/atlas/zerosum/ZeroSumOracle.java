package atlas.zerosum;

/** Direct checks that look at every run, every pair or every downward path, used only by tests and the demo. */
public final class ZeroSumOracle {
    private ZeroSumOracle() { }

    public static long countZeroSum(int[] a) {
        long count = 0;
        for (int i = 0; i < a.length; i++) {
            long s = 0;
            for (int j = i; j < a.length; j++) {
                s += a[j];
                if (s == 0) count++;
            }
        }
        return count;
    }

    public static int goodPairs(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++)
            for (int j = i + 1; j < nums.length; j++)
                if (nums[i] == nums[j]) count++;
        return count;
    }

    public static long countBadPairs(int[] nums) {
        long count = 0;
        for (int i = 0; i < nums.length; i++)
            for (int j = i + 1; j < nums.length; j++)
                if (j - i != nums[j] - nums[i]) count++;
        return count;
    }

    /** Starts a downward walk at every node and counts the walks that reach the target. */
    public static int countPaths(TreeNode root, int targetSum) {
        if (root == null) return 0;
        return from(root, 0, targetSum) + countPaths(root.left, targetSum) + countPaths(root.right, targetSum);
    }

    private static int from(TreeNode node, long sum, int target) {
        if (node == null) return 0;
        sum += node.val;
        int count = sum == target ? 1 : 0;
        return count + from(node.left, sum, target) + from(node.right, sum, target);
    }
}
