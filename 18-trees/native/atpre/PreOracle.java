package atlas.atpre;

import java.util.ArrayList;
import java.util.List;

/** Preorder read from the array form, so the answer does not come from either walk. */
public final class PreOracle {

    private PreOracle() {
    }

    /** The values in preorder, taken from the array form of the tree. */
    public static List<Integer> preorder(Integer[] levelOrder) {
        List<Integer> order = new ArrayList<>();
        visit(levelOrder, 0, order);
        return order;
    }

    private static void visit(Integer[] slots, int index, List<Integer> order) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        order.add(slots[index]);
        visit(slots, 2 * index + 1, order);
        visit(slots, 2 * index + 2, order);
    }

    /** The array form of a tree, written by position, for the oracle above. */
    public static Integer[] slots(PreNode root) {
        List<PreNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        int widest = -1;
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        for (int at = 0; at < queue.size(); at++) {
            PreNode node = queue.get(at);
            int index = where.get(at);
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (index > widest) {
                widest = index;
            }
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        Integer[] slots = new Integer[widest + 1];
        for (int index = 0; index < slots.length; index++) {
            slots[index] = index < values.size() ? values.get(index) : null;
        }
        return slots;
    }

    /** A tree from the problem's level-order list, where a gap means that child is missing. */
    public static PreNode fromLevelOrder(Integer[] levelOrder) {
        if (levelOrder.length == 0 || levelOrder[0] == null) {
            return null;
        }
        List<PreNode> queue = new ArrayList<>();
        PreNode root = new PreNode(levelOrder[0]);
        queue.add(root);
        int at = 1;
        for (int index = 0; index < queue.size() && at < levelOrder.length; index++) {
            PreNode node = queue.get(index);
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.left = new PreNode(levelOrder[at]);
                queue.add(node.left);
            }
            at++;
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.right = new PreNode(levelOrder[at]);
                queue.add(node.right);
            }
            at++;
        }
        return root;
    }
}
