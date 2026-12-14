package atlas.atlca;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * The same ancestor question answered two ways: once by returning what each subtree found, and once
 * by mapping every node to its parent and walking up.
 */
public final class Lca {

    private int visits;
    private int mapped;
    private int steps;

    public int visits() {
        return visits;
    }

    public int mapped() {
        return mapped;
    }

    public int steps() {
        return steps;
    }

    /** The value of the lowest shared ancestor, found by what each subtree reports. */
    public int byRecursion(LcaNode root, int first, int second) {
        reset();
        if (root == null) {
            return -1;
        }
        LcaNode found = climb(root, first, second);
        return found == null ? -1 : found.value;
    }

    private LcaNode climb(LcaNode node, int first, int second) {
        if (node == null) {
            return null;
        }
        visits++;
        if (node.value == first || node.value == second) {
            return node;
        }
        LcaNode left = climb(node.left, first, second);
        LcaNode right = climb(node.right, first, second);
        if (left != null && right != null) {
            return node;
        }
        return left != null ? left : right;
    }

    /** The value of the lowest shared ancestor, found by walking up from both values. */
    public int byParentMap(LcaNode root, int first, int second) {
        reset();
        if (root == null) {
            return -1;
        }
        Map<Integer, Integer> parent = new HashMap<>();
        record(root, -1, parent);
        if (!parent.containsKey(first) || !parent.containsKey(second)) {
            return -1;
        }
        Set<Integer> above = new HashSet<>();
        Integer at = first;
        while (at != null && at != -1) {
            above.add(at);
            steps++;
            at = parent.get(at);
        }
        Integer other = second;
        while (other != null && other != -1) {
            steps++;
            if (above.contains(other)) {
                return other;
            }
            other = parent.get(other);
        }
        return -1;
    }

    private void record(LcaNode node, int above, Map<Integer, Integer> parent) {
        if (node == null) {
            return;
        }
        visits++;
        parent.put(node.value, above);
        mapped++;
        record(node.left, node.value, parent);
        record(node.right, node.value, parent);
    }

    private void reset() {
        visits = 0;
        mapped = 0;
        steps = 0;
    }
}
