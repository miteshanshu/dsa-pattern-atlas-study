package atlas.mergek;

/** One node of a singly linked list of integers. */
public final class KNode {
    public int value;
    public KNode next;

    public KNode(int value) {
        this.value = value;
    }

    public KNode(int value, KNode next) {
        this.value = value;
        this.next = next;
    }
}
