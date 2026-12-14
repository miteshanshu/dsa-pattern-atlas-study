package atlas.atdepth;

/** The same two answers read from the array form, so neither comes from a walk over references. */
public final class DepthOracle {

    private DepthOracle() {
    }

    /** The depth of the tree: one more than the level of the deepest non-empty slot. */
    public static int depth(Integer[] slots) {
        int deepest = 0;
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] == null) {
                continue;
            }
            int level = 1;
            int at = index;
            while (at > 0) {
                at = (at - 1) / 2;
                level++;
            }
            if (level > deepest) {
                deepest = level;
            }
        }
        return deepest;
    }

    /** The longest path in edges between any two slots, measured on the array form. */
    public static int diameter(Integer[] slots) {
        int best = 0;
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] == null) {
                continue;
            }
            for (int other = index; other < slots.length; other++) {
                if (slots[other] == null) {
                    continue;
                }
                int length = pathLength(slots, index, other);
                if (length > best) {
                    best = length;
                }
            }
        }
        return best;
    }

    private static int pathLength(Integer[] slots, int first, int second) {
        int up = 0;
        int at = first;
        int other = second;
        while (at != other) {
            if (at > other) {
                at = (at - 1) / 2;
                up++;
            } else {
                other = (other - 1) / 2;
                up++;
            }
        }
        return up;
    }

    /** The array form written back as references. */
    public static DepthNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        DepthNode[] built = new DepthNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            DepthNode node = new DepthNode(slots[index]);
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
