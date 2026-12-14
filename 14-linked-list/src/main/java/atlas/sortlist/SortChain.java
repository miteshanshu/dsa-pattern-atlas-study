package atlas.sortlist;

/** Builds chains and reads them back for the sort lesson. */
public final class SortChain {
    private SortChain() {
    }

    public static SortNode of(int... values) {
        SortNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            SortNode node = new SortNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static int length(SortNode head) {
        int count = 0;
        for (SortNode walk = head; walk != null; walk = walk.next) {
            count++;
        }
        return count;
    }

    public static String toText(SortNode head) {
        StringBuilder out = new StringBuilder();
        for (SortNode walk = head; walk != null; walk = walk.next) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(walk.value);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }

    public static boolean isSorted(SortNode head) {
        for (SortNode walk = head; walk != null && walk.next != null; walk = walk.next) {
            if (walk.value > walk.next.value) {
                return false;
            }
        }
        return true;
    }

    public static int[] toArray(SortNode head) {
        int[] values = new int[length(head)];
        int at = 0;
        for (SortNode walk = head; walk != null; walk = walk.next) {
            values[at++] = walk.value;
        }
        return values;
    }
}
