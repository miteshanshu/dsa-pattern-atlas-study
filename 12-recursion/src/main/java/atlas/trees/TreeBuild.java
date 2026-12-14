package atlas.trees;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/** Builds a tree from the level-order form that the official examples use, where null marks a missing child, and writes a tree back in that form. */
public final class TreeBuild {
    private TreeBuild() { }

    public static TreeNode fromLevelOrder(Integer... a) {
        if (a.length == 0 || a[0] == null) return null;
        TreeNode root = new TreeNode(a[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 1;
        while (i < a.length) {
            TreeNode node = queue.poll();
            if (i < a.length && a[i] != null) {
                node.left = new TreeNode(a[i]);
                queue.add(node.left);
            }
            i++;
            if (i < a.length && a[i] != null) {
                node.right = new TreeNode(a[i]);
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }

    /** The level-order form with the trailing nulls removed. */
    public static List<Integer> toLevelOrder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        if (root == null) return out;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                out.add(null);
                continue;
            }
            out.add(node.val);
            queue.add(node.left);
            queue.add(node.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1) == null) out.remove(out.size() - 1);
        return out;
    }

    /** A chain of n nodes with the value v, each the left child (or the right child) of the one above. */
    public static TreeNode chain(int n, int v, boolean left) {
        TreeNode root = null;
        TreeNode last = null;
        for (int i = 0; i < n; i++) {
            TreeNode node = new TreeNode(v);
            if (root == null) root = node;
            else if (left) last.left = node;
            else last.right = node;
            last = node;
        }
        return root;
    }
}
