package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * Deletion by replacement, in both directions the rule allows.
 *
 * <p>Removing a leaf is one link set to null. Removing a node with one child lifts that child into
 * its place. Removing a node with two children cannot lift either child without breaking the
 * order, so the node's value is replaced by its successor, the smallest value of its right
 * subtree, and the successor is then removed from that subtree, where it has no left child and is
 * therefore easy to remove.</p>
 */
public final class BstDelete {

    private final List<Integer> path = new ArrayList<>();
    private int steps;
    private int replacements;

    /** Removes one value and returns the root, replacing a two-child node with its successor. */
    public BstNode delete(BstNode root, int value) {
        return remove(root, value, true);
    }

    /** The same removal, replacing a two-child node with its predecessor instead. */
    public BstNode deleteWithPredecessor(BstNode root, int value) {
        return remove(root, value, false);
    }

    private BstNode remove(BstNode node, int value, boolean successor) {
        if (node == null) {
            return null;
        }
        steps++;
        path.add(node.value);
        if (value < node.value) {
            node.left = remove(node.left, value, successor);
            return node;
        }
        if (value > node.value) {
            node.right = remove(node.right, value, successor);
            return node;
        }
        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }
        replacements++;
        if (successor) {
            int next = smallest(node.right);
            BstNode lifted = new BstNode(next, node.left, node.right);
            lifted.right = remove(lifted.right, next, successor);
            return lifted;
        }
        int previous = largest(node.left);
        BstNode lifted = new BstNode(previous, node.left, node.right);
        lifted.left = remove(lifted.left, previous, successor);
        return lifted;
    }

    /** The smallest value of a subtree, which is the leftmost value below the node. */
    public int smallest(BstNode node) {
        while (node.left != null) {
            steps++;
            node = node.left;
        }
        return node.value;
    }

    /** The largest value of a subtree, which is the rightmost value below the node. */
    public int largest(BstNode node) {
        while (node.right != null) {
            steps++;
            node = node.right;
        }
        return node.value;
    }

    /** The successor of a value: its right subtree's smallest, or the first larger ancestor. */
    public int successor(BstNode root, int value) {
        BstNode node = root;
        Integer best = null;
        while (node != null) {
            steps++;
            if (value < node.value) {
                best = node.value;
                node = node.left;
            } else {
                node = node.right;
            }
        }
        if (best == null) {
            throw new IllegalStateException("no successor for " + value);
        }
        return best;
    }

    /** The predecessor of a value: its left subtree's largest, or the first smaller ancestor. */
    public int predecessor(BstNode root, int value) {
        BstNode node = root;
        Integer best = null;
        while (node != null) {
            steps++;
            if (value > node.value) {
                best = node.value;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        if (best == null) {
            throw new IllegalStateException("no predecessor for " + value);
        }
        return best;
    }

    public int steps() {
        return steps;
    }

    public int replacements() {
        return replacements;
    }

    public void reset() {
        steps = 0;
        replacements = 0;
        path.clear();
    }
}
