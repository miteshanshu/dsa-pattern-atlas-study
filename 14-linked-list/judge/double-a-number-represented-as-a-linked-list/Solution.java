class Solution {
    public ListNode doubleIt(ListNode head) {
        ListNode reversed = reverse(head);
        int carry = 0;
        for (ListNode node = reversed; node != null; node = node.next) {
            int digit = node.val * 2 + carry;
            node.val = digit % 10;
            carry = digit / 10;
        }
        ListNode result = reverse(reversed);
        if (carry == 0) {
            return result;
        }
        ListNode grown = new ListNode(carry);
        grown.next = result;
        return grown;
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
