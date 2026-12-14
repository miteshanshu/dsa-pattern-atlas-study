package atlas.removen;

/** One node of a singly linked list of integers. */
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
