class Solution {
    public ListNode sortList(ListNode head) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) n++;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        for (long width = 1; width < n; width *= 2) {
            ListNode previous = dummy, current = dummy.next;
            while (current != null) {
                ListNode left = current;
                ListNode right = cut(left, (int) width);
                current = cut(right, (int) width);
                while (left != null && right != null) {
                    if (left.val <= right.val) {
                        previous.next = left; left = left.next;
                    } else {
                        previous.next = right; right = right.next;
                    }
                    previous = previous.next;
                }
                previous.next = left != null ? left : right;
                while (previous.next != null) previous = previous.next;
                previous.next = current;
            }
        }
        return dummy.next;
    }
    private ListNode cut(ListNode start, int length) {
        if (start == null) return null;
        for (int i = 1; i < length && start.next != null; i++) start = start.next;
        ListNode next = start.next;
        start.next = null;
        return next;
    }
}
