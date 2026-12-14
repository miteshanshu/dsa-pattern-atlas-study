package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * A search tree built by insertion, plus the two readings of its ordering rule.
 *
 * <p>The rule is that every value in a node's left subtree is smaller than the node and every
 * value in its right subtree is larger. The cheap reading compares a node with its own two
 * children; the correct reading carries an open interval down from the root. This class holds
 * both, so the difference between them can be measured rather than described.</p>
 */
public final class BstEngine {

    private BstNode root;
    private int steps;
    private int visits;

    /** Inserts one value, keeping the ordering rule, and returns the node that holds it. */
    public BstNode insert(int value) {
        BstNode fresh = new BstNode(value);
        if (root == null) {
            root = fresh;
            return fresh;
        }
        BstNode node = root;
        while (true) {
            steps++;
            if (value < node.value) {
                if (node.left == null) {
                    node.left = fresh;
                    return fresh;
                }
                node = node.left;
            } else if (value > node.value) {
                if (node.right == null) {
                    node.right = fresh;
                    return fresh;
                }
                node = node.right;
            } else {
                return node;
            }
        }
    }

    /** Builds a tree from the values in the order given, which is how a search tree is filled. */
    public static BstEngine of(int... values) {
        BstEngine engine = new BstEngine();
        for (int value : values) {
            engine.insert(value);
        }
        return engine;
    }

    public BstNode root() {
        return root;
    }

    /** Wraps a shape that was not built by insertion, so the rule can be judged on it. */
    public static BstEngine wrapping(BstNode root) {
        BstEngine engine = new BstEngine();
        engine.root = root;
        return engine;
    }

    /** The sorted order of any shape, including one that was not built by insertion. */
    public int[] inorderOf(BstNode node) {
        List<Integer> out = new ArrayList<>();
        walk(node, out);
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    /** Reads the root and every value below it in sorted order, one visit per node. */
    public int[] inorder() {
        List<Integer> out = new ArrayList<>();
        walk(root, out);
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    private void walk(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        walk(node.left, out);
        visits++;
        out.add(node.value);
        walk(node.right, out);
    }

    /** Finds a value by descending one side at a time, so a level is one step. */
    public boolean contains(int value) {
        BstNode node = root;
        while (node != null) {
            steps++;
            if (value == node.value) {
                return true;
            }
            node = value < node.value ? node.left : node.right;
        }
        return false;
    }

    /** The smallest value, found by taking the left branch as far as it goes. */
    public int min() {
        BstNode node = root;
        if (node == null) {
            throw new IllegalStateException("an empty tree has no smallest value");
        }
        while (node.left != null) {
            steps++;
            node = node.left;
        }
        return node.value;
    }

    /** The largest value, found by taking the right branch as far as it goes. */
    public int max() {
        BstNode node = root;
        if (node == null) {
            throw new IllegalStateException("an empty tree has no largest value");
        }
        while (node.right != null) {
            steps++;
            node = node.right;
        }
        return node.value;
    }

    public int size() {
        return size(root);
    }

    private int size(BstNode node) {
        return node == null ? 0 : 1 + size(node.left) + size(node.right);
    }

    public int height() {
        return height(root);
    }

    private int height(BstNode node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    /**
     * The cheap reading: each node is compared with its own two children only.
     *
     * <p>Every value on a level can satisfy this and the tree still be wrong, because a value
     * deep in a subtree may be on the wrong side of an ancestor far above it.</p>
     */
    public boolean isValidLocal() {
        return local(root);
    }

    private boolean local(BstNode node) {
        if (node == null) {
            return true;
        }
        visits++;
        if (node.left != null && node.left.value >= node.value) {
            return false;
        }
        if (node.right != null && node.right.value <= node.value) {
            return false;
        }
        return local(node.left) && local(node.right);
    }

    /**
     * The correct reading: every node must lie inside the open interval its ancestors allow.
     *
     * <p>The left child narrows the top of the interval and the right child narrows the bottom,
     * so a value that is too small for an ancestor above it is caught at the node itself.</p>
     */
    public boolean isValidBounded() {
        return bounded(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean bounded(BstNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.value <= low || node.value >= high) {
            return false;
        }
        return bounded(node.left, low, node.value) && bounded(node.right, node.value, high);
    }

    /**
     * The first node that breaks the rule, written with the interval it was allowed.
     *
     * <p>An empty answer means the tree is a search tree. The interval is open, so a value equal
     * to an ancestor is a violation as well.</p>
     */
    public String firstViolation() {
        return violation(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static String violation(BstNode node, long low, long high) {
        if (node == null) {
            return "";
        }
        if (node.value <= low || node.value >= high) {
            return "value " + node.value + " outside (" + open(low) + ", " + open(high) + ")";
        }
        String left = violation(node.left, low, node.value);
        if (!left.isEmpty()) {
            return left;
        }
        return violation(node.right, node.value, high);
    }

    private static String open(long bound) {
        if (bound == Long.MIN_VALUE) {
            return "none below";
        }
        if (bound == Long.MAX_VALUE) {
            return "none above";
        }
        return Long.toString(bound);
    }

    /** The values in sorted order that sit on the wrong side of their neighbour, if any. */
    public int[] inversions() {
        int[] order = inorder();
        List<Integer> out = new ArrayList<>();
        for (int i = 1; i < order.length; i++) {
            if (order[i] <= order[i - 1]) {
                out.add(order[i - 1]);
                out.add(order[i]);
            }
        }
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    public int steps() {
        return steps;
    }

    public int visits() {
        return visits;
    }

    public void reset() {
        steps = 0;
        visits = 0;
    }
}
