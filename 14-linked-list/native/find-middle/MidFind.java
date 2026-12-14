public final class MidFind {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    private int steps;
    private int fastSteps;

    public void reset() {
        steps = 0;
        fastSteps = 0;
    }

    public int steps() {
        return steps;
    }

    public int fastSteps() {
        return fastSteps;
    }

    public Node middle(Node head) {
        if (head == null) return null;
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            steps++;
            fast = fast.next.next;
            fastSteps += 2;
        }
        return slow;
    }

    public Node firstMiddle(Node head) {
        if (head == null) return null;
        Node slow = head;
        Node fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            steps++;
            fast = fast.next.next;
            fastSteps += 2;
        }
        return slow;
    }
}
