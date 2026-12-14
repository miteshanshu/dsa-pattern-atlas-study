package atlas.mergek;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Merges any number of chains that are each sorted in non-decreasing order.
 * Equal values come from the chain that is polled first, which is the one whose head was pushed first.
 */
public final class KWayMerger {
    private int polls;
    private int pushes;
    private int comparisons;
    private int writes;

    public int polls() {
        return polls;
    }

    public int pushes() {
        return pushes;
    }

    public int comparisons() {
        return comparisons;
    }

    public int writes() {
        return writes;
    }

    public void reset() {
        polls = 0;
        pushes = 0;
        comparisons = 0;
        writes = 0;
    }

    /** One head per chain in a min heap; each poll is followed by that chain's next node. */
    public KNode mergeHeap(List<KNode> heads) {
        PriorityQueue<KNode> frontier = new PriorityQueue<>(Comparator.comparingInt(node -> node.value));
        for (KNode head : heads) {
            if (head != null) {
                frontier.add(head);
                pushes++;
            }
        }
        KNode dummy = new KNode(0);
        KNode tail = dummy;
        while (!frontier.isEmpty()) {
            KNode node = frontier.poll();
            polls++;
            tail.next = node;
            writes++;
            tail = node;
            if (node.next != null) {
                frontier.add(node.next);
                pushes++;
            }
        }
        return dummy.next;
    }

    /** Halve the list of chains, merge each half, then merge the two results. */
    public KNode mergeDivide(List<KNode> heads) {
        if (heads.isEmpty()) {
            return null;
        }
        return divide(heads, 0, heads.size());
    }

    private KNode divide(List<KNode> heads, int from, int to) {
        if (to - from == 1) {
            return heads.get(from);
        }
        int middle = (from + to) / 2;
        KNode left = divide(heads, from, middle);
        KNode right = divide(heads, middle, to);
        return mergeTwo(left, right);
    }

    /** Merge the chains one at a time from the left, which grows a chain that is merged again. */
    public KNode mergeSequential(List<KNode> heads) {
        KNode merged = null;
        for (KNode head : heads) {
            merged = mergeTwo(merged, head);
        }
        return merged;
    }

    /** The two-chain merge of the row before this one, counted the same way. */
    public KNode mergeTwo(KNode a, KNode b) {
        KNode dummy = new KNode(0);
        KNode tail = dummy;
        while (a != null && b != null) {
            comparisons++;
            if (a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            writes++;
            tail = tail.next;
        }
        KNode rest = (a != null) ? a : b;
        if (rest != null) {
            tail.next = rest;
            writes++;
        }
        return dummy.next;
    }

    public static List<KNode> copyOf(List<KNode> heads) {
        List<KNode> copy = new ArrayList<>();
        for (KNode head : heads) {
            copy.add(KNodeArray.of(KNodeArray.values(head)));
        }
        return copy;
    }
}
