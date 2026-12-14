package atlas.mergek;

import java.util.ArrayList;
import java.util.List;

/** Bridges between arrays of values and chains of nodes. */
public final class KNodeArray {
    private KNodeArray() {
    }

    public static KNode of(int... values) {
        KNode dummy = new KNode(0);
        KNode tail = dummy;
        for (int value : values) {
            tail.next = new KNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static List<KNode> chains(int[]... groups) {
        List<KNode> heads = new ArrayList<>();
        for (int[] group : groups) {
            heads.add(of(group));
        }
        return heads;
    }

    public static int[] values(KNode head) {
        int size = size(head);
        int[] out = new int[size];
        int at = 0;
        for (KNode node = head; node != null; node = node.next) {
            out[at++] = node.value;
        }
        return out;
    }

    public static int size(KNode head) {
        int size = 0;
        for (KNode node = head; node != null; node = node.next) {
            size++;
        }
        return size;
    }

    public static String text(KNode head) {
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
