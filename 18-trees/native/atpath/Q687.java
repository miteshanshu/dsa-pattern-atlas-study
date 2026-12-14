package atlas.atpath;

/** LeetCode 687, Longest Univalue Path: the longest run of equal values, in edges. */
public final class Q687 {

    private int best;

    public int longestUnivaluePath(PathNode root) {
        best = 0;
        run(root);
        return best;
    }

    private int run(PathNode node) {
        if (node == null) {
            return 0;
        }
        int left = run(node.left);
        int right = run(node.right);
        int through = 0;
        int upward = 0;
        if (node.left != null && node.left.value == node.value) {
            through += left + 1;
            upward = Math.max(upward, left + 1);
        }
        if (node.right != null && node.right.value == node.value) {
            through += right + 1;
            upward = Math.max(upward, right + 1);
        }
        if (through > best) {
            best = through;
        }
        return upward;
    }
}
