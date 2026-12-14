package atlas.attreeterm;

/** LeetCode 2236, Root Equals Sum of Children: the root against its two children. */
public final class Q2236 {

    private Q2236() {
    }

    /** Whether the root's value is the sum of its two children's values. */
    public static boolean checkTree(TreeNode root) {
        if (root == null) {
            throw new IllegalArgumentException("null root");
        }
        if (root.left == null || root.right == null) {
            throw new IllegalArgumentException("the tree must have three nodes");
        }
        if (root.left.left != null || root.left.right != null
                || root.right.left != null || root.right.right != null) {
            throw new IllegalArgumentException("the tree must have three nodes");
        }
        return root.value == root.left.value + root.right.value;
    }
}
