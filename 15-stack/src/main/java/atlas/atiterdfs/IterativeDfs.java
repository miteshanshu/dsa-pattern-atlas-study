package atlas.atiterdfs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * Depth-first walks driven by an explicit stack instead of the call stack: preorder, inorder and
 * postorder on a binary tree, preorder on an n-ary tree, and a walk over an adjacency list.
 */
public final class IterativeDfs {
    private int pushes;
    private int pops;
    private int visits;
    private int depth;
    private int size;

    public List<Integer> preorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) {
            push(stack, root);
        }
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            pops++;
            visits++;
            out.add(node.val);
            if (node.right != null) {
                push(stack, node.right);
            }
            if (node.left != null) {
                push(stack, node.left);
            }
        }
        return out;
    }

    public List<Integer> inorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                push(stack, current);
                current = current.left;
            }
            TreeNode node = stack.pop();
            pops++;
            visits++;
            out.add(node.val);
            current = node.right;
        }
        return out;
    }

    public List<Integer> postorder(TreeNode root) {
        LinkedList<Integer> out = new LinkedList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) {
            push(stack, root);
        }
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            pops++;
            visits++;
            out.addFirst(node.val);
            if (node.left != null) {
                push(stack, node.left);
            }
            if (node.right != null) {
                push(stack, node.right);
            }
        }
        return out;
    }

    public List<Integer> preorderNary(NaryNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<NaryNode> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
            pushes++;
            size = Math.max(size, stack.size());
        }
        while (!stack.isEmpty()) {
            NaryNode node = stack.pop();
            pops++;
            visits++;
            out.add(node.val);
            for (int i = node.children.size() - 1; i >= 0; i--) {
                stack.push(node.children.get(i));
                pushes++;
            }
            size = Math.max(size, stack.size());
        }
        return out;
    }

    public List<Integer> walkGraph(int start, List<List<Integer>> adjacency) {
        List<Integer> out = new ArrayList<>();
        boolean[] seen = new boolean[adjacency.size()];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        seen[start] = true;
        pushes++;
        size = Math.max(size, stack.size());
        while (!stack.isEmpty()) {
            int node = stack.pop();
            pops++;
            visits++;
            out.add(node);
            List<Integer> next = adjacency.get(node);
            for (int i = next.size() - 1; i >= 0; i--) {
                int neighbour = next.get(i);
                if (!seen[neighbour]) {
                    seen[neighbour] = true;
                    stack.push(neighbour);
                    pushes++;
                }
            }
            size = Math.max(size, stack.size());
        }
        return out;
    }

    public int maxDepth(TreeNode root) {
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> levels = new ArrayDeque<>();
        int best = 0;
        if (root != null) {
            push(nodes, root);
            levels.push(1);
            best = 1;
        }
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int level = levels.pop();
            pops++;
            visits++;
            best = Math.max(best, level);
            if (node.right != null) {
                push(nodes, node.right);
                levels.push(level + 1);
            }
            if (node.left != null) {
                push(nodes, node.left);
                levels.push(level + 1);
            }
        }
        return best;
    }

    public DfsStats stats() {
        return new DfsStats(visits, pushes, pops, size, visits);
    }

    public void reset() {
        pushes = 0;
        pops = 0;
        visits = 0;
        depth = 0;
        size = 0;
    }

    private void push(Deque<TreeNode> stack, TreeNode node) {
        stack.push(node);
        pushes++;
        size = Math.max(size, stack.size());
    }
}
