package atlas.atsim;

import java.util.ArrayDeque;
import java.util.Deque;

/** The same answers read from the array forms, so none comes from a walk over references. */
public final class SimOracle {

    private SimOracle() {
    }

    private static String shape(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return "#";
        }
        return "(" + slots[index] + "," + shape(slots, 2 * index + 1) + "," + shape(slots, 2 * index + 2) + ")";
    }

    /** Whether two trees have the same shape and the same values. */
    public static boolean same(Integer[] one, Integer[] other) {
        return shape(one, 0).equals(shape(other, 0));
    }

    /** Whether some node's subtree matches the other tree, read by trying every node. */
    public static boolean subtree(Integer[] slots, Integer[] part) {
        String want = shape(part, 0);
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] != null && shape(slots, index).equals(want)) {
                return true;
            }
        }
        return false;
    }

    /** The slot form written back as references. */
    public static SimNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        SimNode[] built = new SimNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            SimNode node = new SimNode(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                node.left = built[left];
            }
            if (right < slots.length) {
                node.right = built[right];
            }
            built[index] = node;
        }
        return built[0];
    }

    /** The queue form written back as references: children are taken in the order they are listed. */
    public static SimNode fromQueue(Integer[] queue) {
        if (queue.length == 0 || queue[0] == null) {
            return null;
        }
        SimNode root = new SimNode(queue[0]);
        Deque<SimNode> open = new ArrayDeque<>();
        open.add(root);
        int at = 1;
        while (!open.isEmpty() && at < queue.length) {
            SimNode node = open.poll();
            Integer leftValue = queue[at++];
            if (leftValue != null) {
                node.left = new SimNode(leftValue);
                open.add(node.left);
            }
            if (at < queue.length) {
                Integer rightValue = queue[at++];
                if (rightValue != null) {
                    node.right = new SimNode(rightValue);
                    open.add(node.right);
                }
            }
        }
        return root;
    }
}
