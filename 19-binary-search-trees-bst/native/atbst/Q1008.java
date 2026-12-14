package atlas.atbst;

/** LeetCode 1008. Construct Binary Search Tree from Preorder Traversal. */
public final class Q1008 {

    private static int index;

    private Q1008() {
    }

    /**
     * Builds the tree the preorder names.
     *
     * <p>The sequence is read once with a pointer, and the bound decides where a subtree ends:
     * a value above the bound cannot belong to it, so the call returns without moving the pointer
     * and the caller's right subtree picks the value up.</p>
     */
    public static BstNode bstFromPreorder(int[] preorder) {
        index = 0;
        return build(preorder, Integer.MAX_VALUE);
    }

    private static BstNode build(int[] preorder, int bound) {
        if (index == preorder.length || preorder[index] > bound) {
            return null;
        }
        BstNode node = new BstNode(preorder[index]);
        index++;
        node.left = build(preorder, node.value);
        node.right = build(preorder, bound);
        return node;
    }
}
