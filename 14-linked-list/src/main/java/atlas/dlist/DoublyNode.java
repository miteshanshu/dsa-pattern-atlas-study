package atlas.dlist;

/** One node of a doubly linked list: a value, the node before it and the node after it. */
public final class DoublyNode {
    public int value;
    public DoublyNode prev;
    public DoublyNode next;

    public DoublyNode(int value) {
        this.value = value;
    }
}
