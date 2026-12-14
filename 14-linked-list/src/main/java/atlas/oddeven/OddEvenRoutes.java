package atlas.oddeven;

/**
 * Three ways to put the odd positions before the even ones.
 * A pass is one walk over the input chain, a link write is one assignment to a next reference,
 * and a value write is one assignment to a node's value.
 */
public final class OddEvenRoutes {
    private int passes;
    private int linkWrites;
    private int valueWrites;
    private int remembered;

    public int passes() {
        return passes;
    }

    public int linkWrites() {
        return linkWrites;
    }

    public int valueWrites() {
        return valueWrites;
    }

    public int remembered() {
        return remembered;
    }

    public void reset() {
        passes = 0;
        linkWrites = 0;
        valueWrites = 0;
        remembered = 0;
    }

    /** Route one: two chains walked at once, the odd positions and the even ones, joined at the end. */
    public ListNode twoChains(ListNode head) {
        reset();
        if (head == null) {
            return null;
        }
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            linkWrites++;
            odd = odd.next;
            even.next = odd.next;
            linkWrites++;
            even = even.next;
        }
        passes++;
        odd.next = evenHead;
        linkWrites++;
        return head;
    }

    /** Route two: read the nodes into an array by parity, then relink the array in order. */
    public ListNode collectThenRelink(ListNode head) {
        reset();
        int count = Chains.length(head);
        ListNode[] order = new ListNode[count];
        remembered += count;
        int low = 0;
        int high = (count + 1) / 2;
        int at = 0;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (at % 2 == 0) {
                order[low++] = walk;
            } else {
                order[high++] = walk;
            }
            at++;
        }
        passes++;
        for (int i = 0; i < count - 1; i++) {
            order[i].next = order[i + 1];
            linkWrites++;
        }
        passes++;
        if (count > 0) {
            order[count - 1].next = null;
            linkWrites++;
        }
        return count == 0 ? null : order[0];
    }

    /** Route three: move the values, leaving every node where it is. */
    public ListNode byValues(ListNode head) {
        reset();
        int count = Chains.length(head);
        int[] values = new int[count];
        remembered += count;
        int at = 0;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            values[at++] = walk.value;
        }
        passes++;
        int[] order = new int[count];
        int low = 0;
        int high = (count + 1) / 2;
        for (int i = 0; i < count; i++) {
            if (i % 2 == 0) {
                order[low++] = values[i];
            } else {
                order[high++] = values[i];
            }
        }
        at = 0;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            walk.value = order[at++];
            valueWrites++;
        }
        passes++;
        return head;
    }
}
