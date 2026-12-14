package atlas.palindrome;

import java.util.ArrayList;
import java.util.List;

/** Bridges between arrays of values and chains of nodes. */
public final class PNodeList {
    private PNodeList() {
    }

    public static PNode of(int... values) {
        PNode dummy = new PNode(0);
        PNode tail = dummy;
        for (int value : values) {
            tail.next = new PNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static int[] values(PNode head) {
        List<Integer> seen = new ArrayList<>();
        for (PNode node = head; node != null; node = node.next) {
            seen.add(node.value);
        }
        int[] out = new int[seen.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = seen.get(i);
        }
        return out;
    }

    public static int size(PNode head) {
        int count = 0;
        for (PNode node = head; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    public static String text(PNode head) {
        StringBuilder out = new StringBuilder("[");
        for (PNode node = head; node != null; node = node.next) {
            if (out.length() > 1) {
                out.append(", ");
            }
            out.append(node.value);
        }
        return out.append(']').toString();
    }
}
