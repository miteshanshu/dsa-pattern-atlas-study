package atlas.clone;

/** Problem 1367, Linked List in Binary Tree: is the chain a downward path of the tree. */
public final class ListInTree1367 {
    public boolean isSubPath(ListNode head, TreeNode root) {
        if (root == null) {
            return false;
        }
        return matches(head, root) || isSubPath(head, root.left) || isSubPath(head, root.right);
    }

    private boolean matches(ListNode chain, TreeNode node) {
        if (chain == null) {
            return true;
        }
        if (node == null || node.value != chain.value) {
            return false;
        }
        return matches(chain.next, node.left) || matches(chain.next, node.right);
    }
}
