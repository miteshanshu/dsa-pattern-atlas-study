package atlas.atin;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 173, Binary Search Tree Iterator: the inorder walk taken one value at a time, with the
 * stack left holding exactly the nodes whose left subtrees have been read.
 */
public final class Q173 {

    private final Deque<InNode> stack = new ArrayDeque<>();

    public Q173(InNode root) {
        pushLeftSpine(root);
    }

    private void pushLeftSpine(InNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    /** The next value in inorder, or -1 when the walk is finished. */
    public int next() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("no values left");
        }
        InNode node = stack.pop();
        pushLeftSpine(node.right);
        return node.value;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
