package atlas.atlca;

/** A node of the tree the ancestor walks read: one value and two references. */
public final class LcaNode {

    public final int value;
    public LcaNode left;
    public LcaNode right;

    public LcaNode(int value) {
        this.value = value;
    }

    public LcaNode(int value, LcaNode left, LcaNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
