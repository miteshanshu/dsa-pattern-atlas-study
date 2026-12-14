import java.util.ArrayList;
import java.util.List;

/** Template: depth-first recursion on a binary tree. A call gets one node, makes one call for the left child and one for the right child, and does its own work before the calls (preorder), between them (inorder) or after them (postorder). A missing child is a call that returns at once. */
public final class DfsRecursionTemplate {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    private DfsRecursionTemplate() { }

    /** Values in preorder, inorder or postorder, chosen by the order word "pre", "in" or "post". */
    public static List<Integer> traverse(TreeNode root, String order) {
        if (!order.equals("pre") && !order.equals("in") && !order.equals("post")) throw new IllegalArgumentException("unknown order: " + order);
        List<Integer> out = new ArrayList<>();
        visit(root, order, out);
        return out;
    }

    private static void visit(TreeNode node, String order, List<Integer> out) {
        if (node == null) return;
        if (order.equals("pre")) out.add(node.val);
        visit(node.left, order, out);
        if (order.equals("in")) out.add(node.val);
        visit(node.right, order, out);
        if (order.equals("post")) out.add(node.val);
    }
}
