package atlas.clone;

/** A plain one way node, used by the two practice problems of this lesson. */
public final class ListNode {
    public final int value;
    public ListNode next;

    public ListNode(int value) {
        this.value = value;
    }

    public ListNode(int value, ListNode next) {
        this.value = value;
        this.next = next;
    }
}
