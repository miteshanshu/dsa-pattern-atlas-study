package atlas.ilist;

public final class InsertList {
    private InsNode head;
    private InsNode tail;
    private int size;
    private long steps;
    private long writes;
    private long saves;

    public int size() { return size; }
    public InsNode head() { return head; }
    public InsNode tail() { return tail; }
    public long steps() { return steps; }
    public long writes() { return writes; }
    public long saves() { return saves; }
    public void resetCounters() { steps = 0; writes = 0; saves = 0; }

    public void addFirst(int value) {
        InsNode node = new InsNode(value);
        node.next = head;
        writes++;
        head = node;
        if (tail == null) tail = node;
        size++;
    }

    public void addLast(int value) {
        InsNode node = new InsNode(value);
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

    public void addLastByWalk(int value) {
        InsNode node = new InsNode(value);
        if (head == null) {
            head = node;
            tail = node;
            size++;
            return;
        }
        InsNode last = head;
        steps++;
        while (last.next != null) {
            last = last.next;
            steps++;
        }
        last.next = node;
        writes++;
        tail = node;
        size++;
    }

    public void insertAt(int index, int value) {
        if (index < 0 || index > size) throw new IllegalArgumentException("index " + index);
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }
        InsNode before = nodeBefore(index);
        InsNode node = new InsNode(value);
        node.next = before.next;
        writes++;
        before.next = node;
        writes++;
        size++;
    }

    public void insertAfterValue(int target, int value) {
        InsNode before = head;
        while (before != null && before.value != target) {
            before = before.next;
            steps++;
        }
        steps++;
        if (before == null) throw new IllegalStateException("no node " + target);
        InsNode node = new InsNode(value);
        node.next = before.next;
        writes++;
        before.next = node;
        writes++;
        if (before == tail) tail = node;
        size++;
    }

    public void insertSorted(int value) {
        if (head == null || value < head.value) {
            addFirst(value);
            return;
        }
        InsNode before = head;
        steps++;
        while (before.next != null && before.next.value < value) {
            before = before.next;
            steps++;
        }
        InsNode node = new InsNode(value);
        node.next = before.next;
        writes++;
        before.next = node;
        writes++;
        if (before == tail) tail = node;
        size++;
    }

    public int[] toArray() {
        int[] out = new int[size];
        InsNode current = head;
        int i = 0;
        while (current != null && i < size) {
            out[i++] = current.value;
            current = current.next;
        }
        return out;
    }

    private InsNode nodeBefore(int index) {
        InsNode before = head;
        steps++;
        for (int i = 0; i < index - 1; i++) {
            before = before.next;
            steps++;
        }
        return before;
    }

    public static InsertList of(int... values) {
        InsertList list = new InsertList();
        for (int value : values) list.addLast(value);
        return list;
    }
}
