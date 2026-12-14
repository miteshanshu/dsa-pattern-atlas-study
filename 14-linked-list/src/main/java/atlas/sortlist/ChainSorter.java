package atlas.sortlist;

import java.util.Arrays;

/**
 * Sorts a chain three ways, counting what each route costs.
 * A move is one node visited. A write is one next reference stored. A split is one cut of a chain in two,
 * and a merge is one pass that joins two sorted chains.
 */
public final class ChainSorter {
    private int moves;
    private int writes;
    private int splits;
    private int merges;

    public int moves() {
        return moves;
    }

    public int writes() {
        return writes;
    }

    public int splits() {
        return splits;
    }

    public int merges() {
        return merges;
    }

    private void reset() {
        moves = 0;
        writes = 0;
        splits = 0;
        merges = 0;
    }

    /** Top down merge sort: cut the chain at its middle, sort both halves, then merge them. */
    public SortNode byMergeSort(SortNode head) {
        reset();
        return sort(head);
    }

    private SortNode sort(SortNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        SortNode slow = head;
        SortNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            moves += 2;
        }
        SortNode second = slow.next;
        slow.next = null;
        writes++;
        splits++;
        SortNode left = sort(head);
        SortNode right = sort(second);
        return merge(left, right);
    }

    private SortNode merge(SortNode a, SortNode b) {
        merges++;
        SortNode dummy = new SortNode(0);
        SortNode tail = dummy;
        while (a != null && b != null) {
            if (a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
            writes++;
            moves++;
        }
        tail.next = a != null ? a : b;
        writes++;
        return dummy.next;
    }

    /** Bottom up merge sort: join runs of one, then two, then four, without cutting the chain recursively. */
    public SortNode byBottomUp(SortNode head) {
        reset();
        int width = 1;
        int size = SortChain.length(head);
        SortNode dummy = new SortNode(0);
        dummy.next = head;
        while (width < size) {
            SortNode tail = dummy;
            SortNode current = dummy.next;
            while (current != null) {
                SortNode left = current;
                SortNode right = cut(left, width);
                current = cut(right, width);
                tail.next = merge(left, right);
                while (tail.next != null) {
                    tail = tail.next;
                    moves++;
                }
                writes++;
            }
            width *= 2;
        }
        return dummy.next;
    }

    private SortNode cut(SortNode head, int width) {
        SortNode walk = head;
        for (int i = 1; i < width && walk != null; i++) {
            walk = walk.next;
            moves++;
        }
        if (walk == null) {
            return null;
        }
        SortNode rest = walk.next;
        walk.next = null;
        writes++;
        if (rest != null) {
            splits++;
        }
        return rest;
    }

    /** Copies the values out, sorts the array, and writes the values back into the same nodes. */
    public SortNode byValueArray(SortNode head) {
        reset();
        int[] values = SortChain.toArray(head);
        moves = values.length;
        Arrays.sort(values);
        int at = 0;
        for (SortNode walk = head; walk != null; walk = walk.next) {
            walk.value = values[at++];
            writes++;
            moves++;
        }
        return head;
    }
}
