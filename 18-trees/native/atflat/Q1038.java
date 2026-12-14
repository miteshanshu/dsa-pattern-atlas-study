package atlas.atflat;

/** LeetCode 1038. Binary Search Tree to Greater Sum Tree. */
public final class Q1038 {

    private static int running;

    private Q1038() {
    }

    public static FlatNode bstToGst(FlatNode root) {
        running = 0;
        return greater(root);
    }

    private static FlatNode greater(FlatNode node) {
        if (node == null) {
            return null;
        }
        FlatNode right = greater(node.right);
        running += node.value;
        int mine = running;
        FlatNode left = greater(node.left);
        return new FlatNode(mine, left, right);
    }
}
