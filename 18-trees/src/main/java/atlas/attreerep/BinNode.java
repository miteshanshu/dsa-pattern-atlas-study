package atlas.attreerep;

/** One node of the pointer form: a value and two references, either of which may be missing. */
public final class BinNode {

    public final int value;
    public BinNode left;
    public BinNode right;

    public BinNode(int value) {
        this.value = value;
    }

    public BinNode(int value, BinNode left, BinNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
