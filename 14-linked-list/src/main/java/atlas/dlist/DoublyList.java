package atlas.dlist;

/**
 * A doubly linked list that counts what it costs. A step is one node visited, a save is one
 * pointer read into a local before anything is overwritten, and a write is one pointer field
 * assigned, including the head and tail fields of the list itself.
 */
public final class DoublyList {
    private DoublyNode head;
    private DoublyNode tail;
    private int size;
    private long steps;
    private long saves;
    private long writes;

    public DoublyNode head() {
        return head;
    }

    public DoublyNode tail() {
        return tail;
    }

    public int size() {
        return size;
    }

    public long steps() {
        return steps;
    }

    public long saves() {
        return saves;
    }

    public long writes() {
        return writes;
    }

    public void resetCounters() {
        steps = 0;
        saves = 0;
        writes = 0;
    }

    public static DoublyList of(int... values) {
        DoublyList list = new DoublyList();
        for (int value : values) {
            list.addLast(value);
        }
        list.resetCounters();
        return list;
    }

    public int walkSize() {
        int count = 0;
        for (DoublyNode node = head; node != null; node = node.next) {
            steps++;
            count++;
        }
        return count;
    }

    public int sumForward() {
        int total = 0;
        for (DoublyNode node = head; node != null; node = node.next) {
            steps++;
            total += node.value;
        }
        return total;
    }

    public int sumBackward() {
        int total = 0;
        for (DoublyNode node = tail; node != null; node = node.prev) {
            steps++;
            total += node.value;
        }
        return total;
    }

    public DoublyNode addFirst(int value) {
        DoublyNode node = new DoublyNode(value);
        writes++;
        node.next = head;
        if (head == null) {
            writes++;
            head = node;
            writes++;
            tail = node;
        } else {
            writes++;
            head.prev = node;
            writes++;
            head = node;
        }
        size++;
        return node;
    }

    public DoublyNode addLast(int value) {
        DoublyNode node = new DoublyNode(value);
        writes++;
        node.prev = tail;
        if (tail == null) {
            writes++;
            head = node;
            writes++;
            tail = node;
        } else {
            writes++;
            tail.next = node;
            writes++;
            tail = node;
        }
        size++;
        return node;
    }

    public DoublyNode insertAfter(DoublyNode node, int value) {
        if (node == null) {
            throw new IllegalArgumentException("insertAfter needs a node");
        }
        DoublyNode next = node.next;
        saves++;
        DoublyNode fresh = new DoublyNode(value);
        writes++;
        fresh.prev = node;
        writes++;
        fresh.next = next;
        writes++;
        node.next = fresh;
        if (next == null) {
            writes++;
            tail = fresh;
        } else {
            writes++;
            next.prev = fresh;
        }
        size++;
        return fresh;
    }

    public DoublyNode insertBefore(DoublyNode node, int value) {
        if (node == null) {
            throw new IllegalArgumentException("insertBefore needs a node");
        }
        DoublyNode previous = node.prev;
        saves++;
        DoublyNode fresh = new DoublyNode(value);
        writes++;
        fresh.next = node;
        writes++;
        fresh.prev = previous;
        writes++;
        node.prev = fresh;
        if (previous == null) {
            writes++;
            head = fresh;
        } else {
            writes++;
            previous.next = fresh;
        }
        size++;
        return fresh;
    }

    public void removeNode(DoublyNode node) {
        if (node == null) {
            throw new IllegalArgumentException("removeNode needs a node");
        }
        DoublyNode previous = node.prev;
        saves++;
        DoublyNode next = node.next;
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

    public boolean removeValue(int value) {
        for (DoublyNode node = head; node != null; node = node.next) {
            steps++;
            if (node.value == value) {
                removeNode(node);
                return true;
            }
        }
        return false;
    }

    /** Moves an existing node to the front without making a new one and without a walk. */
    public void moveToFront(DoublyNode node) {
        if (node == null) {
            throw new IllegalArgumentException("moveToFront needs a node");
        }
        if (node == head) {
            return;
        }
        DoublyNode previous = node.prev;
        saves++;
        DoublyNode next = node.next;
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

    public DoublyNode find(int value) {
        for (DoublyNode node = head; node != null; node = node.next) {
            steps++;
            if (node.value == value) {
                return node;
            }
        }
        return null;
    }

    /** True when every node agrees with both of its neighbours and both ends are closed. */
    public boolean linksOk() {
        if (head == null) {
            return tail == null && size == 0;
        }
        if (head.prev != null || tail.next != null) {
            return false;
        }
        DoublyNode last = null;
        int count = 0;
        for (DoublyNode node = head; node != null; node = node.next) {
            if (node.prev != last) {
                return false;
            }
            if (last != null && last.next != node) {
                return false;
            }
            last = node;
            count++;
        }
        return last == tail && count == size;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        for (DoublyNode node = head; node != null; node = node.next) {
            if (node != head) {
                text.append(", ");
            }
            text.append(node.value);
        }
        return text.append("]").toString();
    }
}
