package atlas.intervals;

import java.util.PriorityQueue;

/**
 * LeetCode 23 Merge k Sorted Lists: join k sorted lists into one sorted list.
 *
 * <p>A heap of the k fronts takes the smallest value not yet used in one read, so the merge
 * costs the values times the logarithm of the lists.
 */
public final class Q23 {

    private Q23() {
    }

    /** A node of a singly linked list, as the problem defines it. */
    public static final class ListNode {
        public int val;
        public ListNode next;

        public ListNode() {
        }

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    /** Merge the k lists, each already sorted, into one sorted list. */
    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> fronts = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode head : lists) {
            if (head != null) {
                fronts.add(head);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (!fronts.isEmpty()) {
            ListNode node = fronts.poll();
            tail.next = node;
            tail = node;
            if (node.next != null) {
                fronts.add(node.next);
            }
        }
        tail.next = null;
        return dummy.next;
    }

    /** Build a list from the given values, for tests and the demo. */
    public static ListNode of(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** The values of a list, in order. */
    public static int[] toArray(ListNode head) {
        int size = 0;
        for (ListNode node = head; node != null; node = node.next) {
            size++;
        }
        int[] out = new int[size];
        int i = 0;
        for (ListNode node = head; node != null; node = node.next) {
            out[i++] = node.val;
        }
        return out;
    }
}
