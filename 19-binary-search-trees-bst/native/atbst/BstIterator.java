package atlas.atbst;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * An iterator over a search tree's values in order, driven by one stack that holds the pending
 * left edges.
 *
 * <p>The iterator keeps the walk in order half done: the stack holds the nodes whose own value has
 * not been emitted yet, deepest first. The constructor pushes the left edge of the root, so the
 * first value is on top. A call to {@code next} pops that value and pushes the left edge of the
 * popped node's right subtree, which is exactly the next value of the order. Nothing else is read,
 * so the space is the height of the tree and the time is one push per node over the whole walk.</p>
 *
 * <p>The eager form builds the whole order first and then walks a list. It costs the same time and
 * the whole tree in space, and it can answer the size of the tree before the first value.</p>
 */
public final class BstIterator {

    private final Deque<BstNode> stack = new ArrayDeque<>();
    private int pushes;
    private int pops;

    /** Prepares an iterator over the tree, starting at its smallest value. */
    public BstIterator(BstNode root) {
        pushLeft(root);
    }

    private void pushLeft(BstNode node) {
        while (node != null) {
            stack.push(node);
            pushes++;
            node = node.left;
        }
    }

    /** Whether a value remains. */
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    /** The next value of the order, and the pending left edge that follows it. */
    public int next() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("no value remains");
        }
        BstNode node = stack.pop();
        pops++;
        pushLeft(node.right);
        return node.value;
    }

    /** The values pushed since the iterator was created. */
    public int pushes() {
        return pushes;
    }

    /** The values emitted since the iterator was created. */
    public int pops() {
        return pops;
    }

    /** The values still pending, deepest first. */
    public int pending() {
        return stack.size();
    }

    /** The eager form: the whole order first, then a position. */
    public static final class Eager {

        private final List<Integer> order = new ArrayList<>();
        private int position;
        private int reads;

        /** Reads the whole tree in order. */
        public Eager(BstNode root) {
            fill(root);
        }

        private void fill(BstNode node) {
            if (node == null) {
                return;
            }
            fill(node.left);
            reads++;
            order.add(node.value);
            fill(node.right);
        }

        /** Whether a value remains. */
        public boolean hasNext() {
            return position < order.size();
        }

        /** The next value of the order. */
        public int next() {
            return order.get(position++);
        }

        /** The nodes read before the first value. */
        public int reads() {
            return reads;
        }
    }
}
