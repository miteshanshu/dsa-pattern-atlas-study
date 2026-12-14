package atlas.mergetwo;

/**
 * Merges two chains that are each sorted in non-decreasing order.
 * Equal values come from the left chain first, so the merge is stable.
 */
public final class SortedMerger {
    private int comparisons;
    private int links;
    private int steps;

    public int comparisons() {
        return comparisons;
    }

    public int links() {
        return links;
    }

    public int steps() {
        return steps;
    }

    public void reset() {
        comparisons = 0;
        links = 0;
        steps = 0;
    }

    /** Dummy head, one tail pointer, splice the survivors at the end. */
    public MgNode mergeTwo(MgNode a, MgNode b) {
        MgNode dummy = new MgNode(0);
        MgNode tail = dummy;
        while (a != null && b != null) {
            comparisons++;
            steps++;
            if (a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            links++;
            tail = tail.next;
        }
        MgNode rest = (a != null) ? a : b;
        if (rest != null) {
            tail.next = rest;
            links++;
        }
        return dummy.next;
    }

    /** Same merge with the first node chosen outside the loop, so no dummy exists. */
    public MgNode mergeByHead(MgNode a, MgNode b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        MgNode head;
        comparisons++;
        if (a.value <= b.value) {
            head = a;
            a = a.next;
        } else {
            head = b;
            b = b.next;
        }
        steps++;
        MgNode tail = head;
        while (a != null && b != null) {
            comparisons++;
            steps++;
            if (a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            links++;
            tail = tail.next;
        }
        MgNode rest = (a != null) ? a : b;
        if (rest != null) {
            tail.next = rest;
            links++;
        }
        return head;
    }

    /** Recursive merge: the smaller head is kept and its next is merged. */
    public MgNode mergeRecursive(MgNode a, MgNode b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        comparisons++;
        steps++;
        if (a.value <= b.value) {
            a.next = mergeRecursive(a.next, b);
            links++;
            return a;
        }
        b.next = mergeRecursive(a, b.next);
        links++;
        return b;
    }
}
