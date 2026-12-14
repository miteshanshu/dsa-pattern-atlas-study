package atlas.atlevel;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** LeetCode 637, Average of Levels in Binary Tree: one average per level. */
public final class Q637 {

    private Q637() {
    }

    public static List<Double> averageOfLevels(LevelNode root) {
        List<Double> averages = new ArrayList<>();
        Deque<LevelNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            long sum = 0;
            for (int at = 0; at < width; at++) {
                LevelNode node = queue.remove();
                sum += node.value;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            averages.add((double) sum / width);
        }
        return averages;
    }
}
