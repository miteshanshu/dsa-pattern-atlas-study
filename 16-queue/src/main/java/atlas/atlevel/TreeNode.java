package atlas.atlevel;

/** One node of a binary tree, with a value and at most two children. */
public final class TreeNode {

    private final int value;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(int value) {
        this.value = value;
    }

    public int value() {
        return value;
    }

    public TreeNode left() {
        return left;
    }

    public TreeNode right() {
        return right;
    }

    public void setLeft(TreeNode node) {
        this.left = node;
    }

    public void setRight(TreeNode node) {
        this.right = node;
    }

    /** Builds a tree from a level-order list, where a null marks a missing child. */
    public static TreeNode of(Integer... values) {
        if (values == null || values.length == 0 || values[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        java.util.ArrayDeque<TreeNode> waiting = new java.util.ArrayDeque<>();
        waiting.add(root);
        int index = 1;
        while (!waiting.isEmpty() && index < values.length) {
            TreeNode parent = waiting.poll();
            if (index < values.length && values[index] != null) {
                parent.setLeft(new TreeNode(values[index]));
                waiting.add(parent.left());
            }
            index++;
            if (index < values.length && values[index] != null) {
                parent.setRight(new TreeNode(values[index]));
                waiting.add(parent.right());
            }
            index++;
        }
        return root;
    }
}
