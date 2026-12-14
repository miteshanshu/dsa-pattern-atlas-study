package atlas.cycremove;

import java.util.HashMap;
import java.util.Map;

public final class CopyRandom138 {
    public static final class Node {
        public int value;
        public Node next;
        public Node random;

        public Node(int value) {
            this.value = value;
        }
    }

    private CopyRandom138() {
    }

    public static Node copyRandomList(Node head) {
        if (head == null) return null;
        Map<Node, Node> copies = new HashMap<>();
        for (Node node = head; node != null; node = node.next) {
            copies.put(node, new Node(node.value));
        }
        for (Node node = head; node != null; node = node.next) {
            Node copy = copies.get(node);
            copy.next = node.next == null ? null : copies.get(node.next);
            copy.random = node.random == null ? null : copies.get(node.random);
        }
        return copies.get(head);
    }
}
