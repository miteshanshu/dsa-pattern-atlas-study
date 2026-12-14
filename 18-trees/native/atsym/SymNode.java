package atlas.atsym;

/** A node of the trees a mirror walk compares: one value and two references. */
public final class SymNode {

    public final int value;
    public SymNode left;
    public SymNode right;

    public SymNode(int value) {
        this.value = value;
    }

    public SymNode(int value, SymNode left, SymNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
