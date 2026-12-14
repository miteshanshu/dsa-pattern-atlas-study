public final class FloydTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static Node meetPoint(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return slow;
        }
        return null;
    }

    public static Node cycleStart(Node head) {
        Node meet = meetPoint(head);
        if (meet == null) return null;
        Node fromHead = head;
        Node fromMeet = meet;
        while (fromHead != fromMeet) {
            fromHead = fromHead.next;
            fromMeet = fromMeet.next;
        }
        return fromHead;
    }
}
