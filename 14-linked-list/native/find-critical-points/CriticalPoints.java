public final class CriticalPoints {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static int[] nodesBetweenCriticalPoints(Node head) {
        int[] none = {-1, -1};
        if (head == null || head.next == null || head.next.next == null) return none;
        Node previous = head;
        Node current = head.next;
        int index = 1;
        int firstAt = -1;
        int lastAt = -1;
        int min = Integer.MAX_VALUE;
        while (current.next != null) {
            boolean peak = current.value > previous.value && current.value > current.next.value;
            boolean trough = current.value < previous.value && current.value < current.next.value;
            if (peak || trough) {
                if (firstAt < 0) {
                    firstAt = index;
                } else {
                    min = Math.min(min, index - lastAt);
                }
                lastAt = index;
            }
            previous = current;
            current = current.next;
            index++;
        }
        if (firstAt < 0 || firstAt == lastAt) return none;
        return new int[] {min, lastAt - firstAt};
    }
}
