public final class EvenGroups {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static Node reverseEvenLengthGroups(Node head) {
        Node before = null;
        Node current = head;
        int size = 1;
        while (current != null) {
            int length = 0;
            Node probe = current;
            Node groupLast = current;
            while (probe != null && length < size) {
                groupLast = probe;
                probe = probe.next;
                length++;
            }
            Node groupTail = current;
            if (length % 2 == 0) {
                Node previous = null;
                Node node = current;
                for (int i = 0; i < length; i++) {
                    Node next = node.next;
                    node.next = previous;
                    previous = node;
                    node = next;
                }
                if (before == null) {
                    head = previous;
                } else {
                    before.next = previous;
                }
                groupTail.next = probe;
                before = groupTail;
            } else {
                before = groupLast;
            }
            current = probe;
            size++;
        }
        return head;
    }
}
