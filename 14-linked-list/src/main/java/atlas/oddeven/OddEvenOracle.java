package atlas.oddeven;

/** The order the answer must have, read from the chain without touching a link. */
public final class OddEvenOracle {
    private OddEvenOracle() {
    }

    /** Values at positions one, three, five and so on, then the rest, counting from one. */
    public static int[] expected(ListNode head) {
        int[] values = new int[Chains.length(head)];
        int at = 0;
        boolean odd = true;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (odd) {
                values[at++] = walk.value;
            }
            odd = !odd;
        }
        odd = true;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (!odd) {
                values[at++] = walk.value;
            }
            odd = !odd;
        }
        return values;
    }
}
