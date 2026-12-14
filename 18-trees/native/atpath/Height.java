package atlas.atpath;

/**
 * The postorder walk that returns a height and keeps the best path on the way up, used for the
 * diameter in edges and for the maximum path sum.
 */
public final class Height {

    private int visits;
    private int best;
    private int bestSum;

    public int visits() {
        return visits;
    }

    public int best() {
        return best;
    }

    public int bestSum() {
        return bestSum;
    }

    /** The longest path in edges between any two nodes. */
    public int diameter(PathNode root) {
        visits = 0;
        best = 0;
        bestSum = 0;
        height(root);
        return best;
    }

    /** The largest sum along any path, where a path may start and end anywhere. */
    public int maxPathSum(PathNode root) {
        visits = 0;
        best = 0;
        bestSum = Integer.MIN_VALUE;
        gain(root);
        return bestSum;
    }

    private int height(PathNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int left = height(node.left);
        int right = height(node.right);
        if (left + right > best) {
            best = left + right;
        }
        return 1 + Math.max(left, right);
    }

    private int gain(PathNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int left = Math.max(0, gain(node.left));
        int right = Math.max(0, gain(node.right));
        if (node.value + left + right > bestSum) {
            bestSum = node.value + left + right;
        }
        return node.value + Math.max(left, right);
    }
}
