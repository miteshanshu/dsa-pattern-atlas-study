package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * The floor and the ceiling of a value: the largest value not above it and the smallest not below.
 *
 * <p>A descent answers both with one comparison per level. When the node is smaller than the
 * target it is a candidate for the floor and everything below it on the left is smaller still, so
 * the descent goes right; when it is larger it is a candidate for the ceiling and the descent
 * goes left. The best candidate seen so far is kept, because the value that ends the descent may
 * not be the closest one.</p>
 */
public final class BstFloorCeil {

    private int steps;
    private final List<Integer> path = new ArrayList<>();

    /** The largest value not above the target, or null when every value is larger. */
    public Integer floor(BstNode root, int target) {
        Integer best = null;
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (node.value == target) {
                return target;
            }
            if (node.value < target) {
                best = node.value;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        return best;
    }

    /** The smallest value not below the target, or null when every value is smaller. */
    public Integer ceil(BstNode root, int target) {
        Integer best = null;
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (node.value == target) {
                return target;
            }
            if (node.value > target) {
                best = node.value;
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return best;
    }

    /** The floor as a recursion, which carries the best candidate down the calls. */
    public Integer floorRecursive(BstNode node, int target, Integer best) {
        if (node == null) {
            return best;
        }
        steps++;
        path.add(node.value);
        if (node.value == target) {
            return target;
        }
        if (node.value < target) {
            return floorRecursive(node.right, target, node.value);
        }
        return floorRecursive(node.left, target, best);
    }

    /** The ceiling as a recursion, the mirror of the floor. */
    public Integer ceilRecursive(BstNode node, int target, Integer best) {
        if (node == null) {
            return best;
        }
        steps++;
        path.add(node.value);
        if (node.value == target) {
            return target;
        }
        if (node.value > target) {
            return ceilRecursive(node.left, target, node.value);
        }
        return ceilRecursive(node.right, target, best);
    }

    /** The two answers of one descent, written as the pair they are. */
    public String both(BstNode root, int target) {
        reset();
        Integer low = floor(root, target);
        int lowSteps = steps;
        reset();
        Integer high = ceil(root, target);
        return "floor " + (low == null ? "none" : low) + " in " + lowSteps + " steps, ceil "
                + (high == null ? "none" : high) + " in " + steps + " steps";
    }

    /** The values the descent compared, from the root down. */
    public int[] visited() {
        return path.stream().mapToInt(Integer::intValue).toArray();
    }

    public int steps() {
        return steps;
    }

    public void reset() {
        steps = 0;
        path.clear();
    }
}
