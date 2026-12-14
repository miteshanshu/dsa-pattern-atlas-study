package atlas.atlca;

/** LeetCode 235, Lowest Common Ancestor of a Binary Search Tree: descent by value. */
public final class Q235 {

    private Q235() {
    }

    public static int lowestCommonAncestor(LcaNode root, int first, int second) {
        LcaNode at = root;
        while (at != null) {
            if (first < at.value && second < at.value) {
                at = at.left;
            } else if (first > at.value && second > at.value) {
                at = at.right;
            } else {
                return at.value;
            }
        }
        return -1;
    }
}
