package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 1382. Balance a Binary Search Tree. */
public final class Q1382 {

    private Q1382() {
    }

    /**
     * Returns a height-balanced tree holding the same values.
     *
     * <p>The order in order is the values in increasing order, so reading the tree once and
     * rebuilding from the middle of the range gives a balanced tree of the smallest possible
     * height.</p>
     */
    public static BstNode balanceBST(BstNode root) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        return build(order, 0, order.size() - 1);
    }

    private static void collect(BstNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node.value);
        collect(node.right, order);
    }

    private static BstNode build(List<Integer> order, int low, int high) {
        if (low > high) {
            return null;
        }
        int middle = (low + high) >>> 1;
        BstNode node = new BstNode(order.get(middle));
        node.left = build(order, low, middle - 1);
        node.right = build(order, middle + 1, high);
        return node;
    }
}
