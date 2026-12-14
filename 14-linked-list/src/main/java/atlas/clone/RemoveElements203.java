package atlas.clone;

/** Problem 203, Remove Linked List Elements: drop every node whose value matches. */
public final class RemoveElements203 {
    public ListNode removeElements(ListNode head, int value) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode walk = dummy;
        while (walk.next != null) {
            if (walk.next.value == value) {
                walk.next = walk.next.next;
            } else {
                walk = walk.next;
            }
        }
        return dummy.next;
    }
}
