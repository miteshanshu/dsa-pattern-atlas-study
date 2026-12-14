import java.util.HashMap;
import java.util.Map;

/** Standalone solution: prefix sums on root-to-node walks, with a frequency map that is cleaned up on the way back. */
public final class PathSumCounter {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> seen = new HashMap<>();
        seen.put(0L, 1);
        return (int) walk(root, 0L, targetSum, seen);
    }

    private long walk(TreeNode node, long prefix, int target, Map<Long, Integer> seen) {
        if (node == null) return 0;
        prefix += node.val;
        long count = seen.getOrDefault(prefix - target, 0);
        seen.merge(prefix, 1, Integer::sum);
        count += walk(node.left, prefix, target, seen);
        count += walk(node.right, prefix, target, seen);
        seen.merge(prefix, -1, Integer::sum);
        return count;
    }
}
