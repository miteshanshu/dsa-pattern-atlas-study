package atlas.tails;

/** A singly linked list node for the practice problem on bits. */
public final class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val) { this.val = val; }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /** Builds a list from the given values, or null for no values. */
    public static ListNode of(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) head = new ListNode(values[i], head);
        return head;
    }
}
