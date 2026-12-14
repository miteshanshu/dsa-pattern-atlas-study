class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        if (head == null) return null;
        ListNode slow = head;
        ListNode fast = head;
        ListNode before = null;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            before = slow;
            slow = slow.next;
        }
        TreeNode root = new TreeNode(slow.val);
        if (before != null) {
            before.next = null;
            root.left = sortedListToBST(head);
        }
        root.right = sortedListToBST(slow.next);
        return root;
    }
}
