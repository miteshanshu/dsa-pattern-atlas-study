package atlas.flatten;

/** A two way node, used only by the two practice problems of this lesson. */
public final class Branch {
    public final int value;
    public Branch left;
    public Branch right;

    public Branch(int value) {
        this.value = value;
    }

    public Branch(int value, Branch left, Branch right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
