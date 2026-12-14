package atlas.atbtm;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.TreeMap;

/** The same answers read from the array forms, so none comes from a walk over references. */
public final class BtmOracle {

    private BtmOracle() {
    }

    /** The last value at each distance, left to right, over the slot form. */
    public static List<Integer> bottom(Integer[] slots) {
        TreeMap<Integer, Integer> seen = new TreeMap<>();
        Deque<Integer> queue = new ArrayDeque<>();
        Deque<Integer> places = new ArrayDeque<>();
        if (slots.length > 0 && slots[0] != null) {
            queue.add(0);
            places.add(0);
        }
        while (!queue.isEmpty()) {
            int index = queue.poll();
            int place = places.poll();
            if (slots[index] == null) {
                continue;
            }
            seen.put(place, slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                queue.add(left);
                places.add(place - 1);
            }
            if (right < slots.length) {
                queue.add(right);
                places.add(place + 1);
            }
        }
        return new ArrayList<>(seen.values());
    }

    /** The first value at each distance, left to right, over the slot form. */
    public static List<Integer> top(Integer[] slots) {
        TreeMap<Integer, Integer> seen = new TreeMap<>();
        Deque<Integer> queue = new ArrayDeque<>();
        Deque<Integer> places = new ArrayDeque<>();
        if (slots.length > 0 && slots[0] != null) {
            queue.add(0);
            places.add(0);
        }
        while (!queue.isEmpty()) {
            int index = queue.poll();
            int place = places.poll();
            if (slots[index] == null) {
                continue;
            }
            seen.putIfAbsent(place, slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                queue.add(left);
                places.add(place - 1);
            }
            if (right < slots.length) {
                queue.add(right);
                places.add(place + 1);
            }
        }
        return new ArrayList<>(seen.values());
    }

    /** The sum of the deepest level, over the slot form. */
    public static int deepestSum(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return 0;
        }
        int sum = 0;
        List<Integer> level = new ArrayList<>();
        level.add(0);
        while (!level.isEmpty()) {
            int total = 0;
            List<Integer> next = new ArrayList<>();
            for (int index : level) {
                total += slots[index];
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                if (left < slots.length && slots[left] != null) {
                    next.add(left);
                }
                if (right < slots.length && slots[right] != null) {
                    next.add(right);
                }
            }
            sum = total;
            level = next;
        }
        return sum;
    }

    /** Whether two values sit on the same level under different parents, over the slot form. */
    public static boolean cousins(Integer[] slots, int x, int y) {
        if (slots.length == 0 || slots[0] == null) {
            return false;
        }
        int xDepth = -1;
        int yDepth = -1;
        int xParent = -1;
        int yParent = -1;
        List<Integer> level = new ArrayList<>();
        level.add(0);
        int depth = 0;
        while (!level.isEmpty()) {
            List<Integer> next = new ArrayList<>();
            for (int index : level) {
                if (slots[index] == x) {
                    xDepth = depth;
                    xParent = index == 0 ? -1 : (index - 1) / 2;
                }
                if (slots[index] == y) {
                    yDepth = depth;
                    yParent = index == 0 ? -1 : (index - 1) / 2;
                }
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
        return xDepth >= 0 && xDepth == yDepth && xParent != yParent;
    }

    /** The slot form written back as references. */
    public static BtmNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        BtmNode[] built = new BtmNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            BtmNode node = new BtmNode(slots[index]);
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
    public static BtmNode fromQueue(Integer[] queue) {
        if (queue.length == 0 || queue[0] == null) {
            return null;
        }
        BtmNode root = new BtmNode(queue[0]);
        Deque<BtmNode> open = new ArrayDeque<>();
        open.add(root);
        int at = 1;
        while (!open.isEmpty() && at < queue.length) {
            BtmNode node = open.poll();
            Integer leftValue = queue[at++];
            if (leftValue != null) {
                node.left = new BtmNode(leftValue);
                open.add(node.left);
            }
            if (at < queue.length) {
                Integer rightValue = queue[at++];
                if (rightValue != null) {
                    node.right = new BtmNode(rightValue);
                    open.add(node.right);
                }
            }
        }
        return root;
    }
}
