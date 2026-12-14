package atlas.atbst;

import java.util.HashMap;
import java.util.Map;

/** LeetCode 889. Construct Binary Tree from Preorder and Postorder Traversal. */
public final class Q889 {

    private static int index;
    private static final Map<Integer, Integer> POSITIONS = new HashMap<>();

    private Q889() {
    }

    /**
     * Builds the tree from the two orders, where the first value of the preorder is the root and
     * the value after it starts the left subtree.
     *
     * <p>With no inorder there is no count to cut at, so the left subtree's size comes from the
     * postorder instead: the value after the root in the preorder is the root of the left subtree,
     * and its position in the postorder says how many values that subtree holds.</p>
     */
    public static BstNode constructFromPrePost(int[] preorder, int[] postorder) {
        index = 0;
        POSITIONS.clear();
        for (int i = 0; i < postorder.length; i++) {
            POSITIONS.put(postorder[i], i);
        }
        return build(preorder, postorder, 0, postorder.length - 1);
    }

    private static BstNode build(int[] preorder, int[] postorder, int low, int high) {
        if (low > high || index == preorder.length) {
            return null;
        }
        BstNode node = new BstNode(preorder[index]);
        index++;
        if (low == high) {
            return node;
        }
        int middle = POSITIONS.get(preorder[index]);
        node.left = build(preorder, postorder, low, middle);
        node.right = build(preorder, postorder, middle + 1, high - 1);
        return node;
    }
}
