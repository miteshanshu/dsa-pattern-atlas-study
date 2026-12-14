package atlas.atflat;

/** A node of the tree that is flattened: one value and two references, both of which are rewritten. */
public final class FlatNode {

    public final int value;
    public FlatNode left;
    public FlatNode right;

    public FlatNode(int value) {
        this.value = value;
    }

    public FlatNode(int value, FlatNode left, FlatNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
