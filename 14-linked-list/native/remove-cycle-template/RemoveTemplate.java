public final class RemoveTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static Node removeCycle(Node head) {
        Node entry = entry(head);
        if (entry == null) return null;
        Node last = entry;
        while (last.next != entry) last = last.next;
        last.next = null;
        return entry;
    }

    public static Node entry(Node head) {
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
}
