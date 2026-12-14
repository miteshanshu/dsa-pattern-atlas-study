/**
 * Walking and rewiring a singly linked list, standalone: a size walk that only reads links, an insert after a node, a
 * remove by value and a reverse. Every call keeps its counters: steps counts the nodes visited, writes counts the link
 * assignments, and saves counts the next references read into a local variable before they were overwritten.
 */
public final class ListPointerTemplate {
    /** One node: a value and the node after it. */
    public static final class Node {
        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }

    private int steps;
    private int writes;
    private int saves;

    public static Node build(int[] values) {
        Node head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            Node fresh = new Node(values[i]);
            fresh.next = head;
            head = fresh;
        }
        return head;
    }

    public int size(Node head) {
        reset();
        int count = 0;
        for (Node node = head; node != null; node = node.next) {
            steps++;
            count++;
        }
        return count;
    }

    public Node insertAfter(Node node, int value) {
        reset();
        if (node == null) {
            return null;
        }
        Node fresh = new Node(value);
        Node following = node.next;
        saves++;
        fresh.next = following;
        writes++;
        node.next = fresh;
        writes++;
        return fresh;
    }

    public Node removeValue(Node head, int value) {
        reset();
        while (head != null && head.val == value) {
            steps++;
            head = head.next;
            writes++;
        }
        Node node = head;
        while (node != null && node.next != null) {
            steps++;
            if (node.next.val == value) {
                node.next = node.next.next;
                writes++;
            } else {
                node = node.next;
            }
        }
        return head;
    }

    public Node reverse(Node head) {
        reset();
        Node previous = null;
        Node current = head;
        while (current != null) {
            steps++;
            Node following = current.next;
            saves++;
            current.next = previous;
            writes++;
            previous = current;
            current = following;
        }
        return previous;
    }

    public int steps() { return steps; }

    public int writes() { return writes; }

    public int saves() { return saves; }

    private void reset() {
        steps = 0;
        writes = 0;
        saves = 0;
    }
}
