package atlas.atbst;

import java.util.HashMap;
import java.util.Map;

/** LeetCode 105. Construct Binary Tree from Preorder and Inorder Traversal. */
public final class Q105 {

    private static int index;
    private static final Map<Integer, Integer> POSITIONS = new HashMap<>();

    private Q105() {
    }

    /**
     * Builds the tree from the two orders.
     *
     * <p>The first value of the preorder is the root, and its position in the inorder says how many
     * values the left subtree holds. That count is what replaces the bound: the two orders are cut
     * at the same place, so the left subtree takes the next count values of the preorder and the
     * right subtree takes the rest.</p>
     */
    public static BstNode buildTree(int[] preorder, int[] inorder) {
        index = 0;
        POSITIONS.clear();
        for (int i = 0; i < inorder.length; i++) {
            POSITIONS.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length - 1);
    }

    private static BstNode build(int[] preorder, int low, int high) {
        if (low > high || index == preorder.length) {
            return null;
        }
        int value = preorder[index];
        index++;
        BstNode node = new BstNode(value);
        int middle = POSITIONS.get(value);
        node.left = build(preorder, low, middle - 1);
        node.right = build(preorder, middle + 1, high);
        return node;
    }
}
