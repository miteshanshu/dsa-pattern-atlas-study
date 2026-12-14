public final class AddTwo {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static Node addTwoNumbers(Node a, Node b) {
        return add(a, b, 0);
    }

    private static Node add(Node a, Node b, int carry) {
        if (a == null && b == null && carry == 0) return null;
        int sum = carry + (a == null ? 0 : a.value) + (b == null ? 0 : b.value);
        Node node = new Node(sum % 10);
        node.next = add(a == null ? null : a.next, b == null ? null : b.next, sum / 10);
        return node;
    }
}
