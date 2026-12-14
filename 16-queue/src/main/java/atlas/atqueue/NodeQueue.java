package atlas.atqueue;

/**
 * A queue as a chain: a head reference to poll from and a tail reference to offer at, so both
 * operations touch two links and nothing is ever copied.
 */
public final class NodeQueue {
    private static final class Node {
        final int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;
    private int offers;
    private int polls;
    private int peak;

    public void offer(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
        offers++;
        peak = Math.max(peak, size);
    }

    public int poll() {
        if (head == null) {
            throw new IllegalStateException("the queue is empty");
        }
        int value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        polls++;
        return value;
    }

    public int peek() {
        if (head == null) {
            throw new IllegalStateException("the queue is empty");
        }
        return head.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public QueueStats stats() {
        return new QueueStats(offers, polls, 0, peak);
    }
}
