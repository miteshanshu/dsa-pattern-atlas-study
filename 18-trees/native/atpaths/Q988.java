package atlas.atpaths;

/** LeetCode 988, Smallest String Starting From Leaf: the smallest leaf to root reading. */
public final class Q988 {

    private Q988() {
    }

    public static String smallestFromLeaf(PathsNode root) {
        if (root == null) {
            return "";
        }
        return descend(root, "");
    }

    private static String descend(PathsNode node, String above) {
        String here = (char) ('a' + node.value) + above;
        if (node.left == null && node.right == null) {
            return here;
        }
        String best = null;
        if (node.left != null) {
            best = descend(node.left, here);
        }
        if (node.right != null) {
            String other = descend(node.right, here);
            if (best == null || other.compareTo(best) < 0) {
                best = other;
            }
        }
        return best;
    }
}
