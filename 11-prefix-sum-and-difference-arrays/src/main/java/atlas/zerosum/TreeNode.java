package atlas.zerosum;

import java.util.ArrayList;
import java.util.List;

/** A binary tree node for the path-sum problem, with a level-order builder for examples and tests. */
public final class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int val) {
        this.val = val;
    }

    /** Builds a tree from level order with null markers, as in the official examples. */
    public static TreeNode fromLevelOrder(Integer... values) {
        if (values.length == 0 || values[0] == null) return null;
        TreeNode root = new TreeNode(values[0]);
        List<TreeNode> level = new ArrayList<>();
        level.add(root);
        int i = 1;
        while (i < values.length) {
            List<TreeNode> next = new ArrayList<>();
            for (TreeNode node : level) {
                if (i < values.length && values[i] != null) { node.left = new TreeNode(values[i]); next.add(node.left); }
                i++;
                if (i < values.length && values[i] != null) { node.right = new TreeNode(values[i]); next.add(node.right); }
                i++;
            }
            level = next;
        }
        return root;
    }
}
