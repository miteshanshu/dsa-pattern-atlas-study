package atlas.atbtm;

/** A node of the tree a view from below walks: one value and two references. */
public final class BtmNode {

    public final int value;
    public BtmNode left;
    public BtmNode right;

    public BtmNode(int value) {
        this.value = value;
    }

    public BtmNode(int value, BtmNode left, BtmNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
