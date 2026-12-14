package atlas.rotatelist;

/** A node of the rotate lesson: a value and the reference to the node after it. */
public final class TNode {
    public int value;
    public TNode next;

    public TNode(int value) {
        this.value = value;
    }

    public TNode(int value, TNode next) {
        this.value = value;
        this.next = next;
    }
}
