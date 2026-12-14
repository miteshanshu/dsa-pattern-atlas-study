/** Problem 2181, standalone: one walk that adds the values between two zeros and starts a node per run. */
public final class MergeZeros {
    /** One node: a value and the node after it. */
    public static final class Node {
        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node mergeNodes(Node head) {
        if (head == null) {
            return null;
        }
        Node guard = new Node(0);
        Node tail = guard;
        int running = 0;
        for (Node node = head.next; node != null; node = node.next) {
            if (node.val == 0) {
                if (running > 0 || tail != guard) {
                    tail.next = new Node(running);
                    tail = tail.next;
                }
                running = 0;
            } else {
                running += node.val;
            }
        }
        return guard.next;
    }
}
