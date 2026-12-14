package atlas.atmin;

/** A node of the tree the minimum depth walks read: one value and two references. */
public final class MinNode {

    public final int value;
    public MinNode left;
    public MinNode right;

    public MinNode(int value) {
        this.value = value;
    }

    public MinNode(int value, MinNode left, MinNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
