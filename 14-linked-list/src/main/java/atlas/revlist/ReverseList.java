package atlas.revlist;

public final class ReverseList {
    private RevNode head;
    private int size;
    private long steps;
    private long writes;
    private long valueWrites;

    public static ReverseList of(int... values) {
        ReverseList list = new ReverseList();
        for (int value : values) list.addLast(value);
        return list;
    }

    public RevNode head() { return head; }
    public int size() { return size; }
    public long steps() { return steps; }
    public long writes() { return writes; }
    public long valueWrites() { return valueWrites; }
    public void resetCounters() { steps = 0; writes = 0; valueWrites = 0; }

    public void addLast(int value) {
        RevNode node = new RevNode(value);
        if (head == null) {
            head = node;
            size++;
            return;
        }
        RevNode current = head;
        while (current.next != null) current = current.next;
        current.next = node;
        size++;
    }

    public int[] toArray() {
        return RevNodeArray.toArray(head);
    }

    public RevNode reverse() {
        RevNode previous = null;
        RevNode current = head;
        while (current != null) {
            steps++;
            RevNode next = current.next;
            current.next = previous;
            writes++;
            previous = current;
            current = next;
        }
        head = previous;
        return head;
    }

    public RevNode reverseFrom(int left, int right) {
        if (left < 1 || right > size || left > right) {
            throw new IllegalArgumentException("range " + left + " to " + right);
        }
        RevNode before = null;
        RevNode current = head;
        for (int index = 1; index < left; index++) {
            steps++;
            before = current;
            current = current.next;
        }
        RevNode segmentTail = current;
        RevNode previous = null;
        for (int i = 0; i <= right - left; i++) {
            steps++;
            RevNode next = current.next;
            current.next = previous;
            writes++;
            previous = current;
            current = next;
        }
        if (before == null) {
            head = previous;
        } else {
            before.next = previous;
            writes++;
        }
        segmentTail.next = current;
        writes++;
        return head;
    }

    public RevNode reverseInGroups(int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k " + k);
        }
        RevNode before = null;
        RevNode current = head;
        while (current != null) {
            int length = 0;
            RevNode probe = current;
            while (probe != null && length < k) {
                probe = probe.next;
                length++;
                steps++;
            }
            if (length < k) break;
            RevNode groupTail = current;
            RevNode previous = null;
            RevNode node = current;
            for (int i = 0; i < length; i++) {
                steps++;
                RevNode next = node.next;
                node.next = previous;
                writes++;
                previous = node;
                node = next;
            }
            if (before == null) {
                head = previous;
            } else {
                before.next = previous;
                writes++;
            }
            groupTail.next = probe;
            writes++;
            before = groupTail;
            current = probe;
        }
        return head;
    }

    public RevNode reverseByValues() {
        int[] values = toArray();
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            int keep = values[left];
            values[left] = values[right];
            values[right] = keep;
            valueWrites += 2;
            left++;
            right--;
        }
        RevNode node = head;
        for (int value : values) {
            node.value = value;
            node = node.next;
        }
        return head;
    }
}
