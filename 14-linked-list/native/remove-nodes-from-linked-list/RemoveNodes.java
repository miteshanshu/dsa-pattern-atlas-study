/** Problem 2487, standalone: reverse, keep the nodes that reach the largest value seen, reverse back. */
public final class RemoveNodes {
    /** One node: a value and the node after it. */
    public static final class Node {
        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node removeNodes(Node head) {
        Node node = reverse(head);
        Node guard = new Node(0);
        Node tail = guard;
        int best = -1;
        while (node != null) {
            if (node.val >= best) {
                best = node.val;
                tail.next = new Node(node.val);
                tail = tail.next;
            }
            node = node.next;
        }
        return reverse(guard.next);
    }

    private Node reverse(Node head) {
        Node previous = null;
        Node current = head;
        while (current != null) {
            Node following = current.next;
            current.next = previous;
            previous = current;
            current = following;
        }
        return previous;
    }
}
