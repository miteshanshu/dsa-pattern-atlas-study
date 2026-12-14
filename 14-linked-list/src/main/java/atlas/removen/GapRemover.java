package atlas.removen;

/**
 * Removes the n-th node from the end of a chain three ways: by counting the length first,
 * by holding two pointers one gap apart in a single pass, and by copying the values out.
 * A node is identified by its position from the end, counted from one, so n equal to the
 * length removes the head and n equal to one removes the last node.
 */
public final class GapRemover {
    private int moves;
    private int writes;
    private int passes;

    public int moves() {
        return moves;
    }

    public int writes() {
        return writes;
    }

    public int passes() {
        return passes;
    }

    public void reset() {
        moves = 0;
        writes = 0;
        passes = 0;
    }

    public RNode removeTwoPass(RNode head, int n) {
        reset();
        passes = 2;
        int length = 0;
        for (RNode node = head; node != null; node = node.next) {
            length++;
            moves++;
        }
        RNode dummy = new RNode(0, head);
        RNode before = dummy;
        for (int step = 0; step < length - n; step++) {
            before = before.next;
            moves++;
        }
        before.next = before.next.next;
        writes++;
        return dummy.next;
    }

    public RNode removeGap(RNode head, int n) {
        reset();
        passes = 1;
        RNode dummy = new RNode(0, head);
        RNode lead = dummy;
        for (int step = 0; step < n + 1; step++) {
            lead = lead.next;
            moves++;
        }
        RNode trail = dummy;
        while (lead != null) {
            lead = lead.next;
            moves++;
            trail = trail.next;
            moves++;
        }
        trail.next = trail.next.next;
        writes++;
        return dummy.next;
    }

    public RNode removeByValues(RNode head, int n) {
        reset();
        passes = 2;
        int[] values = RNodeList.values(head);
        moves += values.length;
        int drop = values.length - n;
        RNode dummy = new RNode(0);
        RNode tail = dummy;
        for (int i = 0; i < values.length; i++) {
            if (i == drop) {
                continue;
            }
            tail.next = new RNode(values[i]);
            tail = tail.next;
            writes++;
        }
        return dummy.next;
    }

    public static RNode copyOf(RNode head) {
        RNode dummy = new RNode(0);
        RNode tail = dummy;
        for (RNode node = head; node != null; node = node.next) {
            tail.next = new RNode(node.value);
            tail = tail.next;
        }
        return dummy.next;
    }
}
