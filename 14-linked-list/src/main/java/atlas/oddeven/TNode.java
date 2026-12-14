package atlas.oddeven;

/** One node of the forest problem: a value and two children. */
public final class TNode {
    public int value;
    public TNode left;
    public TNode right;

    public TNode(int value) {
        this.value = value;
    }

    public TNode(int value, TNode left, TNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
