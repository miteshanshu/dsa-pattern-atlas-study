package atlas.partition;

/**
 * Three ways to partition a chain around a value while keeping the order inside each part.
 * A pass is one walk over the input chain, a link write is one assignment to a next reference,
 * and a value write is one assignment to a node's value.
 */
public final class PartitionRoutes {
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

    /** Route one: two dummy chains, one for each part, joined at the end. */
    public ListNode twoDummy(ListNode head, int x) {
        reset();
        ListNode smallDummy = new ListNode(0);
        ListNode bigDummy = new ListNode(0);
        ListNode smallTail = smallDummy;
        ListNode bigTail = bigDummy;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (walk.value < x) {
                smallTail.next = walk;
                linkWrites++;
                smallTail = walk;
            } else {
                bigTail.next = walk;
                linkWrites++;
                bigTail = walk;
            }
        }
        passes++;
        smallTail.next = bigDummy.next;
        linkWrites++;
        bigTail.next = null;
        linkWrites++;
        return smallDummy.next;
    }

    /** Route two: count the small nodes, place every node in an array, then relink it. */
    public ListNode countThenPlace(ListNode head, int x) {
        reset();
        int small = 0;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (walk.value < x) {
                small++;
            }
        }
        passes++;
        ListNode[] order = new ListNode[Chains.length(head)];
        remembered += order.length;
        int low = 0;
        int high = small;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (walk.value < x) {
                order[low++] = walk;
            } else {
                order[high++] = walk;
            }
        }
        passes++;
        for (int i = 0; i < order.length - 1; i++) {
            order[i].next = order[i + 1];
            linkWrites++;
        }
        passes++;
        if (order.length > 0) {
            order[order.length - 1].next = null;
            linkWrites++;
        }
        return order.length == 0 ? null : order[0];
    }

    /** Route three: move the values, leaving every node where it is. */
    public ListNode byValues(ListNode head, int x) {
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
        int high = 0;
        for (int value : values) {
            if (value < x) {
                low++;
            } else {
                high++;
            }
        }
        int small = low;
        low = 0;
        high = small;
        for (int value : values) {
            if (value < x) {
                order[low++] = value;
            } else {
                order[high++] = value;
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
