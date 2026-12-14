package atlas.removen;

import java.util.ArrayList;
import java.util.List;

/** Bridges between arrays of values and chains of nodes. */
public final class RNodeList {
    private RNodeList() {
    }

    public static RNode of(int... values) {
        RNode dummy = new RNode(0);
        RNode tail = dummy;
        for (int value : values) {
            tail.next = new RNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static int[] values(RNode head) {
        List<Integer> seen = new ArrayList<>();
        for (RNode node = head; node != null; node = node.next) {
            seen.add(node.value);
        }
        int[] out = new int[seen.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = seen.get(i);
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
        }
        return out.append(']').toString();
    }
}
