package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * The ordered descent and the ordered walk, the two ways the rule answers a question.
 *
 * <p>The descent follows one side per comparison, so its cost is the depth it reaches and the
 * values it compared are the path it took. The walk reads every value in sorted order, so a
 * question about a range, a rank or a merge is answered by pruning the sides the rule rules out
 * rather than by reading the whole tree.</p>
 */
public final class BstSearch {

    private final List<Integer> path = new ArrayList<>();
    private int steps;
    private int visits;

    /** Follows one side per comparison and returns the node that holds the value, or null. */
    public BstNode find(BstNode root, int value) {
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value == node.value) {
                return node;
            }
            node = value < node.value ? node.left : node.right;
        }
        return null;
    }

    /** The same descent written as a recursion, one call per comparison. */
    public BstNode findRecursive(BstNode node, int value) {
        if (node == null) {
            return null;
        }
        steps++;
        path.add(node.value);
        if (value == node.value) {
            return node;
        }
        return value < node.value ? findRecursive(node.left, value) : findRecursive(node.right, value);
    }

    /** The values compared on the way to the value, in the order they were compared. */
    public int[] pathTo(BstNode root, int value) {
        reset();
        find(root, value);
        return path.stream().mapToInt(Integer::intValue).toArray();
    }

    /** Counts the values smaller than the given one without reading the ones that cannot be. */
    public int countLess(BstNode node, int value) {
        if (node == null) {
            return 0;
        }
        visits++;
        if (node.value >= value) {
            return countLess(node.left, value);
        }
        return 1 + size(node.left) + countLess(node.right, value);
    }

    private static int size(BstNode node) {
        return node == null ? 0 : 1 + size(node.left) + size(node.right);
    }

    /** Collects the values inside a closed range, skipping the subtrees the range rules out. */
    public int[] inRange(BstNode node, int low, int high) {
        List<Integer> out = new ArrayList<>();
        collect(node, low, high, out);
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    private void collect(BstNode node, int low, int high, List<Integer> out) {
        if (node == null) {
            return;
        }
        visits++;
        if (node.value > low) {
            collect(node.left, low, high, out);
        }
        if (node.value >= low && node.value <= high) {
            out.add(node.value);
        }
        if (node.value < high) {
            collect(node.right, low, high, out);
        }
    }

    /** Merges the two sorted orders of two trees into one, reading each tree once. */
    public static int[] merge(BstNode first, BstNode second) {
        int[] a = new BstEngine().inorderOf(first);
        int[] b = new BstEngine().inorderOf(second);
        int[] out = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < a.length && j < b.length) {
            out[k++] = a[i] <= b[j] ? a[i++] : b[j++];
        }
        while (i < a.length) {
            out[k++] = a[i++];
        }
        while (j < b.length) {
            out[k++] = b[j++];
        }
        return out;
    }

    public int steps() {
        return steps;
    }

    public int visits() {
        return visits;
    }

    public void reset() {
        steps = 0;
        visits = 0;
        path.clear();
    }
}
