class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode lessDummy = new ListNode(0);
        ListNode moreDummy = new ListNode(0);
        ListNode less = lessDummy;
        ListNode more = moreDummy;
        for (ListNode node = head; node != null; node = node.next) {
            if (node.val < x) {
                less.next = node;
                less = node;
            } else {
                more.next = node;
                more = node;
            }
        }
        more.next = null;
        less.next = moreDummy.next;
        return lessDummy.next;
    }
}
