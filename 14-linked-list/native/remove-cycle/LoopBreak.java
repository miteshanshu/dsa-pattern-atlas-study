public final class LoopBreak {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    private int writes;

    public int writes() {
        return writes;
    }

    public void reset() {
        writes = 0;
    }

    public boolean hasCycle(Node head) {
        return meetPoint(head) != null;
    }

    public Node entry(Node head) {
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

    public int loopLength(Node head) {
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

    public Node removeCycle(Node head) {
        Node entry = entry(head);
        if (entry == null) return null;
        Node last = entry;
        while (last.next != entry) last = last.next;
        last.next = null;
        writes++;
        return entry;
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
