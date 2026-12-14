package atlas.atbld;

import java.util.HashMap;
import java.util.Map;

/** LeetCode 106. Construct Binary Tree from Inorder and Postorder Traversal. */
public final class Q106 {

    private static int[] in;
    private static int[] post;
    private static Map<Integer, Integer> where;

    private Q106() {
    }

    public static BldNode buildTree(int[] inorder, int[] postorder) {
        in = inorder;
        post = postorder;
        where = new HashMap<>();
        for (int at = 0; at < inorder.length; at++) {
            where.put(inorder[at], at);
        }
        return build(0, inorder.length - 1, postorder.length - 1);
    }

    private static BldNode build(int inStart, int inEnd, int postEnd) {
        if (inStart > inEnd || postEnd < 0) {
            return null;
        }
        int root = post[postEnd];
        int split = where.get(root);
        BldNode node = new BldNode(root);
        int rightSize = inEnd - split;
        node.right = build(split + 1, inEnd, postEnd - 1);
        node.left = build(inStart, split - 1, postEnd - rightSize - 1);
        return node;
    }
}
