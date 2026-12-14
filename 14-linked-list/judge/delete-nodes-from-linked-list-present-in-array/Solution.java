class Solution {
    public ListNode modifiedList(int[] nums, ListNode head) {
        boolean[] present = new boolean[100001];
        for (int value : nums) {
            present[value] = true;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previous = dummy;
        ListNode current = head;
        while (current != null) {
            if (present[current.val]) {
                previous.next = current.next;
            } else {
                previous = current;
            }
            current = current.next;
        }
        return dummy.next;
    }
}
