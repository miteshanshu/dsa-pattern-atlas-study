package atlas.atlevel;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * The level order walk in two forms: a queue drained one level at a time by its own size, and a
 * queue that carries a marker between levels.
 */
public final class LevelOrder {

    private int visits;
    private int queueMax;
    private int markers;
    private int levels;

    public int visits() {
        return visits;
    }

    public int queueMax() {
        return queueMax;
    }

    public int markers() {
        return markers;
    }

    public int levels() {
        return levels;
    }

    /** One list per level, reading the queue's size before each level. */
    public List<List<Integer>> bySize(LevelNode root) {
        visits = 0;
        queueMax = 0;
        markers = 0;
        levels = 0;
        List<List<Integer>> found = new ArrayList<>();
        Deque<LevelNode> queue = new ArrayDeque<>();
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
                LevelNode node = queue.remove();
                visits++;
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            found.add(level);
            levels++;
        }
        return found;
    }

    /** One list per level, with a null marker pushed after the last node of each level. */
    public List<List<Integer>> byMarker(LevelNode root) {
        visits = 0;
        queueMax = 0;
        markers = 0;
        levels = 0;
        List<List<Integer>> found = new ArrayList<>();
        Deque<LevelNode> queue = new LinkedList<>();
        if (root == null) {
            return found;
        }
        queue.add(root);
        queue.add(null);
        markers++;
        List<Integer> level = new ArrayList<>();
        while (!queue.isEmpty()) {
            if (queue.size() > queueMax) {
                queueMax = queue.size();
            }
            LevelNode node = queue.remove();
            if (node == null) {
                found.add(level);
                levels++;
                level = new ArrayList<>();
                if (!queue.isEmpty()) {
                    queue.add(null);
                    markers++;
                }
                continue;
            }
            visits++;
            level.add(node.value);
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
        return found;
    }
}
