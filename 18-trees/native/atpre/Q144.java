package atlas.atpre;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 144, Binary Tree Preorder Traversal: node, then left subtree, then right subtree. */
public final class Q144 {

    private Q144() {
    }

    /** The values of the tree in preorder. */
    public static List<Integer> preorderTraversal(PreNode root) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        return order;
    }

    private static void collect(PreNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        order.add(node.value);
        collect(node.left, order);
        collect(node.right, order);
    }
}
