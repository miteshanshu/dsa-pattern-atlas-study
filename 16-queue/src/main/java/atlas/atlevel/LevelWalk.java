package atlas.atlevel;

import java.util.ArrayList;
import java.util.List;

/** A level-order walk of a tree: the queue holds one level, and its size is read before the level is taken. */
public final class LevelWalk {

    private LevelWalk() {
    }

    public static List<List<Integer>> levels(TreeNode root) {
        return levels(root, new LevelStats());
    }

    public static List<List<Integer>> levels(TreeNode root, LevelStats stats) {
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }
        NodeQueue frontier = new NodeQueue();
        frontier.offer(root);
        stats.recordEnqueue();
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            List<Integer> row = new ArrayList<>(width);
            for (int i = 0; i < width; i++) {
                TreeNode node = frontier.poll();
                stats.recordDequeue();
                row.add(node.value());
                if (node.left() != null) {
                    frontier.offer(node.left());
                    stats.recordEnqueue();
                }
                if (node.right() != null) {
                    frontier.offer(node.right());
                    stats.recordEnqueue();
                }
            }
            stats.recordLevel(row.size());
            levels.add(row);
        }
        return levels;
    }
}
