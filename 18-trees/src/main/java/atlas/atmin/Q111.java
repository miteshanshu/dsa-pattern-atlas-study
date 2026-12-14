package atlas.atmin;

import java.util.ArrayDeque;
import java.util.Deque;

/** LeetCode 111, Minimum Depth of Binary Tree: the nodes on the shortest root to leaf path. */
public final class Q111 {

    private Q111() {
    }

    public static int minDepth(MinNode root) {
        if (root == null) {
            return 0;
        }
        Deque<MinNode> queue = new ArrayDeque<>();
        queue.add(root);
        int depth = 0;
        while (!queue.isEmpty()) {
            int width = queue.size();
            depth++;
            for (int at = 0; at < width; at++) {
                MinNode node = queue.remove();
                if (node.left == null && node.right == null) {
                    return depth;
                }
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
        }
        return depth;
    }
}
