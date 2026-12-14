class Solution {
    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow);
        int best = Integer.MIN_VALUE;
        ListNode front = head;
        ListNode back = second;
        while (back != null) {
            best = Math.max(best, front.val + back.val);
            front = front.next;
            back = back.next;
        }
        reverse(second);
        return best;
    }

    private ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
