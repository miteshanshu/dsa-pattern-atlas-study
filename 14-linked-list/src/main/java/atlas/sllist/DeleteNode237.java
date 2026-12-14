package atlas.sllist;

/**
 * Problem 237: delete a node of a singly linked list when only that node is given. The next node's value is copied into
 * the given node and the next node is unlinked, so the chain keeps its shape without a walk to the node before it.
 */
public final class DeleteNode237 {
    public void deleteNode(ListNode node) {
        if (node == null || node.next == null) {
            return;
        }
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
