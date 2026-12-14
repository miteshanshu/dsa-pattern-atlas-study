package atlas.palindrome;

/** One node of a singly linked list of integers. */
public final class PNode {
    public int value;
    public PNode next;

    public PNode(int value) {
        this.value = value;
    }

    public PNode(int value, PNode next) {
        this.value = value;
        this.next = next;
    }
}
