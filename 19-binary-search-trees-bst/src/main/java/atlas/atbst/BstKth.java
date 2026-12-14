package atlas.atbst;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The kth value of the order, found by walking in order and stopping at the kth visit.
 *
 * <p>The walk in order of a search tree increases, so the kth smallest value is the kth value
 * the walk emits. A walk that stops at that value costs k visits instead of the size of the
 * tree, which is the whole reason the order is worth keeping. The loop holds the pending left
 * sides in a stack and the recursion holds them in its calls, and both count one visit per
 * value emitted.</p>
 */
public final class BstKth {

    private int visits;
    private int pushes;

    /** The kth smallest value, found by a loop that stops after k values. */
    public int kthSmallest(BstNode root, int k) {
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
                node = node.left;
            }
            node = stack.pop();
            visits++;
            seen++;
            if (seen == k) {
                return node.value;
            }
            node = node.right;
        }
        throw new IllegalArgumentException("k is larger than the tree");
    }

    /** The same value as a recursion, which returns as soon as the kth visit happens. */
    public int kthSmallestRecursive(BstNode root, int k) {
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
        Integer left = walk(node.left, k, seen);
        if (left != null) {
            return left;
        }
        visits++;
        if (++seen[0] == k) {
            return node.value;
        }
        return walk(node.right, k, seen);
    }

    /** The first k values of the order, which is the same walk stopped at the kth value. */
    public int[] firstK(BstNode root, int k) {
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
                node = node.left;
            }
            node = stack.pop();
            visits++;
            out.add(node.value);
            node = node.right;
        }
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    /** The same value found by reading the whole tree and sorting it, which costs the size. */
    public int kthBySorting(BstNode root, int k) {
        List<Integer> values = new ArrayList<>();
        read(root, values);
        if (k < 1 || k > values.size()) {
            throw new IllegalArgumentException("k is outside the tree");
        }
        int[] sorted = values.stream().mapToInt(Integer::intValue).toArray();
        Arrays.sort(sorted);
        return sorted[k - 1];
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
