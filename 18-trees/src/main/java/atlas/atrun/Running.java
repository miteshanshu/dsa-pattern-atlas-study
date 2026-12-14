package atlas.atrun;

/**
 * Walks that carry a state down the path and read it at the leaves: a running sum, a parity mask
 * over the digits on the path, and the smallest and largest value seen above.
 */
public final class Running {

    private int visits;
    private int leaves;
    private int paths;
    private int target;

    public int visits() {
        return visits;
    }

    public int leaves() {
        return leaves;
    }

    public int paths() {
        return paths;
    }

    /** How many root to leaf paths add up to the target. */
    public int hits(RunNode root, int target) {
        reset();
        this.target = target;
        if (root == null) {
            return 0;
        }
        walk(root, 0);
        return paths;
    }

    private void walk(RunNode node, int sum) {
        visits++;
        int next = sum + node.value;
        if (node.left == null && node.right == null) {
            leaves++;
            if (next == target) {
                paths++;
            }
            return;
        }
        if (node.left != null) {
            walk(node.left, next);
        }
        if (node.right != null) {
            walk(node.right, next);
        }
    }

    /** How many root to leaf paths can be permuted into a palindrome. */
    public int pseudoPalindromic(RunNode root) {
        reset();
        if (root == null) {
            return 0;
        }
        mask(root, 0);
        return paths;
    }

    private void mask(RunNode node, int seen) {
        visits++;
        int next = seen ^ (1 << node.value);
        if (node.left == null && node.right == null) {
            leaves++;
            if (Integer.bitCount(next) <= 1) {
                paths++;
            }
            return;
        }
        if (node.left != null) {
            mask(node.left, next);
        }
        if (node.right != null) {
            mask(node.right, next);
        }
    }

    /** The largest difference between a value and any value above it. */
    public int maxDifference(RunNode root) {
        reset();
        if (root == null) {
            return 0;
        }
        return spread(root, root.value, root.value);
    }

    private int spread(RunNode node, int low, int high) {
        visits++;
        int best = Math.max(high - node.value, node.value - low);
        int nextLow = Math.min(low, node.value);
        int nextHigh = Math.max(high, node.value);
        if (node.left != null) {
            best = Math.max(best, spread(node.left, nextLow, nextHigh));
        }
        if (node.right != null) {
            best = Math.max(best, spread(node.right, nextLow, nextHigh));
        }
        return best;
    }

    private void reset() {
        visits = 0;
        leaves = 0;
        paths = 0;
        target = 0;
    }
}
