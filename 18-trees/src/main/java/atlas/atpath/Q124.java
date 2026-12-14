package atlas.atpath;

/** LeetCode 124, Binary Tree Maximum Path Sum: the largest sum along any path. */
public final class Q124 {

    private int best;

    public int maxPathSum(PathNode root) {
        best = Integer.MIN_VALUE;
        gain(root);
        return best;
    }

    private int gain(PathNode node) {
        if (node == null) {
            return 0;
        }
        int left = Math.max(0, gain(node.left));
        int right = Math.max(0, gain(node.right));
        if (node.value + left + right > best) {
            best = node.value + left + right;
        }
        return node.value + Math.max(left, right);
    }
}
