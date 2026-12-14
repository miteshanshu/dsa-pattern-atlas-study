package atlas.atsym;

import java.util.ArrayDeque;
import java.util.Deque;

/** The same answers read from the array forms, so none comes from a walk over references. */
public final class SymOracle {

    private SymOracle() {
    }

    private static String shape(Integer[] slots, int index, boolean mirror) {
        if (index >= slots.length || slots[index] == null) {
            return "#";
        }
        String left = shape(slots, 2 * index + 1, mirror);
        String right = shape(slots, 2 * index + 2, mirror);
        return "(" + slots[index] + "," + (mirror ? right + left : left + right) + ")";
    }

    /** Whether the left subtree mirrors the right one. */
    public static boolean symmetric(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return true;
        }
        return shape(slots, 1, false).equals(shape(slots, 2, true));
    }

    private static String canonical(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return "#";
        }
        String left = canonical(slots, 2 * index + 1);
        String right = canonical(slots, 2 * index + 2);
        return "(" + slots[index] + "," + (left.compareTo(right) <= 0 ? left + right : right + left) + ")";
    }

    /** Whether two trees become equal after any number of flips. */
    public static boolean flipEquiv(Integer[] one, Integer[] other) {
        return canonical(one, 0).equals(canonical(other, 0));
    }

    /** The longest path that changes direction at every step, read by trying every start. */
    public static int zigzag(Integer[] slots) {
        int best = 0;
        for (int start = 0; start < slots.length; start++) {
            if (slots[start] == null) {
                continue;
            }
            for (int direction = 0; direction < 2; direction++) {
                int at = start;
                int way = direction;
                int steps = 0;
                while (true) {
                    int next = way == 0 ? 2 * at + 1 : 2 * at + 2;
                    if (next >= slots.length || slots[next] == null) {
                        break;
                    }
                    at = next;
                    steps++;
                    way = 1 - way;
                }
                best = Math.max(best, steps);
            }
        }
        return best;
    }

    /** The slot form written back as references. */
    public static SymNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        SymNode[] built = new SymNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            SymNode node = new SymNode(slots[index]);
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
    public static SymNode fromQueue(Integer[] queue) {
        if (queue.length == 0 || queue[0] == null) {
            return null;
        }
        SymNode root = new SymNode(queue[0]);
        Deque<SymNode> open = new ArrayDeque<>();
        open.add(root);
        int at = 1;
        while (!open.isEmpty() && at < queue.length) {
            SymNode node = open.poll();
            Integer leftValue = queue[at++];
            if (leftValue != null) {
                node.left = new SymNode(leftValue);
                open.add(node.left);
            }
            if (at < queue.length) {
                Integer rightValue = queue[at++];
                if (rightValue != null) {
                    node.right = new SymNode(rightValue);
                    open.add(node.right);
                }
            }
        }
        return root;
    }
}
