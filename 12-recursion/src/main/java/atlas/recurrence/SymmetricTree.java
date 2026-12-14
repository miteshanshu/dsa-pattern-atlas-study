package atlas.recurrence;

import atlas.trees.TreeTraversal.TreeNode;

/** Standalone solution: a call is given two nodes that should mirror each other. Two missing nodes mirror, one missing node does not, and two nodes mirror when their values match and the outer pair and the inner pair mirror. Every call that has two nodes uses up two nodes of the tree. */
public final class SymmetricTree {
    public boolean isSymmetric(TreeNode root) {
        return root == null || mirror(root.left, root.right);
    }

    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}
