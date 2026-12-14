package atlas.atbal;

/** A node of the tree the bottom-up walks read: one value and two references. */
public final class BalNode {

    public final int value;
    public BalNode left;
    public BalNode right;

    public BalNode(int value) {
        this.value = value;
    }

    public BalNode(int value, BalNode left, BalNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
