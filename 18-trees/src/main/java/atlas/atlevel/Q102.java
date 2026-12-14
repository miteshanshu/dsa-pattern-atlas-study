package atlas.atlevel;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** LeetCode 102, Binary Tree Level Order Traversal: one list per level, top to bottom. */
public final class Q102 {

    private Q102() {
    }

    public static List<List<Integer>> levelOrder(LevelNode root) {
        List<List<Integer>> found = new ArrayList<>();
        Deque<LevelNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int at = 0; at < width; at++) {
                LevelNode node = queue.remove();
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            found.add(level);
        }
        return found;
    }
}
