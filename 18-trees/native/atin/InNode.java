package atlas.atin;

/** A node of the tree the inorder walk reads: one value and two references. */
public final class InNode {

    public final int value;
    public InNode left;
    public InNode right;

    public InNode(int value) {
        this.value = value;
    }

    public InNode(int value, InNode left, InNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
