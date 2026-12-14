package atlas.athp;

/** LeetCode 21. Merge Two Sorted Lists. */
public final class Q21 {

    private Q21() {
    }

    /** A node of a singly linked list, which is what the problem hands over. */
    public static final class ListNode {

        final int value;
        ListNode next;

        public ListNode(int value) {
            this.value = value;
        }
    }

    /**
     * Merges two sorted lists into one sorted list by rearranging the links.
     *
     * <p>The front of the answer is whichever of the two heads is smaller, so a single pointer at the
     * end of the answer and one comparison per value is enough. A heap would work here too, but with
     * two lists one comparison already settles the smaller value, so the heap would only add work.</p>
     */
    public static ListNode mergeTwoLists(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (first != null && second != null) {
            if (first.value <= second.value) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        tail.next = first != null ? first : second;
        return dummy.next;
    }

    /** Builds a list from the values, in order. */
    public static ListNode of(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** Reads a list into an array. */
    public static int[] toArray(ListNode head) {
        int count = 0;
        for (ListNode node = head; node != null; node = node.next) {
            count++;
        }
        int[] out = new int[count];
        int at = 0;
        for (ListNode node = head; node != null; node = node.next) {
            out[at++] = node.value;
        }
        return out;
    }
}
