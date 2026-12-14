public final class DeleteTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node head;
    public Node tail;
    private int size;
    private long steps;
    private long writes;
    private long saves;

    public int size() {
        return size;
    }

    public long steps() {
        return steps;
    }

    public long writes() {
        return writes;
    }

    public long saves() {
        return saves;
    }

    public void reset() {
        steps = 0;
        writes = 0;
        saves = 0;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
            tail = node;
            size++;
            return;
        }
        tail.next = node;
        writes++;
        tail = node;
        size++;
    }

    public int removeFirst() {
        if (head == null) throw new IllegalStateException("empty list");
        int value = head.value;
        head = head.next;
        writes++;
        if (head == null) tail = null;
        size--;
        return value;
    }

    public boolean removeValue(int target) {
        Node previous = null;
        Node current = head;
        while (current != null) {
            steps++;
            if (current.value == target) break;
            previous = current;
            current = current.next;
        }
        if (current == null) return false;
        if (previous == null) {
            head = current.next;
            writes++;
            if (head == null) tail = null;
        } else {
            previous.next = current.next;
            writes++;
            if (current == tail) tail = previous;
        }
        size--;
        return true;
    }

    public int removeAll(int target) {
        Node previous = null;
        Node current = head;
        int removed = 0;
        while (current != null) {
            steps++;
            if (current.value == target) {
                Node next = current.next;
                saves++;
                if (previous == null) {
                    head = next;
                    writes++;
                } else {
                    previous.next = next;
                    writes++;
                }
                if (current == tail) tail = previous;
                size--;
                removed++;
                current = next;
            } else {
                previous = current;
                current = current.next;
            }
        }
        return removed;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int i = 0;
        for (Node node = head; node != null && i < size; node = node.next) out[i++] = node.value;
        return out;
    }
}
