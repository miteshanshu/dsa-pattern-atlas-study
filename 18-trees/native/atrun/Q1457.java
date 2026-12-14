package atlas.atrun;

/** LeetCode 1457, Pseudo-Palindromic Paths in a Binary Tree: paths whose digits can be rearranged. */
public final class Q1457 {

    private Q1457() {
    }

    public static int pseudoPalindromicPaths(RunNode root) {
        if (root == null) {
            return 0;
        }
        return descend(root, 0);
    }

    private static int descend(RunNode node, int mask) {
        int next = mask ^ (1 << node.value);
        if (node.left == null && node.right == null) {
            return Integer.bitCount(next) <= 1 ? 1 : 0;
        }
        int found = 0;
        if (node.left != null) {
            found += descend(node.left, next);
        }
        if (node.right != null) {
            found += descend(node.right, next);
        }
        return found;
    }
}
