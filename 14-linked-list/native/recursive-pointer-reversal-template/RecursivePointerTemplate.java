public final class RecursivePointerTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node head;
    private long calls;
    private long writes;

    public long calls() {
        return calls;
    }

    public long writes() {
        return writes;
    }

    public void reset() {
        calls = 0;
        writes = 0;
    }

    public Node reverse() {
        head = reverseFrom(head);
        return head;
    }

    private Node reverseFrom(Node node) {
        calls++;
        if (node == null || node.next == null) return node;
        Node rest = reverseFrom(node.next);
        node.next.next = node;
        writes++;
        node.next = null;
        writes++;
        return rest;
    }

    public Node reverseFirstK(int k) {
        Node[] after = new Node[1];
        head = reverseK(head, k, after);
        return head;
    }

    private Node reverseK(Node node, int remaining, Node[] after) {
        calls++;
        if (node == null) return null;
        if (remaining <= 1 || node.next == null) {
            after[0] = node.next;
            return node;
        }
        Node rest = reverseK(node.next, remaining - 1, after);
        node.next.next = node;
        writes++;
        node.next = after[0];
        writes++;
        return rest;
    }
}
