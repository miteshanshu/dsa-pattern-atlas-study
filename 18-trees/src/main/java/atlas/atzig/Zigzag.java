package atlas.atzig;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * The zigzag walk in two forms: a queue that reverses every other level, and a depth-first walk
 * that puts the odd levels' values at the front of their list as it meets them.
 */
public final class Zigzag {

    private int visits;
    private int queueMax;
    private int flips;
    private int levels;
    private int maxDepth;
    private int frontInserts;

    public int visits() {
        return visits;
    }

    public int queueMax() {
        return queueMax;
    }

    public int flips() {
        return flips;
    }

    public int levels() {
        return levels;
    }

    public int maxDepth() {
        return maxDepth;
    }

    public int frontInserts() {
        return frontInserts;
    }

    private void reset() {
        visits = 0;
        queueMax = 0;
        flips = 0;
        levels = 0;
        maxDepth = 0;
        frontInserts = 0;
    }

    /** One list per level, left to right on even levels and reversed on odd ones. */
    public List<List<Integer>> byFlip(ZigNode root) {
        reset();
        List<List<Integer>> found = new ArrayList<>();
        Deque<ZigNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            if (width > queueMax) {
                queueMax = width;
            }
            List<Integer> level = new ArrayList<>();
            for (int at = 0; at < width; at++) {
                ZigNode node = queue.remove();
                visits++;
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            if (levels % 2 == 1) {
                Collections.reverse(level);
                flips++;
            }
            found.add(level);
            levels++;
        }
        return found;
    }

    /** The same lists from a depth-first walk, with the odd levels built back to front. */
    public List<List<Integer>> byDepth(ZigNode root) {
        reset();
        List<List<Integer>> found = new ArrayList<>();
        walk(root, 0, found);
        return found;
    }

    private void walk(ZigNode node, int depth, List<List<Integer>> found) {
        if (node == null) {
            return;
        }
        visits++;
        if (depth == found.size()) {
            found.add(new ArrayList<>());
            levels++;
        }
        if (depth > maxDepth) {
            maxDepth = depth;
        }
        if (depth % 2 == 1) {
            found.get(depth).add(0, node.value);
            frontInserts++;
            flips++;
        } else {
            found.get(depth).add(node.value);
        }
        walk(node.left, depth + 1, found);
        walk(node.right, depth + 1, found);
    }
}
