public final class ReorderList {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void reorderList(Node head) {
        if (head == null) return;
        int size = 0;
        for (Node node = head; node != null; node = node.next) size++;
        Node[] front = {head};
        interleave(front, head, size, 1);
        front[0].next = null;
    }

    private static void interleave(Node[] front, Node node, int size, int index) {
        if (node == null) return;
        interleave(front, node.next, size, index + 1);
        if (index > (size + 1) / 2) {
            Node first = front[0];
            Node nextFirst = first.next;
            first.next = node;
            node.next = nextFirst;
            front[0] = nextFirst;
        }
    }
}
