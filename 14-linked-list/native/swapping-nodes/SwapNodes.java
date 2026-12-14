public final class SwapNodes {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static Node swapNodes(Node head, int k) {
        Node first = head;
        for (int i = 1; i < k; i++) first = first.next;
        Node ahead = first;
        Node behind = head;
        while (ahead.next != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        int keep = first.value;
        first.value = behind.value;
        behind.value = keep;
        return head;
    }
}
