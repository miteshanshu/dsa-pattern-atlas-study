package atlas.attreeterm;

/** LeetCode 404, Sum of Left Leaves: a leaf counts only when it is a left child. */
public final class Q404 {

    private Q404() {
    }

    /** The sum of the values of every left child that has no children of its own. */
    public static int sumOfLeftLeaves(TreeNode root) {
        return sum(root, false);
    }

    private static int sum(TreeNode node, boolean isLeftChild) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return isLeftChild ? node.value : 0;
        }
        return sum(node.left, true) + sum(node.right, false);
    }
}
