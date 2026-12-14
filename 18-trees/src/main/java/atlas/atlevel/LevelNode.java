package atlas.atlevel;

/** A node of the tree the level order walk reads: one value and two references. */
public final class LevelNode {

    public final int value;
    public LevelNode left;
    public LevelNode right;

    public LevelNode(int value) {
        this.value = value;
    }

    public LevelNode(int value, LevelNode left, LevelNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
