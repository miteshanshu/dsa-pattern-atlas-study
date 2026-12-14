package atlas.atsim;

/** The simultaneous walk: two trees are stepped together, one node from each. */
public final class SimSame {

    private int pairs;

    public int pairs() {
        return pairs;
    }

    /** Whether the two trees have the same shape and the same values. */
    public boolean same(SimNode one, SimNode other) {
        pairs = 0;
        return step(one, other);
    }

    private boolean step(SimNode one, SimNode other) {
        pairs++;
        if (one == null || other == null) {
            return one == other;
        }
        if (one.value != other.value) {
            return false;
        }
        return step(one.left, other.left) && step(one.right, other.right);
    }

    /** Whether some node of the tree has the other tree's shape and values. */
    public boolean subtree(SimNode root, SimNode part) {
        pairs = 0;
        if (part == null) {
            return true;
        }
        return find(root, part);
    }

    private boolean find(SimNode node, SimNode part) {
        if (node == null) {
            return false;
        }
        if (step(node, part)) {
            return true;
        }
        return find(node.left, part) || find(node.right, part);
    }

    /** A copy of the tree, so a check can compare a tree with itself. */
    public SimNode copy(SimNode node) {
        if (node == null) {
            return null;
        }
        return new SimNode(node.value, copy(node.left), copy(node.right));
    }
}
