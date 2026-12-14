package atlas.trees;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: one call adds the value of its node, then calls for the left child and for the right child. */
public final class PreorderTraversal {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        visit(root, out);
        return out;
    }

    private void visit(TreeNode node, List<Integer> out) {
        if (node == null) return;
        out.add(node.val);
        visit(node.left, out);
        visit(node.right, out);
    }
}
