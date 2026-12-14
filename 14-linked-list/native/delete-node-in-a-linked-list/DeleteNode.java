/** Problem 237, standalone: copy the next value into the given node and unlink the next node. */
public final class DeleteNode {
    /** One node: a value and the node after it. */
    public static final class Node {
        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }

    public void deleteNode(Node node) {
        if (node == null || node.next == null) {
            return;
        }
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
