public final class FloydCycle {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public Node cycleStart(Node head) {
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

    public int cycleLength(Node head) {
        Node meet = meetPoint(head);
        if (meet == null) return 0;
        int length = 1;
        Node walk = meet.next;
        while (walk != meet) {
            walk = walk.next;
            length++;
        }
        return length;
    }

    private Node meetPoint(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return slow;
        }
        return null;
    }
}
