package atlas.atlrv;

/** LeetCode 1448. Count Good Nodes in Binary Tree. */
public final class Q1448 {

    private Q1448() {
    }

    public static int goodNodes(LrvNode root) {
        return count(root, Integer.MIN_VALUE);
    }

    private static int count(LrvNode node, int best) {
        if (node == null) {
            return 0;
        }
        int found = node.value >= best ? 1 : 0;
        int top = Math.max(best, node.value);
        return found + count(node.left, top) + count(node.right, top);
    }
}
