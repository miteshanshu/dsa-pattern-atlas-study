package atlas.atcount;

/** A node of the complete tree that is counted: one value and two references. */
public final class CountNode {

    public final int value;
    public CountNode left;
    public CountNode right;

    public CountNode(int value) {
        this.value = value;
    }

    public CountNode(int value, CountNode left, CountNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
