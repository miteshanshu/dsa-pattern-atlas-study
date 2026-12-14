package atlas.cycremove;

import java.util.ArrayList;
import java.util.List;

public final class RmNodeArray {
    private RmNodeArray() {
    }

    public static RmNode of(int... values) {
        RmNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            RmNode node = new RmNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static RmNode withCycle(int[] values, int position) {
        RmNode head = of(values);
        if (position < 0 || head == null) return head;
        RmNode tail = head;
        while (tail.next != null) tail = tail.next;
        RmNode target = head;
        for (int i = 0; i < position; i++) target = target.next;
        tail.next = target;
        return head;
    }

    public static int[] toArray(RmNode head, int limit) {
        List<Integer> out = new ArrayList<>();
        RmNode node = head;
        while (node != null && out.size() < limit) {
            out.add(node.value);
            node = node.next;
        }
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) values[i] = out.get(i);
        return values;
    }
}
