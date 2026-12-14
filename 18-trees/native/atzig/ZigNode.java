package atlas.atzig;

/** A node of the tree the zigzag walk reads: one value and two references. */
public final class ZigNode {

    public final int value;
    public ZigNode left;
    public ZigNode right;

    public ZigNode(int value) {
        this.value = value;
    }

    public ZigNode(int value, ZigNode left, ZigNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
