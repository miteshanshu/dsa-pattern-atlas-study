package atlas.atbst;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Two values of a search tree that add to a target, found from the ordered walk with two pointers,
 * and the same question answered by a set of the values already read.
 *
 * <p>The walk in order of a search tree reads the values sorted, so the pair question becomes the
 * two-pointer question of a sorted array: the smallest value and the largest are compared, and a
 * sum that is too small moves the left pointer up while a sum that is too large moves the right
 * pointer down. The walk costs one visit per node and the pointers cost one move per step.</p>
 *
 * <p>The set form asks a different question of every node: whether the value that would complete
 * the pair has already been read. It needs no order and no second pointer, and it stops as soon as
 * the complement is found, which is often before the whole tree is read.</p>
 */
public final class BstTwoSum {

    private int visits;
    private int steps;
    private final List<Integer> order = new ArrayList<>();

    /** The two values that add to the target, or null when no pair does. */
    public int[] pair(BstNode root, int target) {
        order.clear();
        build(root);
        int low = 0;
        int high = order.size() - 1;
        while (low < high) {
            steps++;
            int sum = order.get(low) + order.get(high);
            if (sum == target) {
                return new int[] {order.get(low), order.get(high)};
            }
            if (sum < target) {
                low++;
            } else {
                high--;
            }
        }
        return null;
    }

    /** Whether two values add to the target, read with a set of the values already seen. */
    public boolean pairBySet(BstNode root, int target) {
        return scan(root, target, new HashSet<>());
    }

    private boolean scan(BstNode node, int target, Set<Integer> seen) {
        if (node == null) {
            return false;
        }
        visits++;
        steps++;
        if (seen.contains(target - node.value)) {
            return true;
        }
        seen.add(node.value);
        return scan(node.left, target, seen) || scan(node.right, target, seen);
    }

    private void build(BstNode node) {
        if (node == null) {
            return;
        }
        build(node.left);
        visits++;
        order.add(node.value);
        build(node.right);
    }

    /** The two forms side by side, each from its own count. */
    public String routes(BstNode root, int target) {
        reset();
        int[] one = pair(root, target);
        int walked = visits;
        int moves = steps;
        reset();
        boolean two = pairBySet(root, target);
        int read = visits;
        int lookups = steps;
        String first = one == null ? "none" : one[0] + "+" + one[1];
        return "order " + first + " after " + walked + " reads and " + moves + " moves, set " + two
                + " after " + read + " reads and " + lookups + " lookups";
    }

    /** The sorted order the last walk built. */
    public List<Integer> order() {
        return List.copyOf(order);
    }

    /** The nodes read since the last reset. */
    public int visits() {
        return visits;
    }

    /** The pointer moves or set lookups since the last reset. */
    public int steps() {
        return steps;
    }

    /** Clears the counts and the order. */
    public void reset() {
        visits = 0;
        steps = 0;
        order.clear();
    }
}
