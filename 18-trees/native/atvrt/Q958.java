package atlas.atvrt;

import java.util.Deque;
import java.util.LinkedList;

/** LeetCode 958, Check Completeness of a Binary Tree: no node may follow a gap in level order. */
public final class Q958 {

    private Q958() {
    }

    public static boolean isCompleteTree(VrtNode root) {
        if (root == null) {
            return true;
        }
        Deque<VrtNode> queue = new LinkedList<>();
        queue.add(root);
        boolean sawGap = false;
        while (!queue.isEmpty()) {
            VrtNode node = queue.poll();
            if (node == null) {
                sawGap = true;
                continue;
            }
            if (sawGap) {
                return false;
            }
            queue.add(node.left);
            queue.add(node.right);
        }
        return true;
    }
}
