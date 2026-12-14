class Solution {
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
