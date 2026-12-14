package atlas.atlevel;

import java.util.ArrayList;
import java.util.List;

/** The same levels read from the array form, so the answer comes from neither queue walk. */
public final class LevelOracle {

    private LevelOracle() {
    }

    /** The values level by level, taken from the array form of the tree. */
    public static List<List<Integer>> levels(Integer[] slots) {
        List<List<Integer>> found = new ArrayList<>();
        if (slots.length == 0 || slots[0] == null) {
            return found;
        }
        LevelNode[] built = new LevelNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            LevelNode node = new LevelNode(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                node.left = built[left];
            }
            if (right < slots.length) {
                node.right = built[right];
            }
            built[index] = node;
        }
        List<LevelNode> queue = new ArrayList<>();
        List<Integer> depth = new ArrayList<>();
        queue.add(built[0]);
        depth.add(0);
        for (int at = 0; at < queue.size(); at++) {
            LevelNode node = queue.get(at);
            int here = depth.get(at);
            while (found.size() <= here) {
                found.add(new ArrayList<>());
            }
            found.get(here).add(node.value);
            if (node.left != null) {
                queue.add(node.left);
                depth.add(here + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                depth.add(here + 1);
            }
        }
        return found;
    }

    /** A tree from the problem's level-order list, where a gap means that child is missing. */
    public static LevelNode fromLevelOrder(Integer[] levelOrder) {
        if (levelOrder.length == 0 || levelOrder[0] == null) {
            return null;
        }
        List<LevelNode> queue = new ArrayList<>();
        LevelNode root = new LevelNode(levelOrder[0]);
        queue.add(root);
        int at = 1;
        for (int index = 0; index < queue.size() && at < levelOrder.length; index++) {
            LevelNode node = queue.get(index);
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.left = new LevelNode(levelOrder[at]);
                queue.add(node.left);
            }
            at++;
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.right = new LevelNode(levelOrder[at]);
                queue.add(node.right);
            }
            at++;
        }
        return root;
    }
}
