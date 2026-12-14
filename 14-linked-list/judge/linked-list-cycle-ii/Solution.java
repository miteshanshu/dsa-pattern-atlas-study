class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode fromHead = head;
                while (fromHead != slow) {
                    fromHead = fromHead.next;
                    slow = slow.next;
                }
                return fromHead;
            }
        }
        return null;
    }
}
