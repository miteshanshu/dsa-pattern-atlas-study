package atlas.atpost;

import java.util.ArrayList;
import java.util.List;

/** The same order read from the array form, so the answer comes from neither walk. */
public final class PostOracle {

    private PostOracle() {
    }

    /** The values in postorder, taken from the array form of the tree. */
    public static List<Integer> postorder(Integer[] levelOrder) {
        List<Integer> order = new ArrayList<>();
        visit(levelOrder, 0, order);
        return order;
    }

    private static void visit(Integer[] slots, int index, List<Integer> order) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        visit(slots, 2 * index + 1, order);
        visit(slots, 2 * index + 2, order);
        order.add(slots[index]);
    }

    /** A tree from the problem's level-order list, where a gap means that child is missing. */
    public static PostNode fromLevelOrder(Integer[] levelOrder) {
        if (levelOrder.length == 0 || levelOrder[0] == null) {
            return null;
        }
        List<PostNode> queue = new ArrayList<>();
        PostNode root = new PostNode(levelOrder[0]);
        queue.add(root);
        int at = 1;
        for (int index = 0; index < queue.size() && at < levelOrder.length; index++) {
            PostNode node = queue.get(index);
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.left = new PostNode(levelOrder[at]);
                queue.add(node.left);
            }
            at++;
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.right = new PostNode(levelOrder[at]);
                queue.add(node.right);
            }
            at++;
        }
        return root;
    }

    /** The array form of a tree, written by position, with a gap where a child is missing. */
    public static Integer[] slots(PostNode root) {
        List<PostNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        int widest = -1;
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        for (int at = 0; at < queue.size(); at++) {
            PostNode node = queue.get(at);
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

    /** The leaves in left-to-right order, which is what a postorder walk meets in order. */
    public static List<Integer> leaves(PostNode root) {
        List<Integer> found = new ArrayList<>();
        collect(root, found);
        return found;
    }

    private static void collect(PostNode node, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            found.add(node.value);
            return;
        }
        collect(node.left, found);
        collect(node.right, found);
    }
}
