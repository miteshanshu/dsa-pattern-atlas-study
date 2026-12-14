package atlas.atmin;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The minimum depth in two forms: a queue that stops at the first leaf, and a recursion that must
 * not count a missing child as a leaf.
 */
public final class Minimum {

    private int visits;
    private int queueMax;
    private int levels;

    public int visits() {
        return visits;
    }

    public int queueMax() {
        return queueMax;
    }

    public int levels() {
        return levels;
    }

    /** The number of nodes on the shortest root to leaf path, read level by level. */
    public int byQueue(MinNode root) {
        visits = 0;
        queueMax = 0;
        levels = 0;
        if (root == null) {
            return 0;
        }
        Deque<MinNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int width = queue.size();
            if (width > queueMax) {
                queueMax = width;
            }
            levels++;
            for (int at = 0; at < width; at++) {
                MinNode node = queue.remove();
                visits++;
                if (node.left == null && node.right == null) {
                    return levels;
                }
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
        }
        return levels;
    }

    /** The same depth from a recursion, which treats a single child as a path and not as a leaf. */
    public int byRecursion(MinNode root) {
        visits = 0;
        queueMax = 0;
        levels = 0;
        return walk(root);
    }

    private int walk(MinNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        if (node.left == null) {
            return 1 + walk(node.right);
        }
        if (node.right == null) {
            return 1 + walk(node.left);
        }
        return 1 + Math.min(walk(node.left), walk(node.right));
    }
}
