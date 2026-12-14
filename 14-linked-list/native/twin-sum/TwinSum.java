public final class TwinSum {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static int pairSum(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node second = reverse(slow);
        int best = Integer.MIN_VALUE;
        Node front = head;
        Node back = second;
        while (back != null) {
            best = Math.max(best, front.value + back.value);
            front = front.next;
            back = back.next;
        }
        reverse(second);
        return best;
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
