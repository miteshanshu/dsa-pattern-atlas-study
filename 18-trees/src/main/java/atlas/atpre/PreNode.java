package atlas.atpre;

/** A node of the tree the preorder walk reads: one value and two references. */
public final class PreNode {

    public final int value;
    public PreNode left;
    public PreNode right;

    public PreNode(int value) {
        this.value = value;
    }

    public PreNode(int value, PreNode left, PreNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
