public final class DoubleIt {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static Node doubleIt(Node head) {
        Node reversed = reverse(head);
        int carry = 0;
        for (Node node = reversed; node != null; node = node.next) {
            int digit = node.value * 2 + carry;
            node.value = digit % 10;
            carry = digit / 10;
        }
        Node result = reverse(reversed);
        if (carry == 0) return result;
        Node grown = new Node(carry);
        grown.next = result;
        return grown;
    }

    private static Node reverse(Node head) {
        Node previous = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
