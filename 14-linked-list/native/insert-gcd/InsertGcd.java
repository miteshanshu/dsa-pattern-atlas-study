public final class InsertGcd {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node insert(Node head) {
        Node node = head;
        while (node != null && node.next != null) {
            Node between = new Node(gcd(node.value, node.next.value));
            between.next = node.next;
            node.next = between;
            node = between.next;
        }
        return head;
    }

    public int gcd(int a, int b) {
        while (b != 0) {
            int rest = a % b;
            a = b;
            b = rest;
        }
        return Math.abs(a);
    }
}
