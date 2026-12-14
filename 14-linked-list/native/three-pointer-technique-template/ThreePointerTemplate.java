public final class ThreePointerTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node head;
    private long steps;
    private long writes;

    public long steps() {
        return steps;
    }

    public long writes() {
        return writes;
    }

    public void reset() {
        steps = 0;
        writes = 0;
    }

    public Node reverse() {
        Node previous = null;
        Node current = head;
        while (current != null) {
            steps++;
            Node next = current.next;
            current.next = previous;
            writes++;
            previous = current;
            current = next;
        }
        head = previous;
        return head;
    }

    public Node reverseFrom(int left, int right) {
        Node before = null;
        Node current = head;
        for (int index = 1; index < left; index++) {
            steps++;
            before = current;
            current = current.next;
        }
        Node segmentTail = current;
        Node previous = null;
        for (int i = 0; i <= right - left; i++) {
            steps++;
            Node next = current.next;
            current.next = previous;
            writes++;
            previous = current;
            current = next;
        }
        if (before == null) {
            head = previous;
        } else {
            before.next = previous;
            writes++;
        }
        segmentTail.next = current;
        writes++;
        return head;
    }
}
