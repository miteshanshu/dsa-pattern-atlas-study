package atlas.attop;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Two views of one tree: the first node met at each horizontal distance, and the last. */
public final class Views {

    private int visits;
    private int lowest;
    private int highest;

    public int visits() {
        return visits;
    }

    public int lowest() {
        return lowest;
    }

    public int highest() {
        return highest;
    }

    /** The first value met at each horizontal distance, left to right. */
    public List<Integer> top(TopNode root) {
        Map<Integer, Integer> seen = sweep(root);
        return new ArrayList<>(seen.values());
    }

    /** The last value met at each horizontal distance, left to right. */
    public List<Integer> bottom(TopNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        Map<Integer, Integer> seen = new TreeMap<>();
        Deque<TopNode> nodes = new ArrayDeque<>();
        Deque<Integer> places = new ArrayDeque<>();
        nodes.add(root);
        places.add(0);
        lowest = 0;
        highest = 0;
        while (!nodes.isEmpty()) {
            TopNode node = nodes.poll();
            int place = places.poll();
            visits++;
            lowest = Math.min(lowest, place);
            highest = Math.max(highest, place);
            seen.put(place, node.value);
            if (node.left != null) {
                nodes.add(node.left);
                places.add(place - 1);
            }
            if (node.right != null) {
                nodes.add(node.right);
                places.add(place + 1);
            }
        }
        found.addAll(seen.values());
        return found;
    }

    private Map<Integer, Integer> sweep(TopNode root) {
        reset();
        Map<Integer, Integer> seen = new TreeMap<>();
        if (root == null) {
            return seen;
        }
        Deque<TopNode> nodes = new ArrayDeque<>();
        Deque<Integer> places = new ArrayDeque<>();
        nodes.add(root);
        places.add(0);
        while (!nodes.isEmpty()) {
            TopNode node = nodes.poll();
            int place = places.poll();
            visits++;
            lowest = Math.min(lowest, place);
            highest = Math.max(highest, place);
            seen.putIfAbsent(place, node.value);
            if (node.left != null) {
                nodes.add(node.left);
                places.add(place - 1);
            }
            if (node.right != null) {
                nodes.add(node.right);
                places.add(place + 1);
            }
        }
        return seen;
    }

    private void reset() {
        visits = 0;
        lowest = 0;
        highest = 0;
    }
}
