package atlas.atbtm;

import java.util.ArrayDeque;
import java.util.Deque;

/** LeetCode 993. Cousins in Binary Tree. */
public final class Q993 {

    private Q993() {
    }

    public static boolean isCousins(BtmNode root, int x, int y) {
        if (root == null) {
            return false;
        }
        Deque<BtmNode> nodes = new ArrayDeque<>();
        Deque<Integer> parents = new ArrayDeque<>();
        nodes.add(root);
        parents.add(-1);
        int depth = 0;
        int xDepth = -1;
        int yDepth = -1;
        int xParent = -2;
        int yParent = -2;
        while (!nodes.isEmpty()) {
            int size = nodes.size();
            for (int i = 0; i < size; i++) {
                BtmNode node = nodes.poll();
                int parent = parents.poll();
                if (node.value == x) {
                    xDepth = depth;
                    xParent = parent;
                }
                if (node.value == y) {
                    yDepth = depth;
                    yParent = parent;
                }
                if (node.left != null) {
                    nodes.add(node.left);
                    parents.add(node.value);
                }
                if (node.right != null) {
                    nodes.add(node.right);
                    parents.add(node.value);
                }
            }
            if (xDepth >= 0 && yDepth >= 0) {
                break;
            }
            depth++;
        }
        return xDepth >= 0 && xDepth == yDepth && xParent != yParent;
    }
}
