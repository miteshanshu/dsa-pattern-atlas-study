package atlas.midlist;

import java.util.ArrayList;
import java.util.List;

public final class MidNodeArray {
    private MidNodeArray() {
    }

    public static MidNode of(int... values) {
        MidNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            MidNode node = new MidNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static int[] toArray(MidNode head) {
        List<Integer> list = new ArrayList<>();
        for (MidNode node = head; node != null; node = node.next) list.add(node.value);
        int[] out = new int[list.size()];
        for (int i = 0; i < out.length; i++) out[i] = list.get(i);
        return out;
    }

    public static int size(MidNode head) {
        int n = 0;
        for (MidNode node = head; node != null; node = node.next) n++;
        return n;
    }
}
