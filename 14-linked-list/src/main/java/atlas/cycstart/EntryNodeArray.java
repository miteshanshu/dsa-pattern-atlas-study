package atlas.cycstart;

import java.util.ArrayList;
import java.util.List;

public final class EntryNodeArray {
    private EntryNodeArray() {
    }

    public static EntryNode of(int... values) {
        EntryNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            EntryNode node = new EntryNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static EntryNode withCycle(int[] values, int position) {
        EntryNode head = of(values);
        if (position < 0 || head == null) return head;
        EntryNode tail = head;
        while (tail.next != null) tail = tail.next;
        EntryNode target = head;
        for (int i = 0; i < position; i++) target = target.next;
        tail.next = target;
        return head;
    }

    public static int[] toArray(EntryNode head, int limit) {
        List<Integer> out = new ArrayList<>();
        EntryNode node = head;
        while (node != null && out.size() < limit) {
            out.add(node.value);
            node = node.next;
        }
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) values[i] = out.get(i);
        return values;
    }
}
