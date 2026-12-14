/** Standalone solution: a call measures the left spine and the right spine of its tree. When they are equally long the tree is perfect and has 2 to the height minus 1 nodes. Otherwise one child is a perfect tree and the other is complete, so the call counts the root and both children. The field steps counts the nodes visited on the spines. */
public final class CountCompleteNodes {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public long steps;

    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        int left = 0, right = 0;
        for (TreeNode x = root; x != null; x = x.left) left++;
        for (TreeNode x = root; x != null; x = x.right) right++;
        steps += left + right;
        if (left == right) return (1 << left) - 1;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}
