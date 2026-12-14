package atlas.attop;

/** A node of the tree the view walks read: one value and two references. */
public final class TopNode {

    public final int value;
    public TopNode left;
    public TopNode right;

    public TopNode(int value) {
        this.value = value;
    }

    public TopNode(int value, TopNode left, TopNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
