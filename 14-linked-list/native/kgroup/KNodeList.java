package atlas.kgroup;

/** Builds chains from values and reads them back, so the lessons can print and compare. */
public final class KNodeList {
    private KNodeList() {
    }

    public static KNode of(int... values) {
        KNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new KNode(values[i], head);
        }
        return head;
    }

    public static int[] values(KNode head) {
        int[] out = new int[size(head)];
        int at = 0;
        for (KNode node = head; node != null; node = node.next) {
            out[at++] = node.value;
        }
        return out;
    }

    public static int size(KNode head) {
        int count = 0;
        for (KNode node = head; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    public static String text(KNode head) {
        StringBuilder out = new StringBuilder("[");
        for (KNode node = head; node != null; node = node.next) {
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
