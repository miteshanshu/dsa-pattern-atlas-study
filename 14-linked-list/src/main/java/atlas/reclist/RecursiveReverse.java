package atlas.reclist;

public final class RecursiveReverse {
    private RecNode head;
    private int size;
    private long calls;
    private long writes;
    private long depth;
    private long maxDepth;

    public static RecursiveReverse of(int... values) {
        RecursiveReverse list = new RecursiveReverse();
        for (int value : values) list.addLast(value);
        return list;
    }

    public RecNode head() { return head; }
    public int size() { return size; }
    public long calls() { return calls; }
    public long writes() { return writes; }
    public long maxDepth() { return maxDepth; }
    public void resetCounters() { calls = 0; writes = 0; depth = 0; maxDepth = 0; }

    public void addLast(int value) {
        RecNode node = new RecNode(value);
        if (head == null) {
            head = node;
            size++;
            return;
        }
        RecNode current = head;
        while (current.next != null) current = current.next;
        current.next = node;
        size++;
    }

    public int[] toArray() {
        return RecNodeArray.toArray(head);
    }

    public RecNode reverse() {
        head = reverseFrom(head);
        return head;
    }

    private RecNode reverseFrom(RecNode node) {
        enter();
        try {
            calls++;
            if (node == null || node.next == null) return node;
            RecNode rest = reverseFrom(node.next);
            node.next.next = node;
            writes++;
            node.next = null;
            writes++;
            return rest;
        } finally {
            leave();
        }
    }

    public RecNode reverseWithAccumulator() {
        head = reverseInto(head, null);
        return head;
    }

    private RecNode reverseInto(RecNode node, RecNode done) {
        enter();
        try {
            calls++;
            if (node == null) return done;
            RecNode next = node.next;
            node.next = done;
            writes++;
            return reverseInto(next, node);
        } finally {
            leave();
        }
    }

    public RecNode reverseFirstK(int k) {
        if (k < 0) throw new IllegalArgumentException("k " + k);
        RecNode[] after = new RecNode[1];
        head = reverseK(head, k, after);
        return head;
    }

    private RecNode reverseK(RecNode node, int remaining, RecNode[] after) {
        enter();
        try {
            calls++;
            if (node == null) return null;
            if (remaining <= 1 || node.next == null) {
                after[0] = node.next;
                return node;
            }
            RecNode rest = reverseK(node.next, remaining - 1, after);
            node.next.next = node;
            writes++;
            node.next = after[0];
            writes++;
            return rest;
        } finally {
            leave();
        }
    }

    private void enter() {
        depth++;
        if (depth > maxDepth) maxDepth = depth;
    }

    private void leave() {
        depth--;
    }
}
