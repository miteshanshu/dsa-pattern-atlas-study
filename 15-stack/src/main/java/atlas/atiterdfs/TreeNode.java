package atlas.atiterdfs;

import java.util.ArrayList;
import java.util.List;

/** A binary tree node, plus the level-order builder the official examples are written in. */
public final class TreeNode {
    public final int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    /**
     * Builds a tree from LeetCode's level-order form, where a null marks a missing child and the
     * children of the next kept node follow in order.
     */
    public static TreeNode of(Integer... level) {
        if (level.length == 0 || level[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(level[0]);
        List<TreeNode> queue = new ArrayList<>();
        queue.add(root);
        int head = 0;
        int i = 1;
        while (i < level.length && head < queue.size()) {
            TreeNode parent = queue.get(head++);
            if (i < level.length) {
                if (level[i] != null) {
                    parent.left = new TreeNode(level[i]);
                    queue.add(parent.left);
                }
                i++;
            }
            if (i < level.length) {
                if (level[i] != null) {
                    parent.right = new TreeNode(level[i]);
                    queue.add(parent.right);
                }
                i++;
            }
        }
        return root;
    }

    public static int size(TreeNode root) {
        return root == null ? 0 : 1 + size(root.left) + size(root.right);
    }
}
