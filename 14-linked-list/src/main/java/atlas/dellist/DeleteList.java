package atlas.dellist;

public final class DeleteList {
    private DelNode head;
    private DelNode tail;
    private int size;
    private long steps;
    private long writes;
    private long saves;

    public int size() { return size; }
    public DelNode head() { return head; }
    public DelNode tail() { return tail; }
    public long steps() { return steps; }
    public long writes() { return writes; }
    public long saves() { return saves; }
    public void resetCounters() { steps = 0; writes = 0; saves = 0; }

    public void addLast(int value) {
        DelNode node = new DelNode(value);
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
        DelNode previous = null;
        DelNode current = head;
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
        DelNode previous = null;
        DelNode current = head;
        int removed = 0;
        while (current != null) {
            steps++;
            if (current.value == target) {
                DelNode next = current.next;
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

    public int removeAt(int index) {
        if (index < 0 || index >= size) throw new IllegalArgumentException("index " + index);
        DelNode previous = null;
        DelNode current = head;
        for (int i = 0; i < index; i++) {
            previous = current;
            current = current.next;
            steps++;
        }
        steps++;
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
        return current.value;
    }

    public int removeDuplicates() {
        int removed = 0;
        DelNode current = head;
        while (current != null && current.next != null) {
            steps++;
            if (current.value == current.next.value) {
                current.next = current.next.next;
                writes++;
                if (current.next == null) tail = current;
                size--;
                removed++;
            } else {
                current = current.next;
            }
        }
        return removed;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int i = 0;
        for (DelNode node = head; node != null && i < size; node = node.next) out[i++] = node.value;
        return out;
    }

    public static DeleteList of(int... values) {
        DeleteList list = new DeleteList();
        for (int value : values) list.addLast(value);
        return list;
    }
}
