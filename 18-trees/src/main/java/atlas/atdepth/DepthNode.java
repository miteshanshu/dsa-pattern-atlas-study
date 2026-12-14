package atlas.atdepth;

/** A node of the tree the depth walks read: one value and two references. */
public final class DepthNode {

    public final int value;
    public DepthNode left;
    public DepthNode right;

    public DepthNode(int value) {
        this.value = value;
    }

    public DepthNode(int value, DepthNode left, DepthNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
