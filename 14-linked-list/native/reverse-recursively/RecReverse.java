public final class RecReverse {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static Node reverse(Node head) {
        if (head == null || head.next == null) return head;
        Node rest = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return rest;
    }

    public static Node reverseFirstK(Node head, int k) {
        if (head == null || k <= 1 || head.next == null) return head;
        Node[] after = new Node[1];
        Node rest = reverseK(head.next, k - 1, after);
        head.next.next = head;
        head.next = after[0];
        return rest;
    }

    private static Node reverseK(Node node, int remaining, Node[] after) {
        if (node == null) return null;
        if (remaining <= 1 || node.next == null) {
            after[0] = node.next;
            return node;
        }
        Node rest = reverseK(node.next, remaining - 1, after);
        node.next.next = node;
        node.next = after[0];
        return rest;
    }
}
