/** ListNode is supplied by the judge. Existing nodes are relinked, not copied. */
class Solution {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        ListNode remaining = head;
        while (remaining != null) {
            ListNode node = remaining;
            remaining = node.next;
            if (tail == dummy || tail.val <= node.val) {
                tail.next = node;
                tail = node;
                tail.next = null;
            } else {
                ListNode before = dummy;
                // Pass equal keys so their original identity order stays unchanged.
                while (before.next != null && before.next.val <= node.val) {
                    before = before.next;
                }
                node.next = before.next;
                before.next = node;
            }
        }
        return dummy.next;
    }
}
