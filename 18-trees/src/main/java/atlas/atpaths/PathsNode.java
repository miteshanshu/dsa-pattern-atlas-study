package atlas.atpaths;

/** A node of the tree the path walks read: one value and two references. */
public final class PathsNode {

    public final int value;
    public PathsNode left;
    public PathsNode right;

    public PathsNode(int value) {
        this.value = value;
    }

    public PathsNode(int value, PathsNode left, PathsNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
