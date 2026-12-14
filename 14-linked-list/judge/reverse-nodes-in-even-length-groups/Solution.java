class Solution {
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode before = null;
        ListNode current = head;
        int size = 1;
        while (current != null) {
            int length = 0;
            ListNode probe = current;
            ListNode groupLast = current;
            while (probe != null && length < size) {
                groupLast = probe;
                probe = probe.next;
                length++;
            }
            ListNode groupTail = current;
            if (length % 2 == 0) {
                ListNode previous = null;
                ListNode node = current;
                for (int i = 0; i < length; i++) {
                    ListNode next = node.next;
                    node.next = previous;
                    previous = node;
                    node = next;
                }
                if (before == null) {
                    head = previous;
                } else {
                    before.next = previous;
                }
                groupTail.next = probe;
                before = groupTail;
            } else {
                before = groupLast;
            }
            current = probe;
            size++;
        }
        return head;
    }
}
