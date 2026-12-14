package atlas.sllist;

/**
 * Problem 2487: remove every node that has a larger value somewhere to its right. The list is reversed first, so the
 * values on the right become the values already seen, and one walk keeps the largest value seen so far and keeps only
 * the nodes that reach it. The kept nodes are collected in reverse order and reversed back at the end.
 */
public final class RemoveNodes2487 {
    public ListNode removeNodes(ListNode head) {
        ListNode node = reverse(head);
        ListNode guard = new ListNode(0);
        ListNode tail = guard;
        int best = -1;
        while (node != null) {
            if (node.val >= best) {
                best = node.val;
                tail.next = new ListNode(node.val);
                tail = tail.next;
            }
            node = node.next;
        }
        return reverse(guard.next);
    }

    private ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode following = current.next;
            current.next = previous;
            previous = current;
            current = following;
        }
        return previous;
    }
}
