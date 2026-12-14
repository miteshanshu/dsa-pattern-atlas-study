package atlas.atdp;

/** A node of the tree the tree-DP walks read: one value and two references. */
public final class DpNode {

    public final int value;
    public DpNode left;
    public DpNode right;

    public DpNode(int value) {
        this.value = value;
    }

    public DpNode(int value, DpNode left, DpNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
