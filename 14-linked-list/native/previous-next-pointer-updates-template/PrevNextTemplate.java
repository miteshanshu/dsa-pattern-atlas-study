/**
 * Linking and unlinking nodes of a doubly linked list, standalone: an append, an insert after a node, an insert before
 * a node, a removal, a move to the front and a size walk. Every call keeps its counters: steps counts the nodes
 * visited, saves counts the references read into a local variable before a field was overwritten, and writes counts the
 * pointer fields assigned, the head and tail fields included.
 */
public final class PrevNextTemplate {

    /** One node: a value, the node before it and the node after it. */
    public static final class Node {
        public int value;
        public Node prev;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;
    private int steps;
    private int saves;
    private int writes;

    public Node head() {
        return head;
    }

    public Node tail() {
        return tail;
    }

    public int size() {
        return size;
    }

    public int steps() {
        return steps;
    }

    public int saves() {
        return saves;
    }

    public int writes() {
        return writes;
    }

    public void reset() {
        steps = 0;
        saves = 0;
        writes = 0;
    }

    public void addLast(int value) {
        Node fresh = new Node(value);
        writes++;
        fresh.prev = tail;
        if (tail == null) {
            writes++;
            head = fresh;
            writes++;
            tail = fresh;
        } else {
            writes++;
            tail.next = fresh;
            writes++;
            tail = fresh;
        }
        size++;
    }

    public void linkAfter(Node anchor, Node fresh) {
        if (anchor == null || fresh == null) {
            throw new IllegalArgumentException("linkAfter needs two nodes");
        }
        Node next = anchor.next;
        saves++;
        writes++;
        fresh.prev = anchor;
        writes++;
        fresh.next = next;
        writes++;
        anchor.next = fresh;
        if (next == null) {
            writes++;
            tail = fresh;
        } else {
            writes++;
            next.prev = fresh;
        }
        size++;
    }

    public void linkBefore(Node anchor, Node fresh) {
        if (anchor == null || fresh == null) {
            throw new IllegalArgumentException("linkBefore needs two nodes");
        }
        Node previous = anchor.prev;
        saves++;
        writes++;
        fresh.next = anchor;
        writes++;
        fresh.prev = previous;
        writes++;
        anchor.prev = fresh;
        if (previous == null) {
            writes++;
            head = fresh;
        } else {
            writes++;
            previous.next = fresh;
        }
        size++;
    }

    public void unlink(Node node) {
        if (node == null) {
            throw new IllegalArgumentException("unlink needs a node");
        }
        Node previous = node.prev;
        saves++;
        Node next = node.next;
        saves++;
        if (previous == null) {
            writes++;
            head = next;
        } else {
            writes++;
            previous.next = next;
        }
        if (next == null) {
            writes++;
            tail = previous;
        } else {
            writes++;
            next.prev = previous;
        }
        size--;
    }

    public void moveToFront(Node node) {
        if (node == null) {
            throw new IllegalArgumentException("moveToFront needs a node");
        }
        if (node == head) {
            return;
        }
        Node previous = node.prev;
        saves++;
        Node next = node.next;
        saves++;
        writes++;
        previous.next = next;
        if (next == null) {
            writes++;
            tail = previous;
        } else {
            writes++;
            next.prev = previous;
        }
        writes++;
        node.prev = null;
        writes++;
        node.next = head;
        writes++;
        head.prev = node;
        writes++;
        head = node;
    }

    public Node find(int value) {
        for (Node node = head; node != null; node = node.next) {
            steps++;
            if (node.value == value) {
                return node;
            }
        }
        return null;
    }

    public boolean linksOk() {
        if (head == null) {
            return tail == null && size == 0;
        }
        if (head.prev != null || tail.next != null) {
            return false;
        }
        Node last = null;
        int count = 0;
        for (Node node = head; node != null; node = node.next) {
            if (node.prev != last || (last != null && last.next != node)) {
                return false;
            }
            last = node;
            count++;
        }
        return last == tail && count == size;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int index = 0;
        for (Node node = head; node != null; node = node.next) {
            out[index++] = node.value;
        }
        return out;
    }
}
