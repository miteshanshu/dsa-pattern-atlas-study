package atlas.atpost;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * The postorder walk in three forms: the recursion, one stack that marks a node as expanded, and
 * two stacks that reverse a node-right-left walk.
 */
public final class Postorder {

    private int visits;
    private int pushes;
    private int pushesSecond;
    private int maxStack;
    private int maxDepth;

    public int visits() {
        return visits;
    }

    public int pushes() {
        return pushes;
    }

    public int pushesSecond() {
        return pushesSecond;
    }

    public int maxStack() {
        return maxStack;
    }

    public int maxDepth() {
        return maxDepth;
    }

    /** Left subtree, then the right subtree, then the node, on the call stack. */
    public List<Integer> recursive(PostNode root) {
        visits = 0;
        maxDepth = 0;
        List<Integer> order = new ArrayList<>();
        walk(root, order, 1);
        return order;
    }

    private void walk(PostNode node, List<Integer> order, int depth) {
        if (node == null) {
            return;
        }
        if (depth > maxDepth) {
            maxDepth = depth;
        }
        walk(node.left, order, depth + 1);
        walk(node.right, order, depth + 1);
        visits++;
        order.add(node.value);
    }

    /** One stack, with a node pushed twice: once to expand and once to record. */
    public List<Integer> oneStack(PostNode root) {
        visits = 0;
        pushes = 0;
        maxStack = 0;
        List<Integer> order = new ArrayList<>();
        Deque<PostNode> stack = new ArrayDeque<>();
        Deque<Boolean> expanded = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
            expanded.push(Boolean.FALSE);
            pushes++;
        }
        while (!stack.isEmpty()) {
            if (stack.size() > maxStack) {
                maxStack = stack.size();
            }
            PostNode node = stack.pop();
            boolean seen = expanded.pop();
            if (seen) {
                visits++;
                order.add(node.value);
                continue;
            }
            stack.push(node);
            expanded.push(Boolean.TRUE);
            pushes++;
            if (node.right != null) {
                stack.push(node.right);
                expanded.push(Boolean.FALSE);
                pushes++;
            }
            if (node.left != null) {
                stack.push(node.left);
                expanded.push(Boolean.FALSE);
                pushes++;
            }
        }
        return order;
    }

    /** Two stacks: the first walks node, right, left and the second collects it in reverse. */
    public List<Integer> twoStacks(PostNode root) {
        visits = 0;
        pushes = 0;
        pushesSecond = 0;
        maxStack = 0;
        List<Integer> order = new ArrayList<>();
        Deque<PostNode> first = new ArrayDeque<>();
        Deque<PostNode> second = new ArrayDeque<>();
        if (root != null) {
            first.push(root);
            pushes++;
        }
        while (!first.isEmpty()) {
            if (first.size() > maxStack) {
                maxStack = first.size();
            }
            PostNode node = first.pop();
            second.push(node);
            pushesSecond++;
            if (node.left != null) {
                first.push(node.left);
                pushes++;
            }
            if (node.right != null) {
                first.push(node.right);
                pushes++;
            }
        }
        while (!second.isEmpty()) {
            visits++;
            order.add(second.pop().value);
        }
        return order;
    }
}
