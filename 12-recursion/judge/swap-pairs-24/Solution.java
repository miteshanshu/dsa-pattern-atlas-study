/** Exact judge adapter: the call on the list after the first pair runs before the pair is linked, so the second node points to the first and the first points to the already swapped rest. */
class Solution {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode second = head.next;
        head.next = swapPairs(second.next);
        second.next = head;
        return second;
    }
}
