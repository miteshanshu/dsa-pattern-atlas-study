package atlas.atcode;

/** A node of the tree a codec writes out and reads back: one value and two references. */
public final class CodeNode {

    public final int value;
    public CodeNode left;
    public CodeNode right;

    public CodeNode(int value) {
        this.value = value;
    }

    public CodeNode(int value, CodeNode left, CodeNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
