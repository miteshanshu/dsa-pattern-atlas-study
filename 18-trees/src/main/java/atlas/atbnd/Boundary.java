package atlas.atbnd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The boundary of a tree read in three parts: the left edge, the leaves, and the right edge. */
public final class Boundary {

    private int lefts;
    private int leaves;
    private int rights;

    public int lefts() {
        return lefts;
    }

    public int leaves() {
        return leaves;
    }

    public int rights() {
        return rights;
    }

    /** The boundary values anticlockwise from the root, with no value twice. */
    public List<Integer> boundary(BndNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        found.add(root.value);
        if (root.left == null && root.right == null) {
            return found;
        }
        edge(root.left, true, found);
        gatherLeaves(root.left, found);
        gatherLeaves(root.right, found);
        List<Integer> right = new ArrayList<>();
        edge(root.right, false, right);
        Collections.reverse(right);
        found.addAll(right);
        return found;
    }

    private void edge(BndNode node, boolean leftSide, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            return;
        }
        found.add(node.value);
        if (leftSide) {
            lefts++;
            edge(node.left != null ? node.left : node.right, true, found);
        } else {
            rights++;
            edge(node.right != null ? node.right : node.left, false, found);
        }
    }

    private void gatherLeaves(BndNode node, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            found.add(node.value);
            leaves++;
            return;
        }
        gatherLeaves(node.left, found);
        gatherLeaves(node.right, found);
    }

    private void reset() {
        lefts = 0;
        leaves = 0;
        rights = 0;
    }
}
