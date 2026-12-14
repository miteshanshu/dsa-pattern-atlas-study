package atlas.rotatelist;

/** Builds chains from values and reads them back, so the lesson can print and compare. */
public final class TNodeList {
    private TNodeList() {
    }

    public static TNode of(int... values) {
        TNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new TNode(values[i], head);
        }
        return head;
    }

    public static int[] values(TNode head) {
        int[] out = new int[size(head)];
        int at = 0;
        for (TNode node = head; node != null; node = node.next) {
            out[at++] = node.value;
        }
        return out;
    }

    public static int size(TNode head) {
        int count = 0;
        for (TNode node = head; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    public static String text(TNode head) {
        StringBuilder out = new StringBuilder("[");
        for (TNode node = head; node != null; node = node.next) {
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
