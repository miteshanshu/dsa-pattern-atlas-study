class Solution {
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
