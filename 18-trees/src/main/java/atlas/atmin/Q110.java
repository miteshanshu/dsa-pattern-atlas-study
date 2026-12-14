package atlas.atmin;

/** LeetCode 110, Balanced Binary Tree: whether every node's subtrees differ in height by at most one. */
public final class Q110 {

    private Q110() {
    }

    public static boolean isBalanced(MinNode root) {
        return height(root) >= 0;
    }

    private static int height(MinNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }
}
