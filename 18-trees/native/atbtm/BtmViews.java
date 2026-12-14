package atlas.atbtm;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** The view from below: the last value met at each horizontal distance. */
public final class BtmViews {

    private int visits;
    private int lowest;
    private int highest;
    private int distances;

    public int visits() {
        return visits;
    }

    public int lowest() {
        return lowest;
    }

    public int highest() {
        return highest;
    }

    public int distances() {
        return distances;
    }

    /** The last value met at each horizontal distance, left to right. */
    public List<Integer> bottom(BtmNode root) {
        return sweep(root, true);
    }

    /** The first value met at each horizontal distance, left to right. */
    public List<Integer> top(BtmNode root) {
        return sweep(root, false);
    }

    private List<Integer> sweep(BtmNode root, boolean lastWins) {
        reset();
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        Map<Integer, Integer> seen = new TreeMap<>();
        Deque<BtmNode> nodes = new ArrayDeque<>();
        Deque<Integer> places = new ArrayDeque<>();
        nodes.add(root);
        places.add(0);
        while (!nodes.isEmpty()) {
            BtmNode node = nodes.poll();
            int place = places.poll();
            visits++;
            lowest = Math.min(lowest, place);
            highest = Math.max(highest, place);
            if (lastWins) {
                seen.put(place, node.value);
            } else {
                seen.putIfAbsent(place, node.value);
            }
            if (node.left != null) {
                nodes.add(node.left);
                places.add(place - 1);
            }
            if (node.right != null) {
                nodes.add(node.right);
                places.add(place + 1);
            }
        }
        distances = seen.size();
        found.addAll(seen.values());
        return found;
    }

    private void reset() {
        visits = 0;
        lowest = 0;
        highest = 0;
        distances = 0;
    }
}
