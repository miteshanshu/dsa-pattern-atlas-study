package atlas.cyc;

import java.util.ArrayList;
import java.util.List;

public final class CycNodeArray {
    private CycNodeArray() {
    }

    public static CycNode of(int... values) {
        CycNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            CycNode node = new CycNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static CycNode withCycle(int[] values, int position) {
        CycNode head = of(values);
        if (position < 0 || head == null) return head;
        CycNode tail = head;
        while (tail.next != null) tail = tail.next;
        CycNode target = head;
        for (int i = 0; i < position; i++) target = target.next;
        tail.next = target;
        return head;
    }

    public static int[] toArray(CycNode head, int limit) {
        List<Integer> out = new ArrayList<>();
        CycNode node = head;
        while (node != null && out.size() < limit) {
            out.add(node.value);
            node = node.next;
        }
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) values[i] = out.get(i);
        return values;
    }
}
