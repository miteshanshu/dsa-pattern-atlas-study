package atlas.flatten;

/**
 * Problem 1022, Sum of Root To Leaf Binary Numbers.
 * Each root to leaf path reads as a binary number; the answer is their sum.
 */
public final class RootToLeaf1022 {
    private int total;

    public int sumRootToLeaf(Branch root) {
        total = 0;
        descend(root, 0);
        return total;
    }

    private void descend(Branch node, int carried) {
        if (node == null) {
            return;
        }
        int next = (carried << 1) | node.value;
        if (node.left == null && node.right == null) {
            total += next;
            return;
        }
        descend(node.left, next);
        descend(node.right, next);
    }
}
