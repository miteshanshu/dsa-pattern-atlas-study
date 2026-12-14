package atlas.atsym;

/** The mirror check: two subtrees are compared with their children crossed. */
public final class SymMirror {

    private int pairs;

    public int pairs() {
        return pairs;
    }

    /** Whether the tree is its own mirror. */
    public boolean symmetric(SymNode root) {
        reset();
        if (root == null) {
            return true;
        }
        return mirror(root.left, root.right);
    }

    private boolean mirror(SymNode a, SymNode b) {
        pairs++;
        if (a == null || b == null) {
            return a == b;
        }
        if (a.value != b.value) {
            return false;
        }
        return mirror(a.left, b.right) && mirror(a.right, b.left);
    }

    /** The tree with every left and right child swapped. */
    public SymNode flipped(SymNode node) {
        if (node == null) {
            return null;
        }
        return new SymNode(node.value, flipped(node.right), flipped(node.left));
    }

    private void reset() {
        pairs = 0;
    }
}
