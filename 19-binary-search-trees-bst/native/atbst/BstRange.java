package atlas.atbst;

/**
 * Adds the values of a search tree that fall inside a range, skipping the subtrees the ordering
 * rule already rules out.
 *
 * <p>A search tree says where every value in a subtree stands. If a node's value is below the low
 * end of the range, then every value in its left subtree is below it too, so the whole left subtree
 * is outside the range and the walk goes right without visiting it. If the value is above the high
 * end, the whole right subtree is outside and the walk goes left. Inside the range the value is
 * added and both sides are visited.</p>
 *
 * <p>The rule is what makes the walk cheaper than a full traversal: a range that covers a small part
 * of the tree skips most of it, and a range that covers everything visits everything. The counts the
 * class keeps make that visible: visits for the nodes looked at, and prunes for the subtrees that
 * were ruled out without being entered.</p>
 */
public final class BstRange {

    private int visits;
    private int prunes;
    private long sum;

    private BstRange() {
    }

    /** Prepares a range walk. */
    public static BstRange of() {
        return new BstRange();
    }

    /** Adds the values between the two ends, pruning the subtrees the ordering rule rules out. */
    public BstRange sumInRange(BstNode root, int low, int high) {
        visits = 0;
        prunes = 0;
        sum = 0;
        walk(root, low, high);
        return this;
    }

    private void walk(BstNode node, int low, int high) {
        if (node == null) {
            return;
        }
        visits++;
        if (node.value < low) {
            prunes++;
            walk(node.right, low, high);
            return;
        }
        if (node.value > high) {
            prunes++;
            walk(node.left, low, high);
            return;
        }
        sum += node.value;
        walk(node.left, low, high);
        walk(node.right, low, high);
    }

    /** Adds the values between the two ends by visiting every node, for comparison. */
    public BstRange sumFull(BstNode root, int low, int high) {
        visits = 0;
        prunes = 0;
        sum = 0;
        full(root, low, high);
        return this;
    }

    private void full(BstNode node, int low, int high) {
        if (node == null) {
            return;
        }
        visits++;
        if (node.value >= low && node.value <= high) {
            sum += node.value;
        }
        full(node.left, low, high);
        full(node.right, low, high);
    }

    /** The sum of the last walk. */
    public long sum() {
        return sum;
    }

    /** The nodes looked at by the last walk. */
    public int visits() {
        return visits;
    }

    /** The subtrees the last walk ruled out without entering. */
    public int prunes() {
        return prunes;
    }
}
