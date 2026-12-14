package atlas.atbst;

import java.util.ArrayDeque;

/**
 * The two readings that decide whether a shape obeys the ordering rule.
 *
 * <p>The bounded reading carries an open interval down from the root, so a value that is too
 * small for an ancestor far above it is caught at the node itself. The ordered reading walks the
 * shape in order and refuses any value that does not increase, which is the same rule seen from
 * the sequence rather than from the intervals. Both are here, as a recursion and as a loop, so
 * the two can be compared rather than described.</p>
 */
public final class BstValidate {

    private int visits;

    /** The bounded reading, starting with an interval open at both ends. */
    public boolean bounded(BstNode root) {
        return bounded(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean bounded(BstNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        visits++;
        if (node.value <= low || node.value >= high) {
            return false;
        }
        return bounded(node.left, low, node.value) && bounded(node.right, node.value, high);
    }

    /** The ordered reading as a recursion, one visit per node until a value fails to increase. */
    public boolean inorder(BstNode root) {
        long[] previous = {Long.MIN_VALUE};
        return inorder(root, previous);
    }

    private boolean inorder(BstNode node, long[] previous) {
        if (node == null) {
            return true;
        }
        if (!inorder(node.left, previous)) {
            return false;
        }
        visits++;
        if (node.value <= previous[0]) {
            return false;
        }
        previous[0] = node.value;
        return inorder(node.right, previous);
    }

    /** The same ordered reading as a loop over an explicit stack, with no pending calls. */
    public boolean inorderStack(BstNode root) {
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        long previous = Long.MIN_VALUE;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            visits++;
            if (node.value <= previous) {
                return false;
            }
            previous = node.value;
            node = node.right;
        }
        return true;
    }

    /** The first node the bounded reading refuses, written with the interval it was allowed. */
    public String boundedViolation(BstNode root) {
        return boundedViolation(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private String boundedViolation(BstNode node, long low, long high) {
        if (node == null) {
            return "";
        }
        if (node.value <= low || node.value >= high) {
            return "value " + node.value + " outside (" + open(low) + ", " + open(high) + ")";
        }
        String left = boundedViolation(node.left, low, node.value);
        if (!left.isEmpty()) {
            return left;
        }
        return boundedViolation(node.right, node.value, high);
    }

    /** The first pair the ordered reading refuses, as the smaller value written after the larger. */
    public String inorderViolation(BstNode root) {
        long[] previous = {Long.MIN_VALUE};
        return inorderViolation(root, previous);
    }

    private String inorderViolation(BstNode node, long[] previous) {
        if (node == null) {
            return "";
        }
        String left = inorderViolation(node.left, previous);
        if (!left.isEmpty()) {
            return left;
        }
        visits++;
        if (node.value <= previous[0]) {
            return node.value + " after " + previous[0];
        }
        previous[0] = node.value;
        return inorderViolation(node.right, previous);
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

    public int visits() {
        return visits;
    }

    public void reset() {
        visits = 0;
    }
}
