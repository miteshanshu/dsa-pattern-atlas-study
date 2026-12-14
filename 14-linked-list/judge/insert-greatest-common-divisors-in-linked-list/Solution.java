class Solution {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode node = head;
        while (node != null && node.next != null) {
            ListNode between = new ListNode(gcd(node.val, node.next.val));
            between.next = node.next;
            node.next = between;
            node = between.next;
        }
        return head;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int rest = a % b;
            a = b;
            b = rest;
        }
        return Math.abs(a);
    }
}
