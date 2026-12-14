package atlas.atpost;

/** A node of the tree the postorder walk reads: one value and two references. */
public final class PostNode {

    public final int value;
    public PostNode left;
    public PostNode right;

    public PostNode(int value) {
        this.value = value;
    }

    public PostNode(int value, PostNode left, PostNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
