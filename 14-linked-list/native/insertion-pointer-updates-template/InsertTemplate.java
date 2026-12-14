public final class InsertTemplate {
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

    public int size() {
        return size;
    }

    public long steps() {
        return steps;
    }

    public long writes() {
        return writes;
    }

    public void reset() {
        steps = 0;
        writes = 0;
    }

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        writes++;
        head = node;
        if (tail == null) tail = node;
        size++;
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

    public boolean insertAfter(int target, int value) {
        Node before = head;
        while (before != null && before.value != target) {
            before = before.next;
            steps++;
        }
        steps++;
        if (before == null) return false;
        Node node = new Node(value);
        node.next = before.next;
        writes++;
        before.next = node;
        writes++;
        if (before == tail) tail = node;
        size++;
        return true;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int i = 0;
        for (Node node = head; node != null && i < size; node = node.next) out[i++] = node.value;
        return out;
    }
}
