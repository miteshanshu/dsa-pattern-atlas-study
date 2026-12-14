package atlas.atzig;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** LeetCode 107, Binary Tree Level Order Traversal II: the levels from the leaves up. */
public final class Q107 {

    private Q107() {
    }

    public static List<List<Integer>> levelOrderBottom(ZigNode root) {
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
            found.add(level);
        }
        Collections.reverse(found);
        return found;
    }
}
