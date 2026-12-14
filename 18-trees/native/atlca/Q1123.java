package atlas.atlca;

/** LeetCode 1123, Lowest Common Ancestor of Deepest Leaves: depth and node together. */
public final class Q1123 {

    private Q1123() {
    }

    public static int lcaDeepestLeaves(LcaNode root) {
        if (root == null) {
            return -1;
        }
        return deepest(root).node.value;
    }

    private static Answer deepest(LcaNode node) {
        if (node == null) {
            return new Answer(null, 0);
        }
        Answer left = deepest(node.left);
        Answer right = deepest(node.right);
        if (left.depth > right.depth) {
            return new Answer(left.node, left.depth + 1);
        }
        if (right.depth > left.depth) {
            return new Answer(right.node, right.depth + 1);
        }
        return new Answer(node, left.depth + 1);
    }

    private static final class Answer {
        final LcaNode node;
        final int depth;

        Answer(LcaNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }
}
