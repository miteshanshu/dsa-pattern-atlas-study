/** Standalone solution: a call is given a node and the number that the digits above it make. It makes the number one digit longer with its own digit. At a leaf that number is added to the answer, and otherwise the answers of the two children are added. */
public final class RootLeafNumbers {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public int sumNumbers(TreeNode root) {
        return walk(root, 0);
    }

    private int walk(TreeNode node, int above) {
        if (node == null) return 0;
        int here = above * 10 + node.val;
        if (node.left == null && node.right == null) return here;
        return walk(node.left, here) + walk(node.right, here);
    }
}
