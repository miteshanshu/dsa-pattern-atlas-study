package atlas.attop;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.TreeMap;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class TopOracle {

    private TopOracle() {
    }

    /** The first value at each distance, left to right. */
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

    /** The last value at each distance, left to right. */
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

    /** The smallest level with the largest sum, counted from one. */
    public static int bestLevel(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return 0;
        }
        int best = Integer.MIN_VALUE;
        int bestLevel = 1;
        List<Integer> level = new ArrayList<>();
        level.add(0);
        int at = 1;
        while (!level.isEmpty()) {
            int sum = 0;
            List<Integer> next = new ArrayList<>();
            for (int index : level) {
                sum += slots[index];
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                if (left < slots.length && slots[left] != null) {
                    next.add(left);
                }
                if (right < slots.length && slots[right] != null) {
                    next.add(right);
                }
            }
            if (sum > best) {
                best = sum;
                bestLevel = at;
            }
            level = next;
            at++;
        }
        return bestLevel;
    }

    /** The array form written back as references. */
    public static TopNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        TopNode[] built = new TopNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            TopNode node = new TopNode(slots[index]);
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
