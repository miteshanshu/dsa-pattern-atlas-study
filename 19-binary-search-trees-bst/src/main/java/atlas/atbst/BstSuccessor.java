package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * The successor and the predecessor of a value, found by the right subtree or by the ancestors.
 *
 * <p>The successor of a value is the next value of the order. Two cases answer it: when the node
 * has a right subtree, its successor is the leftmost value of that subtree, because everything
 * there is larger and the leftmost is the smallest of them; when it has none, the successor is the
 * lowest ancestor on whose left the node lies, which is the first ancestor larger than it whose
 * left side holds it. The descent can track that ancestor while it looks for the value, so one
 * pass answers the question.</p>
 */
public final class BstSuccessor {

    private int steps;
    private final List<Integer> path = new ArrayList<>();

    /** The next value of the order, or null when the value is absent or is the largest. */
    public Integer successor(BstNode root, int value) {
        BstNode node = root;
        BstNode ancestor = null;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value < node.value) {
                ancestor = node;
                node = node.left;
            } else if (value > node.value) {
                node = node.right;
            } else {
                if (node.right != null) {
                    return leftmost(node.right);
                }
                return ancestor == null ? null : ancestor.value;
            }
        }
        return null;
    }

    /** The previous value of the order, or null when the value is absent or is the smallest. */
    public Integer predecessor(BstNode root, int value) {
        BstNode node = root;
        BstNode ancestor = null;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value > node.value) {
                ancestor = node;
                node = node.right;
            } else if (value < node.value) {
                node = node.left;
            } else {
                if (node.left != null) {
                    return rightmost(node.left);
                }
                return ancestor == null ? null : ancestor.value;
            }
        }
        return null;
    }

    private int leftmost(BstNode node) {
        while (node.left != null) {
            steps++;
            path.add(node.left.value);
            node = node.left;
        }
        return node.value;
    }

    private int rightmost(BstNode node) {
        while (node.right != null) {
            steps++;
            path.add(node.right.value);
            node = node.right;
        }
        return node.value;
    }

    /** Both neighbours of one value, written as the pair they are. */
    public String both(BstNode root, int value) {
        reset();
        Integer previous = predecessor(root, value);
        int previousSteps = steps;
        reset();
        Integer next = successor(root, value);
        return "predecessor " + (previous == null ? "none" : previous) + " in " + previousSteps
                + " steps, successor " + (next == null ? "none" : next) + " in " + steps + " steps";
    }

    /** The values the search compared, from the root down. */
    public int[] visited() {
        return path.stream().mapToInt(Integer::intValue).toArray();
    }

    public int steps() {
        return steps;
    }

    public void reset() {
        steps = 0;
        path.clear();
    }
}
