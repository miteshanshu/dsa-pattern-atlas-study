package atlas.atbst;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 173. Binary Search Tree Iterator.
 *
 * <p>The iterator is the walk in order stopped between two values: a stack holds the pending left
 * edges, so the next value is always on top and the space is the height of the tree.</p>
 */
public final class Q173 {

    private final Deque<BstNode> stack = new ArrayDeque<>();

    /** Prepares the iterator over the tree's values in order. */
    public Q173(BstNode root) {
        pushLeft(root);
    }

    private void pushLeft(BstNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    /** Whether a value remains. */
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    /** The next value of the order. */
    public int next() {
        BstNode node = stack.pop();
        pushLeft(node.right);
        return node.value;
    }
}
