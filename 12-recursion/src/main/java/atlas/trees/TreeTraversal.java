package atlas.trees;

import java.util.ArrayList;
import java.util.List;

/** Tree traversal by depth-first recursion. A call is given a node, makes one call for the left child and one for the right child, and does its own work at one of three points: before the two calls (preorder), between them (inorder) or after them (postorder). A missing child is a call that returns at once. */
public final class TreeTraversal {
    private TreeTraversal() { }

    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    /** Values in preorder: the node, then the left subtree, then the right subtree. */
    public static List<Integer> preorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        pre(root, out);
        return out;
    }

    private static void pre(TreeNode node, List<Integer> out) {
        if (node == null) return;
        out.add(node.val);
        pre(node.left, out);
        pre(node.right, out);
    }

    /** Values in inorder: the left subtree, then the node, then the right subtree. */
    public static List<Integer> inorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        in(root, out);
        return out;
    }

    private static void in(TreeNode node, List<Integer> out) {
        if (node == null) return;
        in(node.left, out);
        out.add(node.val);
        in(node.right, out);
    }

    /** Values in postorder: the left subtree, then the right subtree, then the node. */
    public static List<Integer> postorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        post(root, out);
        return out;
    }

    private static void post(TreeNode node, List<Integer> out) {
        if (node == null) return;
        post(node.left, out);
        post(node.right, out);
        out.add(node.val);
    }

    /** One walk that records all three points of every node: "enter v" before the calls, "between v" after the left call and "leave v" after the right call. */
    public static List<String> trace(TreeNode root) {
        List<String> out = new ArrayList<>();
        walk(root, out);
        return out;
    }

    private static void walk(TreeNode node, List<String> out) {
        if (node == null) return;
        out.add("enter " + node.val);
        walk(node.left, out);
        out.add("between " + node.val);
        walk(node.right, out);
        out.add("leave " + node.val);
    }

    /** The calls made by one traversal, counted by running it. A missing child is a call too. */
    public static long callsByRunning(TreeNode root) {
        long[] calls = new long[1];
        count(root, calls);
        return calls[0];
    }

    private static void count(TreeNode node, long[] calls) {
        calls[0]++;
        if (node == null) return;
        count(node.left, calls);
        count(node.right, calls);
    }

    /** The number of nodes, by recursion. */
    public static int size(TreeNode node) {
        if (node == null) return 0;
        return 1 + size(node.left) + size(node.right);
    }

    /** The height, which is the number of nodes on the longest path from the root down. An empty tree has height 0. */
    public static int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }
}
