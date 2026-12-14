package atlas.atzig;

import java.util.ArrayList;
import java.util.List;

/** The same zigzag lists read from the array form, so the answer comes from neither walk. */
public final class ZigOracle {

    private ZigOracle() {
    }

    /** The values level by level, left to right, taken from the array form of the tree. */
    public static List<List<Integer>> levels(Integer[] slots) {
        List<List<Integer>> found = new ArrayList<>();
        if (slots.length == 0 || slots[0] == null) {
            return found;
        }
        ZigNode[] built = new ZigNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            ZigNode node = new ZigNode(slots[index]);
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
        int width = 1;
        int at = 0;
        while (at < slots.length) {
            List<Integer> level = new ArrayList<>();
            for (int index = at; index < at + width && index < slots.length; index++) {
                if (slots[index] != null) {
                    level.add(slots[index]);
                }
            }
            if (!level.isEmpty()) {
                found.add(level);
            }
            at += width;
            width *= 2;
        }
        return found;
    }

    /** The levels with every other one reversed. */
    public static List<List<Integer>> zigzag(Integer[] slots) {
        List<List<Integer>> found = levels(slots);
        for (int index = 1; index < found.size(); index += 2) {
            java.util.Collections.reverse(found.get(index));
        }
        return found;
    }

    /** The array form written back as references. */
    public static ZigNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        ZigNode[] built = new ZigNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            ZigNode node = new ZigNode(slots[index]);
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
