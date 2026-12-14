/** Standalone solution: a call first cleans its left subtree and its right subtree, and only then looks at its own node. If the node is now a leaf with the target value, the call returns null so the parent drops it. A parent that becomes a leaf is looked at after its children, so the chain of deletions needs no second pass. */
public final class DeleteLeaves {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public TreeNode removeLeafNodes(TreeNode root, int target) {
        if (root == null) return null;
        root.left = removeLeafNodes(root.left, target);
        root.right = removeLeafNodes(root.right, target);
        if (root.left == null && root.right == null && root.val == target) return null;
        return root;
    }
}
