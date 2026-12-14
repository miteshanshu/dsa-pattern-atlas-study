package atlas.atpath;

/** A node of the tree the height-tracking walks read: one value and two references. */
public final class PathNode {

    public final int value;
    public PathNode left;
    public PathNode right;

    public PathNode(int value) {
        this.value = value;
    }

    public PathNode(int value, PathNode left, PathNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
