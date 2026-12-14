package atlas.lifoops;

/**
 * A stack of ints kept as a chain whose head is the top.
 * A write is one assignment to a link or to the head reference, and a read is one value taken from the head.
 */
public final class LifoStack implements LifoOps {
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
    private int reads;

    @Override
    public void push(int value) {
        head = new Node(value, head);
        writes += 2;
        size++;
    }

    @Override
    public int pop() {
        if (size == 0) {
            throw new IllegalStateException("pop from an empty stack");
        }
        int value = head.value;
        reads++;
        head = head.next;
        writes++;
        size--;
        return value;
    }

    @Override
    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("peek at an empty stack");
        }
        reads++;
        return head.value;
    }

    /** The top without removing it, or the fallback when there is nothing to look at. */
    public int peekOr(int fallback) {
        return size == 0 ? fallback : peek();
    }

    @Override
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int writes() {
        return writes;
    }

    public int reads() {
        return reads;
    }

    /** The contents from the bottom to the top, for printing. */
    @Override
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
