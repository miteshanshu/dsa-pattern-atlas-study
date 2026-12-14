class Solution {
    public void reorderList(ListNode head) {
        if (head == null) {
            return;
        }
        int size = 0;
        for (ListNode node = head; node != null; node = node.next) {
            size++;
        }
        ListNode[] front = {head};
        interleave(front, head, size, 1);
        front[0].next = null;
    }

    private void interleave(ListNode[] front, ListNode node, int size, int index) {
        if (node == null) {
            return;
        }
        interleave(front, node.next, size, index + 1);
        if (index > (size + 1) / 2) {
            ListNode first = front[0];
            ListNode nextFirst = first.next;
            first.next = node;
            node.next = nextFirst;
            front[0] = nextFirst;
        }
    }
}
