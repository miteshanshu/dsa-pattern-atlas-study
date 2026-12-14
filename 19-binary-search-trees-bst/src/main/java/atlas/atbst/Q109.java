package atlas.atbst;

/** LeetCode 109. Convert Sorted List to Binary Search Tree. */
public final class Q109 {

    private static BstBalanced.Chain cursor;

    private Q109() {
    }

    /**
     * Builds a height-balanced search tree from a linked list in increasing order.
     *
     * <p>A list cannot be indexed, so the shape is built from the count and the values are filled
     * in afterwards: the recursion walks left, then the node, then right, and the cursor over the
     * list hands out the values in exactly that order. That makes one pass over the list.</p>
     */
    public static BstNode sortedListToBST(BstBalanced.Chain head) {
        cursor = head;
        return build(head == null ? 0 : head.size());
    }

    private static BstNode build(int size) {
        if (size == 0) {
            return null;
        }
        BstNode left = build(size / 2);
        BstNode node = new BstNode(cursor.value);
        cursor = cursor.next;
        node.left = left;
        node.right = build(size - size / 2 - 1);
        return node;
    }
}
