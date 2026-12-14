package atlas.atzig;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** LeetCode 103, Binary Tree Zigzag Level Order Traversal: levels that alternate direction. */
public final class Q103 {

    private Q103() {
    }

    public static List<List<Integer>> zigzagLevelOrder(ZigNode root) {
        List<List<Integer>> found = new ArrayList<>();
        Deque<ZigNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int at = 0; at < width; at++) {
                ZigNode node = queue.remove();
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            if (found.size() % 2 == 1) {
                Collections.reverse(level);
            }
            found.add(level);
        }
        return found;
    }
}
