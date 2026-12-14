public final class Flatten {
    public static final class Node {
        public int val;
        public Node prev;
        public Node next;
        public Node child;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node flatten(Node head) {
        flattenLevel(head);
        return head;
    }

    private Node flattenLevel(Node node) {
        Node current = node;
        Node last = null;
        while (current != null) {
            if (current.child != null) {
                Node childTail = flattenLevel(current.child);
                Node next = current.next;
                current.next = current.child;
                current.child.prev = current;
                childTail.next = next;
                if (next != null) next.prev = childTail;
                current.child = null;
                last = childTail;
                current = childTail;
            } else {
                last = current;
            }
            current = current.next;
        }
        return last;
    }
}
