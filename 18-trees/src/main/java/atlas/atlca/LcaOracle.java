package atlas.atlca;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class LcaOracle {

    private LcaOracle() {
    }

    /** The value of the lowest shared ancestor of two values in the slots. */
    public static int lowest(Integer[] slots, int first, int second) {
        int one = indexOf(slots, first);
        int other = indexOf(slots, second);
        if (one < 0 || other < 0) {
            return -1;
        }
        int up = one;
        int down = other;
        while (up != down) {
            if (up > down) {
                up = (up - 1) / 2;
            } else {
                down = (down - 1) / 2;
            }
        }
        return slots[up];
    }

    /** The value of the lowest shared ancestor of the deepest leaves. */
    public static int deepestLeaves(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return -1;
        }
        int best = -1;
        int bestDepth = -1;
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] == null) {
                continue;
            }
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            boolean leaf = (left >= slots.length || slots[left] == null) && (right >= slots.length || slots[right] == null);
            if (!leaf) {
                continue;
            }
            int depth = 0;
            int at = index;
            while (at > 0) {
                at = (at - 1) / 2;
                depth++;
            }
            if (depth > bestDepth) {
                bestDepth = depth;
                best = index;
            } else if (depth == bestDepth) {
                best = shared(slots, best, index);
            }
        }
        return best < 0 ? -1 : slots[best];
    }

    private static int shared(Integer[] slots, int one, int other) {
        int up = one;
        int down = other;
        while (up != down) {
            if (up > down) {
                up = (up - 1) / 2;
            } else {
                down = (down - 1) / 2;
            }
        }
        return up;
    }

    private static int indexOf(Integer[] slots, int value) {
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] != null && slots[index] == value) {
                return index;
            }
        }
        return -1;
    }

    /** The array form written back as references. */
    public static LcaNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        LcaNode[] built = new LcaNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            LcaNode node = new LcaNode(slots[index]);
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
