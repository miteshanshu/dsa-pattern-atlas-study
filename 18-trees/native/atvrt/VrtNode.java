package atlas.atvrt;

/** A node of the tree the column walk reads: one value and two references. */
public final class VrtNode {

    public final int value;
    public VrtNode left;
    public VrtNode right;

    public VrtNode(int value) {
        this.value = value;
    }

    public VrtNode(int value, VrtNode left, VrtNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
