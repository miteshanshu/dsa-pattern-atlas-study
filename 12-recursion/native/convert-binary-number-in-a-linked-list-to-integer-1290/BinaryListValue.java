/** Standalone solution: a call is given a node and the value of the bits before it. It doubles that value and adds its bit, then calls on the next node. At the end of the list the value is the answer. */
public final class BinaryListValue {
    /** A singly linked list node. */
    public static final class ListNode {
        public int val;
        public ListNode next;
        public ListNode(int val) { this.val = val; }
    }

    public int getDecimalValue(ListNode head) {
        return go(head, 0);
    }

    private int go(ListNode node, int acc) {
        if (node == null) return acc;
        return go(node.next, acc * 2 + node.val);
    }
}
