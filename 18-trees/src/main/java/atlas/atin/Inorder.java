package atlas.atin;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * The inorder walk in three forms: the recursion, the explicit stack, and the threaded walk that
 * borrows the tree's own empty right references and gives them back.
 */
public final class Inorder {

    private int visits;
    private int pushes;
    private int maxStack;
    private int maxDepth;
    private int threadsMade;
    private int threadsRemoved;

    public int visits() {
        return visits;
    }

    public int pushes() {
        return pushes;
    }

    public int maxStack() {
        return maxStack;
    }

    public int maxDepth() {
        return maxDepth;
    }

    public int threadsMade() {
        return threadsMade;
    }

    public int threadsRemoved() {
        return threadsRemoved;
    }

    /** Left subtree, then the node, then the right subtree, on the call stack. */
    public List<Integer> recursive(InNode root) {
        visits = 0;
        maxDepth = 0;
        List<Integer> order = new ArrayList<>();
        walk(root, order, 1);
        return order;
    }

    private void walk(InNode node, List<Integer> order, int depth) {
        if (node == null) {
            return;
        }
        if (depth > maxDepth) {
            maxDepth = depth;
        }
        walk(node.left, order, depth + 1);
        visits++;
        order.add(node.value);
        walk(node.right, order, depth + 1);
    }

    /** Left subtree, then the node, then the right subtree, on an explicit stack. */
    public List<Integer> iterative(InNode root) {
        visits = 0;
        pushes = 0;
        maxStack = 0;
        List<Integer> order = new ArrayList<>();
        Deque<InNode> stack = new ArrayDeque<>();
        InNode node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                pushes++;
                if (stack.size() > maxStack) {
                    maxStack = stack.size();
                }
                node = node.left;
            }
            node = stack.pop();
            visits++;
            order.add(node.value);
            node = node.right;
        }
        return order;
    }

    /** Left subtree, then the node, then the right subtree, with no stack and no frames. */
    public List<Integer> morris(InNode root) {
        visits = 0;
        threadsMade = 0;
        threadsRemoved = 0;
        List<Integer> order = new ArrayList<>();
        InNode node = root;
        while (node != null) {
            if (node.left == null) {
                visits++;
                order.add(node.value);
                node = node.right;
                continue;
            }
            InNode before = node.left;
            while (before.right != null && before.right != node) {
                before = before.right;
            }
            if (before.right == null) {
                before.right = node;
                threadsMade++;
                node = node.left;
            } else {
                before.right = null;
                threadsRemoved++;
                visits++;
                order.add(node.value);
                node = node.right;
            }
        }
        return order;
    }
}
