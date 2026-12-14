package atlas.atbst;

/** LeetCode 671. Second Minimum Node In a Binary Tree. */
public final class Q671 {

    private Q671() {
    }

    public static int findSecondMinimumValue(BstNode root) {
        if (root == null) {
            return -1;
        }
        long found = smallestAbove(root, root.value);
        return found == Long.MAX_VALUE ? -1 : (int) found;
    }

    private static long smallestAbove(BstNode node, int floor) {
        if (node == null) {
            return Long.MAX_VALUE;
        }
        if (node.value > floor) {
            return node.value;
        }
        long left = smallestAbove(node.left, floor);
        long right = smallestAbove(node.right, floor);
        return Math.min(left, right);
    }
}
