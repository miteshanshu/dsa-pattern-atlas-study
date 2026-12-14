package atlas.atpath;

import java.util.ArrayList;
import java.util.List;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class PathOracle {

    private PathOracle() {
    }

    /** The longest path in edges, measured between every pair of non-empty slots. */
    public static int diameter(Integer[] slots) {
        int best = 0;
        for (int first = 0; first < slots.length; first++) {
            if (slots[first] == null) {
                continue;
            }
            for (int second = first; second < slots.length; second++) {
                if (slots[second] == null) {
                    continue;
                }
                int length = distance(first, second);
                if (length > best) {
                    best = length;
                }
            }
        }
        return best;
    }

    private static int distance(int first, int second) {
        int at = first;
        int other = second;
        int steps = 0;
        while (at != other) {
            if (at > other) {
                at = (at - 1) / 2;
            } else {
                other = (other - 1) / 2;
            }
            steps++;
        }
        return steps;
    }

    /** The largest sum along any path, found by summing the unique path between every pair. */
    public static int maxPathSum(Integer[] slots) {
        int best = Integer.MIN_VALUE;
        for (int first = 0; first < slots.length; first++) {
            if (slots[first] == null) {
                continue;
            }
            for (int second = first; second < slots.length; second++) {
                if (slots[second] == null) {
                    continue;
                }
                int total = pathSum(slots, first, second);
                if (total > best) {
                    best = total;
                }
            }
        }
        return best;
    }

    private static int pathSum(Integer[] slots, int first, int second) {
        List<Integer> up = new ArrayList<>();
        int at = first;
        while (true) {
            up.add(at);
            if (at == 0) {
                break;
            }
            at = (at - 1) / 2;
        }
        int other = second;
        int total = 0;
        while (!up.contains(other)) {
            total += slots[other];
            other = (other - 1) / 2;
        }
        for (int index : up) {
            total += slots[index];
            if (index == other) {
                break;
            }
        }
        return total;
    }

    /** The longest run of equal values in edges, found by walking every node as a start. */
    public static int univalue(Integer[] slots) {
        int best = 0;
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] == null) {
                continue;
            }
            int through = 0;
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length && slots[left] != null && slots[left].equals(slots[index])) {
                through += 1 + downward(slots, left);
            }
            if (right < slots.length && slots[right] != null && slots[right].equals(slots[index])) {
                through += 1 + downward(slots, right);
            }
            if (through > best) {
                best = through;
            }
        }
        return best;
    }

    private static int downward(Integer[] slots, int index) {
        int best = 0;
        for (int side = 1; side <= 2; side++) {
            int child = 2 * index + side;
            if (child < slots.length && slots[child] != null && slots[child].equals(slots[index])) {
                int run = 1 + downward(slots, child);
                if (run > best) {
                    best = run;
                }
            }
        }
        return best;
    }

    /** The array form written back as references. */
    public static PathNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        PathNode[] built = new PathNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            PathNode node = new PathNode(slots[index]);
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
