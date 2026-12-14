package atlas.partition;

/** The order the answer must have, read from the chain without touching a link. */
public final class PartitionOracle {
    private PartitionOracle() {
    }

    public static int[] expected(ListNode head, int x) {
        int[] values = new int[Chains.length(head)];
        int small = 0;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (walk.value < x) {
                values[small++] = walk.value;
            }
        }
        int at = small;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (walk.value >= x) {
                values[at++] = walk.value;
            }
        }
        return values;
    }
}
