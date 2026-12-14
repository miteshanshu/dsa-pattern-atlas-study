package atlas.attreerep;

/** LeetCode 617, Merge Two Binary Trees: overlapping nodes add, gaps take the other tree's node. */
public final class Q617 {

    private Q617() {
    }

    /** A tree of the sums where both trees have a node, and of the single node where one is missing. */
    public static BinNode mergeTrees(BinNode first, BinNode second) {
        if (first == null) {
            return second;
        }
        if (second == null) {
            return first;
        }
        BinNode merged = new BinNode(first.value + second.value);
        merged.left = mergeTrees(first.left, second.left);
        merged.right = mergeTrees(first.right, second.right);
        return merged;
    }
}
