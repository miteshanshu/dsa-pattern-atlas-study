package atlas.atdepth;

/** LeetCode 104, Maximum Depth of Binary Tree: the number of nodes on the longest root to leaf path. */
public final class Q104 {

    private Q104() {
    }

    public static int maxDepth(DepthNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
