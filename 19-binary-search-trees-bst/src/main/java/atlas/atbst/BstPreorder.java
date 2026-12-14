package atlas.atbst;

/**
 * Builds a search tree from the order its nodes are visited before their subtrees, using one
 * upper bound instead of a range.
 *
 * <p>The preorder of a search tree gives each node before both of its subtrees, so the first value
 * is the root and everything that follows belongs either to its left subtree or to its right. The
 * rule that separates them is the root's own value: while the next value is not above the root
 * it belongs to the left subtree, and the first value above it starts the right subtree, which is why a
 * repeated value lands on the left.</p>
 *
 * <p>One bound is enough because the walk already carries the other one. A node's right subtree
 * inherits the bound its parent was given, and its left subtree takes the node's own value as a new
 * bound, so the recursion never needs to know the lower end: the pointer into the order has already
 * passed every value below it. The array is read once and each value is compared once against the
 * bound in force, which makes the build linear in the number of values and the recursion as deep as
 * the tree is tall.</p>
 */
public final class BstPreorder {

    private final int[] values;
    private int index;
    private int calls;
    private int boundChecks;

    private BstPreorder(int[] values) {
        this.values = values.clone();
    }

    /** Prepares a build from a preorder sequence. */
    public static BstPreorder of(int... preorder) {
        return new BstPreorder(preorder);
    }

    /** Builds the tree and resets the counts of the previous build. */
    public BstNode build() {
        index = 0;
        calls = 0;
        boundChecks = 0;
        return build(Integer.MAX_VALUE);
    }

    private BstNode build(int bound) {
        calls++;
        if (index == values.length) {
            return null;
        }
        boundChecks++;
        if (values[index] > bound) {
            return null;
        }
        BstNode node = new BstNode(values[index]);
        index++;
        node.left = build(node.value);
        node.right = build(bound);
        return node;
    }

    /** The recursive calls made by the last build. */
    public int calls() {
        return calls;
    }

    /** The comparisons against a bound made by the last build. */
    public int boundChecks() {
        return boundChecks;
    }

    /** The values of the sequence the last build read. */
    public int size() {
        return values.length;
    }

    /**
     * The same tree built by inserting each value into a search tree, which compares along a path
     * instead of reading the sequence once.
     */
    public static final class Naive {

        private final BstEngine engine = new BstEngine();

        /** Inserts every value in the order given. */
        public Naive(int... preorder) {
            for (int value : preorder) {
                engine.insert(value);
            }
        }

        /** The tree the insertions produced. */
        public BstNode root() {
            return engine.root();
        }

        /** The comparisons the insertions made. */
        public int comparisons() {
            return engine.steps();
        }

        /** The height of the tree. */
        public int height() {
            return engine.height();
        }
    }
}
