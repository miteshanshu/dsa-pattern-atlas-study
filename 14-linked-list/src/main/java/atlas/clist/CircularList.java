package atlas.clist;

/**
 * A circular singly linked list that counts what it costs. A step is one node visited and a write is one next field
 * assigned, the head field of the list included. The last node points back at the head, so a walk has to stop by a
 * count instead of by running out of nodes.
 */
public final class CircularList {
    private CircularNode head;
    private int size;
    private long steps;
    private long writes;

    public CircularNode head() {
        return head;
    }

    public int size() {
        return size;
    }

    public long steps() {
        return steps;
    }

    public long writes() {
        return writes;
    }

    public void resetCounters() {
        steps = 0;
        writes = 0;
    }

    public static CircularList of(int... values) {
        CircularList list = new CircularList();
        for (int value : values) {
            list.addLast(value);
        }
        list.resetCounters();
        return list;
    }

    public CircularNode addLast(int value) {
        CircularNode fresh = new CircularNode(value);
        if (head == null) {
            writes++;
            head = fresh;
            writes++;
            fresh.next = fresh;
        } else {
            CircularNode tail = head;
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
        CircularNode node = head;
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
        CircularNode node = head;
        for (int visited = 0; visited < size; visited++) {
            steps++;
            total += node.value;
            node = node.next;
        }
        return total;
    }

    /** Inserts after a node. No tail field is needed: inserting after the last node makes the new node the last. */
    public CircularNode insertAfter(CircularNode node, int value) {
        if (node == null) {
            throw new IllegalArgumentException("insertAfter needs a node");
        }
        CircularNode fresh = new CircularNode(value);
        writes++;
        fresh.next = node.next;
        writes++;
        node.next = fresh;
        size++;
        return fresh;
    }

    public CircularNode removeAfter(CircularNode node) {
        if (node == null || size == 0) {
            throw new IllegalArgumentException("removeAfter needs a node in a list");
        }
        if (size == 1) {
            writes++;
            head = null;
            size--;
            return node;
        }
        CircularNode victim = node.next;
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
        CircularNode node = head;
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
        CircularNode node = head;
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
        CircularNode node = head;
        for (int index = 0; index < size; index++) {
            out[index] = node.value;
            node = node.next;
        }
        return out;
    }

    /** Removes every k th node of the circle one, two, ..., n and answers the order, the survivor last. */
    public static int[] josephus(int n, int k) {
        CircularList circle = CircularList.of(sequence(n));
        int[] order = new int[n];
        int at = 0;
        CircularNode before = circle.head;
        while (before.next != circle.head) {
            before = before.next;
        }
        while (circle.size > 1) {
            for (int step = 1; step < k; step++) {
                before = before.next;
            }
            CircularNode victim = before.next;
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
        CircularNode node = head;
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
