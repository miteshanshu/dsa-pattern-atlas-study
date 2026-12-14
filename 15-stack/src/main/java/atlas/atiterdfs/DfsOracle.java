package atlas.atiterdfs;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** The recursive walks the iterative forms are checked against. */
public final class DfsOracle {
    private DfsOracle() {}

    public static List<Integer> preorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        preorder(root, out);
        return out;
    }

    private static void preorder(TreeNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.val);
        preorder(node.left, out);
        preorder(node.right, out);
    }

    public static List<Integer> inorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        inorder(root, out);
        return out;
    }

    private static void inorder(TreeNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        inorder(node.left, out);
        out.add(node.val);
        inorder(node.right, out);
    }

    public static List<Integer> postorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        postorder(root, out);
        return out;
    }

    private static void postorder(TreeNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        postorder(node.left, out);
        postorder(node.right, out);
        out.add(node.val);
    }

    public static List<Integer> preorderNary(NaryNode root) {
        List<Integer> out = new ArrayList<>();
        preorderNary(root, out);
        return out;
    }

    private static void preorderNary(NaryNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.val);
        for (NaryNode child : node.children) {
            preorderNary(child, out);
        }
    }

    public static Set<Integer> reachable(int start, List<List<Integer>> adjacency) {
        Set<Integer> out = new LinkedHashSet<>();
        reachable(start, adjacency, out);
        return out;
    }

    private static void reachable(int node, List<List<Integer>> adjacency, Set<Integer> out) {
        if (!out.add(node)) {
            return;
        }
        for (int neighbour : adjacency.get(node)) {
            reachable(neighbour, adjacency, out);
        }
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
