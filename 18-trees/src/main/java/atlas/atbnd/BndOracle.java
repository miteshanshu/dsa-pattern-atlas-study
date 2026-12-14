package atlas.atbnd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class BndOracle {

    private BndOracle() {
    }

    private static boolean gap(Integer[] slots, int index) {
        return index >= slots.length || slots[index] == null;
    }

    private static boolean leaf(Integer[] slots, int index) {
        return gap(slots, 2 * index + 1) && gap(slots, 2 * index + 2);
    }

    /** The boundary values anticlockwise from the root, with no value twice. */
    public static List<Integer> boundary(Integer[] slots) {
        List<Integer> found = new ArrayList<>();
        if (slots.length == 0 || slots[0] == null) {
            return found;
        }
        found.add(slots[0]);
        if (leaf(slots, 0)) {
            return found;
        }
        int at = 1;
        while (!gap(slots, at) && !leaf(slots, at)) {
            found.add(slots[at]);
            int left = 2 * at + 1;
            int right = 2 * at + 2;
            at = gap(slots, left) ? right : left;
        }
        leaves(slots, 1, found);
        leaves(slots, 2, found);
        List<Integer> right = new ArrayList<>();
        int down = 2;
        while (!gap(slots, down) && !leaf(slots, down)) {
            right.add(slots[down]);
            int left = 2 * down + 1;
            int rightIndex = 2 * down + 2;
            down = gap(slots, rightIndex) ? left : rightIndex;
        }
        Collections.reverse(right);
        found.addAll(right);
        return found;
    }

    private static void leaves(Integer[] slots, int index, List<Integer> found) {
        if (gap(slots, index)) {
            return;
        }
        if (leaf(slots, index)) {
            found.add(slots[index]);
            return;
        }
        leaves(slots, 2 * index + 1, found);
        leaves(slots, 2 * index + 2, found);
    }

    /** The value seen from the right at each depth, top to bottom. */
    public static List<Integer> rightView(Integer[] slots) {
        List<Integer> found = new ArrayList<>();
        List<Integer> level = new ArrayList<>();
        List<Integer> next = new ArrayList<>();
        if (slots.length > 0 && slots[0] != null) {
            level.add(0);
        }
        while (!level.isEmpty()) {
            found.add(slots[level.get(level.size() - 1)]);
            next.clear();
            for (int at : level) {
                if (!gap(slots, 2 * at + 1)) {
                    next.add(2 * at + 1);
                }
                if (!gap(slots, 2 * at + 2)) {
                    next.add(2 * at + 2);
                }
            }
            level = new ArrayList<>(next);
        }
        return found;
    }

    /** The leftmost value in the last row. */
    public static int bottomLeft(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return -1;
        }
        List<Integer> level = new ArrayList<>();
        List<Integer> next = new ArrayList<>();
        level.add(0);
        int leftmost = slots[0];
        while (!level.isEmpty()) {
            leftmost = slots[level.get(0)];
            next.clear();
            for (int at : level) {
                if (!gap(slots, 2 * at + 1)) {
                    next.add(2 * at + 1);
                }
                if (!gap(slots, 2 * at + 2)) {
                    next.add(2 * at + 2);
                }
            }
            level = new ArrayList<>(next);
        }
        return leftmost;
    }

    /** The array form written back as references. */
    public static BndNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        BndNode[] built = new BndNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            BndNode node = new BndNode(slots[index]);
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
