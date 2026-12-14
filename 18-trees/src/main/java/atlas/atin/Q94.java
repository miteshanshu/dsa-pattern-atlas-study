package atlas.atin;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 94, Binary Tree Inorder Traversal: left subtree, then the node, then the right. */
public final class Q94 {

    private Q94() {
    }

    /** The values of the tree in inorder. */
    public static List<Integer> inorderTraversal(InNode root) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        return order;
    }

    private static void collect(InNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node.value);
        collect(node.right, order);
    }
}
