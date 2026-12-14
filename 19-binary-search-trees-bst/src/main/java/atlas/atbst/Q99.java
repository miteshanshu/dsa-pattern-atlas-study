package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 99. Recover Binary Search Tree. */
public final class Q99 {

    private Q99() {
    }

    /**
     * Exchanges the two misplaced values and returns the root, keeping every link where it was.
     *
     * <p>The walk in order of a search tree increases, so the two misplaced values show up as the
     * values that break the increase. The first break names the larger of the pair and the last
     * break names the smaller, which is why the two ends are kept rather than the first pair
     * alone: two values that are far apart in the order break it twice.</p>
     */
    public static BstNode recoverTree(BstNode root) {
        List<BstNode> order = new ArrayList<>();
        collect(root, order);
        BstNode first = null;
        BstNode second = null;
        for (int i = 1; i < order.size(); i++) {
            if (order.get(i).value < order.get(i - 1).value) {
                if (first == null) {
                    first = order.get(i - 1);
                }
                second = order.get(i);
            }
        }
        if (first == null) {
            return root;
        }
        return rebuild(root, first, second);
    }

    private static void collect(BstNode node, List<BstNode> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node);
        collect(node.right, order);
    }

    private static BstNode rebuild(BstNode node, BstNode first, BstNode second) {
        if (node == null) {
            return null;
        }
        int value = node == first ? second.value : node == second ? first.value : node.value;
        BstNode fresh = new BstNode(value);
        fresh.left = rebuild(node.left, first, second);
        fresh.right = rebuild(node.right, first, second);
        return fresh;
    }
}
