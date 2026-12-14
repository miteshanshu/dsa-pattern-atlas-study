package atlas.reorder;

/** Builds chains from values and reads them back, so the lessons can print and compare. */
public final class RNodeList {
    private RNodeList() {
    }

    public static RNode of(int... values) {
        RNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new RNode(values[i], head);
        }
        return head;
    }

    public static int[] values(RNode head) {
        int length = size(head);
        int[] out = new int[length];
        int at = 0;
        for (RNode node = head; node != null; node = node.next) {
            out[at++] = node.value;
        }
        return out;
    }

    public static int size(RNode head) {
        int count = 0;
        for (RNode node = head; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    public static String text(RNode head) {
        StringBuilder out = new StringBuilder("[");
        for (RNode node = head; node != null; node = node.next) {
            if (out.length() > 1) {
                out.append(", ");
            }
            out.append(node.value);
            if (out.length() > 200) {
                return out.append("...").toString();
            }
        }
        return out.append("]").toString();
    }
}
