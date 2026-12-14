package atlas.atvrt;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.TreeMap;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class VrtOracle {

    private VrtOracle() {
    }

    /** The column index of a slot, given that children sit at 2i+1 and 2i+2. */
    public static List<List<Integer>> vertical(Integer[] slots) {
        List<List<Integer>> found = new ArrayList<>();
        if (slots.length == 0 || slots[0] == null) {
            return found;
        }
        TreeMap<Integer, List<Integer>> byColumn = new TreeMap<>();
        Deque<Integer> queue = new ArrayDeque<>();
        Deque<Integer> columns = new ArrayDeque<>();
        queue.add(0);
        columns.add(0);
        while (!queue.isEmpty()) {
            int index = queue.poll();
            int column = columns.poll();
            if (slots[index] == null) {
                continue;
            }
            byColumn.computeIfAbsent(column, key -> new ArrayList<>()).add(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                queue.add(left);
                columns.add(column - 1);
            }
            if (right < slots.length) {
                queue.add(right);
                columns.add(column + 1);
            }
        }
        found.addAll(byColumn.values());
        return found;
    }

    /** The widest level measured between its end slots. */
    public static int width(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return 0;
        }
        int best = 0;
        List<Integer> level = new ArrayList<>();
        List<Long> places = new ArrayList<>();
        level.add(0);
        places.add(0L);
        while (!level.isEmpty()) {
            best = Math.max(best, (int) (places.get(places.size() - 1) - places.get(0) + 1));
            List<Integer> next = new ArrayList<>();
            List<Long> nextPlaces = new ArrayList<>();
            for (int at = 0; at < level.size(); at++) {
                int index = level.get(at);
                long place = places.get(at) - places.get(0);
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                if (left < slots.length && slots[left] != null) {
                    next.add(left);
                    nextPlaces.add(2 * place);
                }
                if (right < slots.length && slots[right] != null) {
                    next.add(right);
                    nextPlaces.add(2 * place + 1);
                }
            }
            level = next;
            places = nextPlaces;
        }
        return best;
    }

    /** Whether the slots describe a complete tree: no value after the first gap in level order. */
    public static boolean complete(Integer[] slots) {
        boolean sawGap = false;
        for (Integer slot : slots) {
            if (slot == null) {
                sawGap = true;
            } else if (sawGap) {
                return false;
            }
        }
        return true;
    }

    /** The array form written back as references. */
    public static VrtNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        VrtNode[] built = new VrtNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            VrtNode node = new VrtNode(slots[index]);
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
