package atlas.kgroup;

/**
 * Reverses every full group of k nodes and leaves a shorter tail as it is. Three routes: reverse
 * each group by rewiring its links in place, rebuild the chain from per group stacks, and recurse
 * on the rest of the chain after reversing the first group.
 */
public final class KGroupReverser {
    private int moves;
    private int writes;
    private int groups;

    public int moves() {
        return moves;
    }

    public int writes() {
        return writes;
    }

    public int groups() {
        return groups;
    }

    public void reset() {
        moves = 0;
        writes = 0;
        groups = 0;
    }

    public KNode byReversal(KNode head, int k) {
        reset();
        if (head == null || k <= 1) {
            return head;
        }
        KNode dummy = new KNode(0, head);
        KNode before = dummy;
        while (true) {
            KNode groupEnd = before;
            for (int i = 0; i < k && groupEnd != null; i++) {
                groupEnd = groupEnd.next;
                moves++;
            }
            if (groupEnd == null) {
                break;
            }
            before = reverseGroup(before, groupEnd);
            groups++;
        }
        return dummy.next;
    }

    public KNode reverseGroup(KNode before, KNode groupEnd) {
        KNode after = groupEnd.next;
        KNode previous = after;
        KNode node = before.next;
        KNode groupStart = node;
        while (node != after) {
            KNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
            writes++;
            moves++;
        }
        before.next = previous;
        writes++;
        return groupStart;
    }

    public KNode byStack(KNode head, int k) {
        reset();
        if (head == null || k <= 1) {
            return head;
        }
        KNode dummy = new KNode(0);
        KNode tail = dummy;
        KNode node = head;
        KNode[] stack = new KNode[k];
        while (true) {
            int taken = 0;
            KNode probe = node;
            for (int i = 0; i < k && probe != null; i++) {
                stack[taken++] = probe;
                probe = probe.next;
                moves++;
            }
            if (taken < k) {
                break;
            }
            while (taken > 0) {
                tail.next = stack[--taken];
                tail = tail.next;
                writes++;
            }
            node = probe;
            groups++;
        }
        tail.next = node;
        writes++;
        return dummy.next;
    }

    public KNode byRecursion(KNode head, int k) {
        reset();
        return recurse(head, k);
    }

    private KNode recurse(KNode head, int k) {
        KNode probe = head;
        int seen = 0;
        while (probe != null && seen < k) {
            probe = probe.next;
            seen++;
            moves++;
        }
        if (seen < k) {
            return head;
        }
        KNode previous = null;
        KNode node = head;
        for (int i = 0; i < k; i++) {
            KNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
            writes++;
            moves++;
        }
        groups++;
        head.next = recurse(node, k);
        writes++;
        return previous;
    }
}
