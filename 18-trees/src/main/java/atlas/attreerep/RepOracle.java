package atlas.attreerep;

import java.util.ArrayList;
import java.util.List;

/** The same tree read without either form's own helpers: one queue of nodes and their slots. */
public final class RepOracle {

    private RepOracle() {
    }

    /** The values in breadth-first order, with a gap left out of the list. */
    public static List<Integer> levelOrder(BinNode root) {
        List<Integer> seen = new ArrayList<>();
        List<BinNode> queue = new ArrayList<>();
        if (root != null) {
            queue.add(root);
        }
        for (int at = 0; at < queue.size(); at++) {
            BinNode node = queue.get(at);
            seen.add(node.value);
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
        return seen;
    }

    /** The number of nodes, counted by walking the queue. */
    public static int nodes(BinNode root) {
        return levelOrder(root).size();
    }

    /** The height, counted as the longest run of edges down to a leaf. */
    public static int height(BinNode root) {
        if (root == null) {
            return -1;
        }
        return 1 + Math.max(height(root.left), height(root.right));
    }

}
