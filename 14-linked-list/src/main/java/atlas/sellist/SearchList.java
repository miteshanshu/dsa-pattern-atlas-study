package atlas.sellist;

public final class SearchList {
    private SelNode head;
    private SelNode tail;
    private int size;
    private long steps;
    private long compares;

    public int size() { return size; }
    public SelNode head() { return head; }
    public SelNode tail() { return tail; }
    public long steps() { return steps; }
    public long compares() { return compares; }
    public void resetCounters() { steps = 0; compares = 0; }

    public void addLast(int value) {
        SelNode node = new SelNode(value);
        if (head == null) {
            head = node;
            tail = node;
            size++;
            return;
        }
        tail.next = node;
        tail = node;
        size++;
    }

    public int indexOf(int target) {
        SelNode current = head;
        int index = 0;
        while (current != null) {
            steps++;
            compares++;
            if (current.value == target) return index;
            current = current.next;
            index++;
        }
        return -1;
    }

    public boolean contains(int target) {
        return indexOf(target) >= 0;
    }

    public int count(int target) {
        SelNode current = head;
        int found = 0;
        while (current != null) {
            steps++;
            compares++;
            if (current.value == target) found++;
            current = current.next;
        }
        return found;
    }

    public int lastIndexOf(int target) {
        SelNode current = head;
        int index = 0;
        int last = -1;
        while (current != null) {
            steps++;
            compares++;
            if (current.value == target) last = index;
            current = current.next;
            index++;
        }
        return last;
    }

    public int indexOfFrom(int start, int target) {
        if (start < 0 || start > size) throw new IllegalArgumentException("start " + start);
        SelNode current = head;
        int index = 0;
        while (index < start && current != null) {
            steps++;
            current = current.next;
            index++;
        }
        while (current != null) {
            steps++;
            compares++;
            if (current.value == target) return index;
            current = current.next;
            index++;
        }
        return -1;
    }

    public int indexOfSorted(int target) {
        SelNode current = head;
        int index = 0;
        while (current != null) {
            steps++;
            compares++;
            if (current.value == target) return index;
            if (current.value > target) return -1;
            current = current.next;
            index++;
        }
        return -1;
    }

    public int minIndex() {
        if (head == null) return -1;
        SelNode best = head;
        SelNode current = head.next;
        int bestIndex = 0;
        int index = 1;
        steps++;
        while (current != null) {
            steps++;
            compares++;
            if (current.value < best.value) {
                best = current;
                bestIndex = index;
            }
            current = current.next;
            index++;
        }
        return bestIndex;
    }

    public int maxIndex() {
        if (head == null) return -1;
        SelNode best = head;
        SelNode current = head.next;
        int bestIndex = 0;
        int index = 1;
        steps++;
        while (current != null) {
            steps++;
            compares++;
            if (current.value > best.value) {
                best = current;
                bestIndex = index;
            }
            current = current.next;
            index++;
        }
        return bestIndex;
    }

    public int indexOfWithSentinel(int target) {
        if (head == null) {
            steps++;
            compares++;
            return -1;
        }
        SelNode sentinel = new SelNode(target);
        tail.next = sentinel;
        SelNode current = head;
        int index = 0;
        while (true) {
            steps++;
            compares++;
            if (current.value == target) break;
            current = current.next;
            index++;
        }
        tail.next = null;
        if (current == sentinel) return -1;
        return index;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int i = 0;
        for (SelNode node = head; node != null && i < size; node = node.next) out[i++] = node.value;
        return out;
    }

    public static SearchList of(int... values) {
        SearchList list = new SearchList();
        for (int value : values) list.addLast(value);
        return list;
    }
}
