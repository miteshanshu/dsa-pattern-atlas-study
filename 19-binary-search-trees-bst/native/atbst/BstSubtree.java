package atlas.atbst;

/**
 * Finds the largest search tree inside a binary tree by reporting from the children up.
 *
 * <p>A subtree is a search tree only when both of its subtrees are, and when the node's value sits
 * strictly between the largest value of the left subtree and the smallest value of the right one.
 * That is a question about the children, so it is answered after them: each call returns whether
 * its own subtree is a search tree, how many nodes it holds, its smallest and largest values, and
 * the sum of its values, and the parent decides from those four answers.</p>
 *
 * <p>An empty child is reported as a search tree with no nodes, which is what makes a leaf a search
 * tree without a special case. A subtree that is not a search tree reports nothing about its
 * values, because its parent cannot use them.</p>
 */
public final class BstSubtree {

    private int visits;
    private int largestSize;
    private int bestSum;

    /** Prepares a search of a tree. */
    public static BstSubtree of() {
        return new BstSubtree();
    }

    /** Walks the tree once from the leaves up and records the largest search subtree. */
    public BstSubtree find(BstNode root) {
        visits = 0;
        largestSize = 0;
        bestSum = 0;
        report(root);
        return this;
    }

    /** The nodes visited by the last walk. */
    public int visits() {
        return visits;
    }

    /** The number of nodes in the largest search subtree, or zero when the tree is empty. */
    public int largestSize() {
        return largestSize;
    }

    /** The largest sum of a search subtree, counting an empty one as zero. */
    public int bestSum() {
        return bestSum;
    }

    /** What one subtree reports to its parent. */
    public static final class Report {

        /** Whether this subtree is a search tree. */
        public final boolean search;
        /** How many nodes it holds. */
        public final int size;
        /** Its smallest value, meaningless unless it is a search tree. */
        public final int min;
        /** Its largest value, meaningless unless it is a search tree. */
        public final int max;
        /** The sum of its values. */
        public final int sum;

        Report(boolean search, int size, int min, int max, int sum) {
            this.search = search;
            this.size = size;
            this.min = min;
            this.max = max;
            this.sum = sum;
        }
    }

    private Report report(BstNode node) {
        if (node == null) {
            return new Report(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }
        visits++;
        Report left = report(node.left);
        Report right = report(node.right);
        int size = left.size + right.size + 1;
        int sum = left.sum + right.sum + node.value;
        boolean search = left.search && right.search && left.max < node.value && node.value < right.min;
        if (search) {
            if (size > largestSize) {
                largestSize = size;
            }
            if (sum > bestSum) {
                bestSum = sum;
            }
            return new Report(true, size, Math.min(left.min, node.value), Math.max(right.max, node.value), sum);
        }
        return new Report(false, size, 0, 0, sum);
    }
}
