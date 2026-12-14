package atlas.atbnd;

/** A node of the tree the boundary walk reads: one value and two references. */
public final class BndNode {

    public final int value;
    public BndNode left;
    public BndNode right;

    public BndNode(int value) {
        this.value = value;
    }

    public BndNode(int value, BndNode left, BndNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
