package atlas.atbld;

/** A node of the tree the two traversals are read into: one value and two references. */
public final class BldNode {

    public final int value;
    public BldNode left;
    public BldNode right;

    public BldNode(int value) {
        this.value = value;
    }

    public BldNode(int value, BldNode left, BldNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
