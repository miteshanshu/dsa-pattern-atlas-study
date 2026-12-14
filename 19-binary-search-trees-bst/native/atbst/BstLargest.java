package atlas.atbst;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The kth largest value, found by walking the tree the other way round.
 *
 * <p>The walk in order reads left, node, right and emits the values increasing. The same walk
 * with the two sides exchanged reads right, node, left and emits them decreasing, so the kth
 * largest value is the kth value that walk emits and it costs k visits instead of the size of
 * the tree. The mirror is exact: every count of the seventh row has a twin here.</p>
 */
public final class BstLargest {

    private int visits;
    private int pushes;

    /** The kth largest value, found by a loop that stops after k values. */
    public int kthLargest(BstNode root, int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k must be at least one");
        }
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        int seen = 0;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                pushes++;
                node = node.right;
            }
            node = stack.pop();
            visits++;
            seen++;
            if (seen == k) {
                return node.value;
            }
            node = node.left;
        }
        throw new IllegalArgumentException("k is larger than the tree");
    }

    /** The same value as a recursion, which returns as soon as the kth visit happens. */
    public int kthLargestRecursive(BstNode root, int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k must be at least one");
        }
        Integer found = walk(root, k, new int[1]);
        if (found == null) {
            throw new IllegalArgumentException("k is larger than the tree");
        }
        return found;
    }

    private Integer walk(BstNode node, int k, int[] seen) {
        if (node == null) {
            return null;
        }
        Integer right = walk(node.right, k, seen);
        if (right != null) {
            return right;
        }
        visits++;
        if (++seen[0] == k) {
            return node.value;
        }
        return walk(node.left, k, seen);
    }

    /** The first k values of the decreasing order. */
    public int[] firstKDescending(BstNode root, int k) {
        if (k < 0) {
            throw new IllegalArgumentException("k must not be negative");
        }
        List<Integer> out = new ArrayList<>();
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        while ((node != null || !stack.isEmpty()) && out.size() < k) {
            while (node != null) {
                stack.push(node);
                pushes++;
                node = node.right;
            }
            node = stack.pop();
            visits++;
            out.add(node.value);
            node = node.left;
        }
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    /** The same value found by reading the whole tree and sorting it downwards. */
    public int kthLargestBySorting(BstNode root, int k) {
        List<Integer> values = new ArrayList<>();
        read(root, values);
        if (k < 1 || k > values.size()) {
            throw new IllegalArgumentException("k is outside the tree");
        }
        int[] sorted = values.stream().mapToInt(Integer::intValue).toArray();
        Arrays.sort(sorted);
        return sorted[sorted.length - k];
    }

    private void read(BstNode node, List<Integer> values) {
        if (node == null) {
            return;
        }
        visits++;
        values.add(node.value);
        read(node.left, values);
        read(node.right, values);
    }

    public int visits() {
        return visits;
    }

    public int pushes() {
        return pushes;
    }

    public void reset() {
        visits = 0;
        pushes = 0;
    }
}
