package atlas.atlrv;

/** A node of the tree the two views read: one value and two references. */
public final class LrvNode {

    public final int value;
    public LrvNode left;
    public LrvNode right;

    public LrvNode(int value) {
        this.value = value;
    }

    public LrvNode(int value, LrvNode left, LrvNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
