package atlas.atbst;

/** LeetCode 1315. Sum of Nodes with Even-Valued Grandparent. */
public final class Q1315 {

    private Q1315() {
    }

    /**
     * The sum of the values whose grandparent holds an even value.
     *
     * <p>An ancestor is only useful two levels below where it was met, so the walk carries the
     * last two values down the recursion: the parent and the grandparent. Nothing has to be stored
     * on the nodes, and every node is read once.</p>
     */
    public static int sumEvenGrandparent(BstNode root) {
        return walk(root, null, null);
    }

    private static int walk(BstNode node, Integer parent, Integer grandparent) {
        if (node == null) {
            return 0;
        }
        int inside = grandparent != null && grandparent % 2 == 0 ? node.value : 0;
        return inside + walk(node.left, node.value, parent) + walk(node.right, node.value, parent);
    }
}
