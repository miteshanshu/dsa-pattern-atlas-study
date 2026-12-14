package atlas.atbld;

import java.util.HashMap;
import java.util.Map;

/** LeetCode 105. Construct Binary Tree from Preorder and Inorder Traversal. */
public final class Q105 {

    private static int[] pre;
    private static int[] in;
    private static Map<Integer, Integer> where;

    private Q105() {
    }

    public static BldNode buildTree(int[] preorder, int[] inorder) {
        pre = preorder;
        in = inorder;
        where = new HashMap<>();
        for (int at = 0; at < inorder.length; at++) {
            where.put(inorder[at], at);
        }
        return build(0, preorder.length - 1, 0, inorder.length - 1);
    }

    private static BldNode build(int preStart, int preEnd, int inStart, int inEnd) {
        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }
        int root = pre[preStart];
        int split = where.get(root);
        BldNode node = new BldNode(root);
        int leftSize = split - inStart;
        node.left = build(preStart + 1, preStart + leftSize, inStart, split - 1);
        node.right = build(preStart + leftSize + 1, preEnd, split + 1, inEnd);
        return node;
    }
}
