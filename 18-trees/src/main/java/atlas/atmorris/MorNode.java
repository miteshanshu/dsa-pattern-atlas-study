package atlas.atmorris;

/** A node of the tree a threaded walk borrows: one value and two references. */
public final class MorNode {

    public final int value;
    public MorNode left;
    public MorNode right;

    public MorNode(int value) {
        this.value = value;
    }

    public MorNode(int value, MorNode left, MorNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
