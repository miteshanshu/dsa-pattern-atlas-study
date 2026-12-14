package atlas.intersect;

import java.util.ArrayList;
import java.util.List;

/** Bridges between arrays of values and chains of nodes, including chains that share a tail. */
public final class INodeList {
    private INodeList() {
    }

    public static INode of(int... values) {
        INode dummy = new INode(0);
        INode tail = dummy;
        for (int value : values) {
            tail.next = new INode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static INode[] join(int[] first, int[] second, int[] shared) {
        INode tail = of(shared);
        INode a = of(first);
        INode b = of(second);
        if (a == null) {
            a = tail;
        } else {
            last(a).next = tail;
        }
        if (b == null) {
            b = tail;
        } else {
            last(b).next = tail;
        }
        return new INode[]{a, b};
    }

    public static INode last(INode head) {
        INode node = head;
        while (node != null && node.next != null) {
            node = node.next;
        }
        return node;
    }

    public static int[] values(INode head) {
        List<Integer> seen = new ArrayList<>();
        for (INode node = head; node != null; node = node.next) {
            seen.add(node.value);
        }
        int[] out = new int[seen.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = seen.get(i);
        }
        return out;
    }

    public static int size(INode head) {
        int count = 0;
        for (INode node = head; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    public static String text(INode head) {
        StringBuilder out = new StringBuilder("[");
        for (INode node = head; node != null; node = node.next) {
            if (out.length() > 1) {
                out.append(", ");
            }
            out.append(node.value);
        }
        return out.append(']').toString();
    }
}
