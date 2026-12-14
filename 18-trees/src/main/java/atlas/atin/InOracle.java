package atlas.atin;

import java.util.ArrayList;
import java.util.List;

/** The same order read from the array form, so the answer comes from neither walk. */
public final class InOracle {

    private InOracle() {
    }

    /** The values in inorder, taken from the array form of the tree. */
    public static List<Integer> inorder(Integer[] levelOrder) {
        List<Integer> order = new ArrayList<>();
        visit(levelOrder, 0, order);
        return order;
    }

    private static void visit(Integer[] slots, int index, List<Integer> order) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        visit(slots, 2 * index + 1, order);
        order.add(slots[index]);
        visit(slots, 2 * index + 2, order);
    }

    /** A tree from the problem's level-order list, where a gap means that child is missing. */
    public static InNode fromLevelOrder(Integer[] levelOrder) {
        if (levelOrder.length == 0 || levelOrder[0] == null) {
            return null;
        }
        List<InNode> queue = new ArrayList<>();
        InNode root = new InNode(levelOrder[0]);
        queue.add(root);
        int at = 1;
        for (int index = 0; index < queue.size() && at < levelOrder.length; index++) {
            InNode node = queue.get(index);
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.left = new InNode(levelOrder[at]);
                queue.add(node.left);
            }
            at++;
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.right = new InNode(levelOrder[at]);
                queue.add(node.right);
            }
            at++;
        }
        return root;
    }
}
