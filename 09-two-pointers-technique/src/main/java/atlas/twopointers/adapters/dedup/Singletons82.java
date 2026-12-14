package atlas.twopointers.adapters.dedup;

public final class Singletons82 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previous = dummy, read = head;
        while (read != null) {
            ListNode start = read;
            while (read.next != null && read.next.val == start.val) read = read.next;
            ListNode after = read.next;
            if (start == read) previous = start;
            else previous.next = after;
            read = after;
        }
        return dummy.next;
    }
}
