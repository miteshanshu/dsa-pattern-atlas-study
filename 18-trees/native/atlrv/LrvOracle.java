package atlas.atlrv;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** The same answers read from the array forms, so none comes from a walk over references. */
public final class LrvOracle {

    private LrvOracle() {
    }

    private static List<Integer> levels(Integer[] slots) {
        List<Integer> firsts = new ArrayList<>();
        if (slots.length == 0 || slots[0] == null) {
            return firsts;
        }
        List<Integer> level = new ArrayList<>();
        level.add(0);
        while (!level.isEmpty()) {
            firsts.add(level.get(0));
            List<Integer> next = new ArrayList<>();
            for (int index : level) {
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                if (left < slots.length && slots[left] != null) {
                    next.add(left);
                }
                if (right < slots.length && slots[right] != null) {
                    next.add(right);
                }
            }
            level = next;
        }
        return firsts;
    }

    /** The first value on each level, top to bottom. */
    public static List<Integer> leftView(Integer[] slots) {
        List<Integer> found = new ArrayList<>();
        for (int index : levels(slots)) {
            found.add(slots[index]);
        }
        return found;
    }

    /** The last value on each level, top to bottom. */
    public static List<Integer> rightView(Integer[] slots) {
        List<Integer> found = new ArrayList<>();
        if (slots.length == 0 || slots[0] == null) {
            return found;
        }
        List<Integer> level = new ArrayList<>();
        level.add(0);
        while (!level.isEmpty()) {
            found.add(slots[level.get(level.size() - 1)]);
            List<Integer> next = new ArrayList<>();
            for (int index : level) {
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                if (left < slots.length && slots[left] != null) {
                    next.add(left);
                }
                if (right < slots.length && slots[right] != null) {
                    next.add(right);
                }
            }
            level = next;
        }
        return found;
    }

    /** Whether the tree is even-odd by the level rules. */
    public static boolean evenOdd(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return true;
        }
        List<Integer> level = new ArrayList<>();
        level.add(0);
        int depth = 0;
        while (!level.isEmpty()) {
            Integer previous = null;
            for (int index : level) {
                int value = slots[index];
                if (depth % 2 == 0) {
                    if (value % 2 == 0) {
                        return false;
                    }
                    if (previous != null && value <= previous) {
                        return false;
                    }
                } else {
                    if (value % 2 != 0) {
                        return false;
                    }
                    if (previous != null && value >= previous) {
                        return false;
                    }
                }
                previous = value;
            }
            List<Integer> next = new ArrayList<>();
            for (int index : level) {
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                if (left < slots.length && slots[left] != null) {
                    next.add(left);
                }
                if (right < slots.length && slots[right] != null) {
                    next.add(right);
                }
            }
            level = next;
            depth++;
        }
        return true;
    }

    /** How many nodes are the largest value on their own root path. */
    public static int goodNodes(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return 0;
        }
        Deque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {0, slots[0]});
        int good = 0;
        while (!open.isEmpty()) {
            int[] item = open.poll();
            int index = item[0];
            int best = item[1];
            if (slots[index] >= best) {
                good++;
                best = slots[index];
            }
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length && slots[left] != null) {
                open.add(new int[] {left, best});
            }
            if (right < slots.length && slots[right] != null) {
                open.add(new int[] {right, best});
            }
        }
        return good;
    }

    /** The slot form written back as references. */
    public static LrvNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        LrvNode[] built = new LrvNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            LrvNode node = new LrvNode(slots[index]);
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
    public static LrvNode fromQueue(Integer[] queue) {
        if (queue.length == 0 || queue[0] == null) {
            return null;
        }
        LrvNode root = new LrvNode(queue[0]);
        Deque<LrvNode> open = new ArrayDeque<>();
        open.add(root);
        int at = 1;
        while (!open.isEmpty() && at < queue.length) {
            LrvNode node = open.poll();
            Integer leftValue = queue[at++];
            if (leftValue != null) {
                node.left = new LrvNode(leftValue);
                open.add(node.left);
            }
            if (at < queue.length) {
                Integer rightValue = queue[at++];
                if (rightValue != null) {
                    node.right = new LrvNode(rightValue);
                    open.add(node.right);
                }
            }
        }
        return root;
    }
}
