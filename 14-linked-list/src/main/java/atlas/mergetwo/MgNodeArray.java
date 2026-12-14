package atlas.mergetwo;

/** Bridges between arrays of values and chains of nodes. */
public final class MgNodeArray {
    private MgNodeArray() {
    }

    public static MgNode of(int... values) {
        MgNode dummy = new MgNode(0);
        MgNode tail = dummy;
        for (int value : values) {
            tail.next = new MgNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static int[] values(MgNode head) {
        int size = 0;
        for (MgNode node = head; node != null; node = node.next) {
            size++;
        }
        int[] out = new int[size];
        int at = 0;
        for (MgNode node = head; node != null; node = node.next) {
            out[at++] = node.value;
        }
        return out;
    }

    public static int size(MgNode head) {
        int size = 0;
        for (MgNode node = head; node != null; node = node.next) {
            size++;
        }
        return size;
    }

    public static String text(MgNode head) {
        int[] values = values(head);
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append(values[i]);
        }
        return out.append("]").toString();
    }
}
