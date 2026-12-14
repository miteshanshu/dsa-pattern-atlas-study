package atlas.flatten;

/** Problem 112, Path Sum: true when some root to leaf path adds up to the target. */
public final class PathSum112 {
    public boolean hasPathSum(Branch root, int targetSum) {
        if (root == null) {
            return false;
        }
        int left = targetSum - root.value;
        if (root.left == null && root.right == null) {
            return left == 0;
        }
        return hasPathSum(root.left, left) || hasPathSum(root.right, left);
    }
}
