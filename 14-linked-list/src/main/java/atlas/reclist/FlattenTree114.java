package atlas.reclist;

public final class FlattenTree114 {
    public static final class TreeNode {
        public int value;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int value) {
            this.value = value;
        }
    }

    private FlattenTree114() {
    }

    public static void flatten(TreeNode root) {
        flattenTree(root);
    }

    private static TreeNode flattenTree(TreeNode node) {
        if (node == null) return null;
        TreeNode leftTail = flattenTree(node.left);
        TreeNode rightTail = flattenTree(node.right);
        if (node.left != null) {
            leftTail.right = node.right;
            node.right = node.left;
            node.left = null;
        }
        if (rightTail != null) return rightTail;
        if (leftTail != null) return leftTail;
        return node;
    }
}
