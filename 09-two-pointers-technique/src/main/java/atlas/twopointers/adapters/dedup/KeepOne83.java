package atlas.twopointers.adapters.dedup;

public final class KeepOne83 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode kept = head;
        while (kept != null) {
            ListNode after = kept.next;
            while (after != null && after.val == kept.val) after = after.next;
            kept.next = after;
            kept = after;
        }
        return head;
    }
}
