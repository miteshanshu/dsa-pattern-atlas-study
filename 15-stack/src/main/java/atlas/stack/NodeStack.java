package atlas.stack;

/**
 * A stack of ints kept as a chain whose head is the top.
 * A write is one assignment to a link or to the head reference.
 */
public final class NodeStack {
    private static final class Node {
        final int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head;
    private int size;
    private int writes;
    private int nodes;

    public void push(int value) {
        head = new Node(value, head);
        writes += 2;
        nodes++;
        size++;
    }

    public int pop() {
        if (size == 0) {
            throw new IllegalStateException("pop from an empty stack");
        }
        int value = head.value;
        head = head.next;
        writes++;
        size--;
        return value;
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("peek at an empty stack");
        }
        return head.value;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int writes() {
        return writes;
    }

    public int nodes() {
        return nodes;
    }

    /** The contents from the bottom to the top, for printing. */
    public String contents() {
        int[] values = new int[size];
        int at = 0;
        for (Node walk = head; walk != null; walk = walk.next) {
            values[at++] = walk.value;
        }
        StringBuilder out = new StringBuilder();
        for (int i = values.length - 1; i >= 0; i--) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(values[i]);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }
}
