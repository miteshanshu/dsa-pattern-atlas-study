package atlas.atpre;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** The preorder walk in two forms: the recursion and the explicit stack, with what each one cost. */
public final class Preorder {

    private int visits;
    private int pushes;
    private int maxStack;
    private int maxDepth;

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

    /** Node, then left subtree, then right subtree, on the call stack. */
    public List<Integer> recursive(PreNode root) {
        visits = 0;
        maxDepth = 0;
        List<Integer> order = new ArrayList<>();
        walk(root, order, 1);
        return order;
    }

    private void walk(PreNode node, List<Integer> order, int depth) {
        if (node == null) {
            return;
        }
        visits++;
        if (depth > maxDepth) {
            maxDepth = depth;
        }
        order.add(node.value);
        walk(node.left, order, depth + 1);
        walk(node.right, order, depth + 1);
    }

    /** Node, then left subtree, then right subtree, on an explicit stack. */
    public List<Integer> iterative(PreNode root) {
        visits = 0;
        pushes = 0;
        maxStack = 0;
        List<Integer> order = new ArrayList<>();
        Deque<PreNode> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
            pushes++;
        }
        while (!stack.isEmpty()) {
            if (stack.size() > maxStack) {
                maxStack = stack.size();
            }
            PreNode node = stack.pop();
            visits++;
            order.add(node.value);
            if (node.right != null) {
                stack.push(node.right);
                pushes++;
            }
            if (node.left != null) {
                stack.push(node.left);
                pushes++;
            }
        }
        return order;
    }
}
