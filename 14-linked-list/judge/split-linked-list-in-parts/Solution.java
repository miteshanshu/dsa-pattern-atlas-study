class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        int base = length / k;
        int extra = length % k;
        ListNode[] parts = new ListNode[k];
        ListNode node = head;
        for (int part = 0; part < k; part++) {
            int take = base + (part < extra ? 1 : 0);
            if (take == 0) {
                parts[part] = null;
                continue;
            }
            parts[part] = node;
            for (int step = 1; step < take; step++) {
                node = node.next;
            }
            ListNode following = node.next;
            node.next = null;
            node = following;
        }
        return parts;
    }
}
