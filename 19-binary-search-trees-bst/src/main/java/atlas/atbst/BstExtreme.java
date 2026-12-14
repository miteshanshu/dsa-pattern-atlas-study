package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * The two ends of the tree, read by following one branch instead of walking everything.
 *
 * <p>The smallest value is the last node on the left edge and the largest is the last node on the
 * right edge, because the rule puts every smaller value on the left and every larger value on the
 * right. Following an edge costs its length, which is the height of the tree in the worst case and
 * a single step when the root already is the extreme.</p>
 */
public final class BstExtreme {

    private final List<Integer> path = new ArrayList<>();
    private int steps;

    /** The smallest value, found by following the left edge to its end. */
    public int smallest(BstNode root) {
        if (root == null) {
            throw new IllegalStateException("an empty tree has no smallest value");
        }
        BstNode node = root;
        path.add(node.value);
        while (node.left != null) {
            steps++;
            node = node.left;
            path.add(node.value);
        }
        return node.value;
    }

    /** The largest value, found by following the right edge to its end. */
    public int largest(BstNode root) {
        if (root == null) {
            throw new IllegalStateException("an empty tree has no largest value");
        }
        BstNode node = root;
        path.add(node.value);
        while (node.right != null) {
            steps++;
            node = node.right;
            path.add(node.value);
        }
        return node.value;
    }

    /** The same search as a recursion, one call per edge. */
    public int smallestRecursive(BstNode node) {
        if (node == null) {
            throw new IllegalStateException("an empty tree has no smallest value");
        }
        path.add(node.value);
        if (node.left == null) {
            return node.value;
        }
        steps++;
        return smallestRecursive(node.left);
    }

    /** The largest value as a recursion, the mirror of the smallest. */
    public int largestRecursive(BstNode node) {
        if (node == null) {
            throw new IllegalStateException("an empty tree has no largest value");
        }
        path.add(node.value);
        if (node.right == null) {
            return node.value;
        }
        steps++;
        return largestRecursive(node.right);
    }

    /** The values met on the left edge, from the root down to the smallest. */
    public int[] leftEdge(BstNode root) {
        reset();
        smallest(root);
        return path.stream().mapToInt(Integer::intValue).toArray();
    }

    /** The values met on the right edge, from the root down to the largest. */
    public int[] rightEdge(BstNode root) {
        reset();
        largest(root);
        return path.stream().mapToInt(Integer::intValue).toArray();
    }

    /** The two ends together, with the cost of each edge. */
    public String both(BstNode root) {
        reset();
        int low = smallest(root);
        int lowSteps = steps;
        reset();
        int high = largest(root);
        return low + " in " + lowSteps + " steps, " + high + " in " + steps + " steps";
    }

    public int steps() {
        return steps;
    }

    public void reset() {
        steps = 0;
        path.clear();
    }
}
