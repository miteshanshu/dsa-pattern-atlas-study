package atlas.atdepth;

import java.util.ArrayDeque;
import java.util.Deque;

/** The maximum depth in two forms: a recursion that asks each subtree, and a queue that counts levels. */
public final class Depth {

    private int visits;
    private int queueMax;
    private int levels;
    private int deepest;

    public int visits() {
        return visits;
    }

    public int queueMax() {
        return queueMax;
    }

    public int levels() {
        return levels;
    }

    public int deepest() {
        return deepest;
    }

    /** The depth of the tree, one level at a time, without a queue. */
    public int byRecursion(DepthNode root) {
        visits = 0;
        queueMax = 0;
        levels = 0;
        deepest = 0;
        int depth = walk(root, 1);
        return depth;
    }

    private int walk(DepthNode node, int at) {
        if (node == null) {
            return 0;
        }
        visits++;
        if (at > deepest) {
            deepest = at;
        }
        int below = Math.max(walk(node.left, at + 1), walk(node.right, at + 1));
        return below + 1;
    }

    /** The same depth from a queue that counts how many levels it drains. */
    public int byQueue(DepthNode root) {
        visits = 0;
        queueMax = 0;
        levels = 0;
        deepest = 0;
        Deque<DepthNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            if (width > queueMax) {
                queueMax = width;
            }
            for (int at = 0; at < width; at++) {
                DepthNode node = queue.remove();
                visits++;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            levels++;
        }
        deepest = levels;
        return levels;
    }
}
