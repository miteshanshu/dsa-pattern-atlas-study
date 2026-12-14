/** Trusted finite chains only. This standalone class never writes a next link. */
public final class PathSwitchTemplate {
    private PathSwitchTemplate() { }
    public static final class Node {
        public final int value;
        public Node next;
        public Node(int value) { this.value = value; }
    }
    public static Node intersection(Node headA, Node headB) {
        Node a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }
}
