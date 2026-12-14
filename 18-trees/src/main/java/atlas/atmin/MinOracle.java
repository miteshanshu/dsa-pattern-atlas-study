package atlas.atmin;

import java.util.ArrayList;
import java.util.List;

/** The same two answers read from the array form, so neither comes from a walk over references. */
public final class MinOracle {

    private MinOracle() {
    }

    /** The shortest root to leaf path, counted over the array form. */
    public static int minDepth(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return 0;
        }
        List<Integer> where = new ArrayList<>();
        where.add(0);
        int at = 0;
        int level = 1;
        while (at < where.size()) {
            int width = where.size() - at;
            for (int step = 0; step < width; step++) {
                int index = where.get(at + step);
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                boolean hasLeft = left < slots.length && slots[left] != null;
                boolean hasRight = right < slots.length && slots[right] != null;
                if (!hasLeft && !hasRight) {
                    return level;
                }
                if (hasLeft) {
                    where.add(left);
                }
                if (hasRight) {
                    where.add(right);
                }
            }
            at += width;
            level++;
        }
        return level - 1;
    }

    /** Whether every node's two subtrees differ in height by at most one, read from the slots. */
    public static boolean balanced(Integer[] slots) {
        return height(slots, 0) >= 0;
    }

    private static int height(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return 0;
        }
        int left = height(slots, 2 * index + 1);
        int right = height(slots, 2 * index + 2);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }

    /** The array form written back as references. */
    public static MinNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        MinNode[] built = new MinNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            MinNode node = new MinNode(slots[index]);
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
}
