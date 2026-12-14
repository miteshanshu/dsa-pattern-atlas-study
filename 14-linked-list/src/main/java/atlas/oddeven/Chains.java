package atlas.oddeven;

/** Builds the chains of the odd even lesson and reads them back. */
public final class Chains {
    private Chains() {
    }

    public static ListNode of(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            ListNode node = new ListNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static int length(ListNode head) {
        int count = 0;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            count++;
        }
        return count;
    }

    public static String text(ListNode head) {
        StringBuilder out = new StringBuilder();
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(walk.value);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }

    /** True when the chain holds the same values as the array, in the same order. */
    public static boolean holds(ListNode head, int[] values) {
        ListNode walk = head;
        for (int value : values) {
            if (walk == null || walk.value != value) {
                return false;
            }
            walk = walk.next;
        }
        return walk == null;
    }

    /** True when the two chains share no node. */
    public static boolean disjoint(ListNode a, ListNode b) {
        for (ListNode left = a; left != null; left = left.next) {
            for (ListNode right = b; right != null; right = right.next) {
                if (left == right) {
                    return false;
                }
            }
        }
        return true;
    }
}
