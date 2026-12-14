package atlas.trees;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/** Oracles that do not use recursion: iterative traversals with an explicit stack, a stack of paths for the root-to-leaf sums, and a loop that removes leaves again and again. */
public final class TreeOracle {
    private TreeOracle() { }

    public static List<Integer> preorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode n = stack.pop();
            out.add(n.val);
            if (n.right != null) stack.push(n.right);
            if (n.left != null) stack.push(n.left);
        }
        return out;
    }

    public static List<Integer> inorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            out.add(cur.val);
            cur = cur.right;
        }
        return out;
    }

    /** Postorder as the reverse of the order node, right, left. */
    public static List<Integer> postorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode n = stack.pop();
            out.add(n.val);
            if (n.left != null) stack.push(n.left);
            if (n.right != null) stack.push(n.right);
        }
        java.util.Collections.reverse(out);
        return out;
    }

    /** Every root-to-leaf path whose values add to the target, found with a stack of nodes, sums and paths. The left path comes before the right path. */
    public static List<List<Integer>> pathsWithSum(TreeNode root, int target) {
        List<List<Integer>> out = new ArrayList<>();
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> sums = new ArrayDeque<>();
        Deque<List<Integer>> paths = new ArrayDeque<>();
        if (root != null) {
            nodes.push(root);
            sums.push(0);
            paths.push(new ArrayList<>());
        }
        while (!nodes.isEmpty()) {
            TreeNode n = nodes.pop();
            int sum = sums.pop() + n.val;
            List<Integer> path = new ArrayList<>(paths.pop());
            path.add(n.val);
            if (n.left == null && n.right == null) {
                if (sum == target) out.add(path);
                continue;
            }
            if (n.right != null) {
                nodes.push(n.right);
                sums.push(sum);
                paths.push(path);
            }
            if (n.left != null) {
                nodes.push(n.left);
                sums.push(sum);
                paths.push(path);
            }
        }
        return out;
    }

    /** Removes leaves that hold the target again and again until none is left, by finding every leaf and its parent with a stack. Returns the new root. */
    public static TreeNode deleteLeavesByRepeating(TreeNode root, int target) {
        while (root != null) {
            Map<TreeNode, TreeNode> parent = new IdentityHashMap<>();
            List<TreeNode> doomed = new ArrayList<>();
            Deque<TreeNode> stack = new ArrayDeque<>();
            stack.push(root);
            while (!stack.isEmpty()) {
                TreeNode n = stack.pop();
                if (n.left == null && n.right == null && n.val == target) doomed.add(n);
                if (n.left != null) {
                    parent.put(n.left, n);
                    stack.push(n.left);
                }
                if (n.right != null) {
                    parent.put(n.right, n);
                    stack.push(n.right);
                }
            }
            if (doomed.isEmpty()) break;
            for (TreeNode n : doomed) {
                TreeNode p = parent.get(n);
                if (p == null) root = null;
                else if (p.left == n) p.left = null;
                else p.right = null;
            }
        }
        return root;
    }
}
