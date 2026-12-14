package atlas.sllist;

/**
 * Problem 2181: a list of values separated by zeros, with a zero at each end. Every run of values between two zeros is
 * replaced by one node holding their sum. The walk reads one node at a time, adds to the running total, and starts a
 * fresh output node whenever it meets a zero.
 */
public final class MergeZeros2181 {
    public ListNode mergeNodes(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode guard = new ListNode(0);
        ListNode tail = guard;
        int running = 0;
        for (ListNode node = head.next; node != null; node = node.next) {
            if (node.val == 0) {
                if (running > 0 || tail != guard) {
                    tail.next = new ListNode(running);
                    tail = tail.next;
                }
                running = 0;
            } else {
                running += node.val;
            }
        }
        return guard.next;
    }
}
