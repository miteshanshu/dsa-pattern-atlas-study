/**
 * Walking and turning a circular singly linked list, standalone: an append, a counted walk, a sum, an insert after a
 * node, a removal after a node and a rotation that costs one write. Every call keeps its counters: steps counts the
 * nodes visited and writes counts the next fields assigned, the head field of the list included.
 */
public final class CircularTemplate {

    /** One node: a value and the next node. The last node points back at the head. */
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }
    private Node head;
    private int size;
    private int steps;
    private int writes;

    public Node head() {
        return head;
    }

    public int size() {
        return size;
    }

    public int steps() {
        return steps;
    }

    public int writes() {
        return writes;
    }

    public void reset() {
        steps = 0;
        writes = 0;
    }

    public static CircularTemplate of(int... values) {
        CircularTemplate list = new CircularTemplate();
        for (int value : values) {
            list.addLast(value);
        }
        list.reset();
        return list;
    }

    public Node addLast(int value) {
        Node fresh = new Node(value);
        if (head == null) {
            writes++;
            head = fresh;
            writes++;
            fresh.next = fresh;
        } else {
            Node tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            writes++;
            fresh.next = tail.next;
            writes++;
            tail.next = fresh;
        }
        size++;
        return fresh;
    }

    public int walkSize() {
        int count = 0;
        Node node = head;
        if (node != null) {
            do {
                steps++;
                count++;
                node = node.next;
            } while (node != head);
        }
        return count;
    }

    public int sum() {
        int total = 0;
        Node node = head;
        for (int visited = 0; visited < size; visited++) {
            steps++;
            total += node.value;
            node = node.next;
        }
        return total;
    }

    /** Inserts after a node. No tail field is needed: inserting after the last node makes the new node the last. */
    public Node insertAfter(Node node, int value) {
        if (node == null) {
            throw new IllegalArgumentException("insertAfter needs a node");
        }
        Node fresh = new Node(value);
        writes++;
        fresh.next = node.next;
        writes++;
        node.next = fresh;
        size++;
        return fresh;
    }

    public Node removeAfter(Node node) {
        if (node == null || size == 0) {
            throw new IllegalArgumentException("removeAfter needs a node in a list");
        }
        if (size == 1) {
            writes++;
            head = null;
            size--;
            return node;
        }
        Node victim = node.next;
        writes++;
        node.next = victim.next;
        if (victim == head) {
            writes++;
            head = victim.next;
        }
        size--;
        return victim;
    }

    /** Turns the circle so that the node size minus k places after the head becomes the new head. */
    public void rotate(int k) {
        if (size == 0) {
            return;
        }
        int shift = k % size;
        if (shift == 0) {
            return;
        }
        Node node = head;
        for (int moved = 0; moved < size - shift; moved++) {
            node = node.next;
            steps++;
        }
        writes++;
        head = node;
    }

    public boolean isCircular() {
        if (head == null) {
            return size == 0;
        }
        int count = 0;
        Node node = head;
        do {
            count++;
            if (count > size) {
                return false;
            }
            node = node.next;
        } while (node != head);
        return count == size;
    }

    public int[] toArray() {
        int[] out = new int[size];
        Node node = head;
        for (int index = 0; index < size; index++) {
            out[index] = node.value;
            node = node.next;
        }
        return out;
    }

    /** Removes every k th node of the circle one, two, ..., n and answers the order, the survivor last. */
    public static int[] josephus(int n, int k) {
        CircularTemplate circle = CircularTemplate.of(sequence(n));
        int[] order = new int[n];
        int at = 0;
        Node before = circle.head;
        while (before.next != circle.head) {
            before = before.next;
        }
        while (circle.size > 1) {
            for (int step = 1; step < k; step++) {
                before = before.next;
            }
            Node victim = before.next;
            order[at++] = victim.value;
            before.next = victim.next;
            if (victim == circle.head) {
                circle.head = victim.next;
            }
            circle.size--;
        }
        order[at] = before.value;
        return order;
    }

    private static int[] sequence(int n) {
        int[] values = new int[n];
        for (int index = 0; index < n; index++) {
            values[index] = index + 1;
        }
        return values;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        Node node = head;
        for (int index = 0; index < size; index++) {
            if (index > 0) {
                text.append(", ");
            }
            text.append(node.value);
            node = node.next;
        }
        return text.append("]").toString();
    }
}
