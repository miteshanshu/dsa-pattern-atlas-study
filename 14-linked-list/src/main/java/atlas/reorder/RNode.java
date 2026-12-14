package atlas.reorder;

/** A node of the reorder lesson: a value and the reference to the node after it. */
public final class RNode {
    public int value;
    public RNode next;

    public RNode(int value) {
        this.value = value;
    }

    public RNode(int value, RNode next) {
        this.value = value;
        this.next = next;
    }
}
