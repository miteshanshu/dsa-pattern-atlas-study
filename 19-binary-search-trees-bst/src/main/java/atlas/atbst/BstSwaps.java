package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * Finds the two values a search tree has had exchanged, by reading the tree in order and watching
 * for the places where the order stops increasing.
 *
 * <p>A search tree read in order gives its values in increasing order. Two values out of place
 * therefore show up as descents: a value smaller than the one before it. The pair of values that
 * are neighbours in the order breaks it once, so the descent names both of them. A pair that is
 * far apart breaks it twice, and the first descent names the larger value while the last descent
 * names the smaller one, which is why both ends are kept rather than the first pair alone.</p>
 *
 * <p>One pass is enough: a remembered previous node, one comparison per adjacent pair, and two
 * references that are overwritten as the descents are found. The array form does the same work on
 * a collected order and answers the same question by index, which shows that the two readings
 * agree and that the walk costs the height of the tree in stack space while the array costs the
 * whole tree.</p>
 */
public final class BstSwaps {

    private final BstNode root;
    private final List<BstNode> order = new ArrayList<>();
    private BstNode previous;
    private BstNode first;
    private BstNode second;
    private int inversions;
    private int comparisons;

    private BstSwaps(BstNode root) {
        this.root = root;
    }

    /** Prepares the detector over a tree. */
    public static BstSwaps of(BstNode root) {
        return new BstSwaps(root);
    }

    /** Reads the tree once in order and records where it stops increasing. */
    public BstSwaps detect() {
        order.clear();
        previous = null;
        first = null;
        second = null;
        inversions = 0;
        comparisons = 0;
        walk(root);
        return this;
    }

    private void walk(BstNode node) {
        if (node == null) {
            return;
        }
        walk(node.left);
        order.add(node);
        if (previous != null) {
            comparisons++;
            if (previous.value > node.value) {
                inversions++;
                if (first == null) {
                    first = previous;
                }
                second = node;
            }
        }
        previous = node;
        walk(node.right);
    }

    /** The descents found by the last {@link #detect()}. */
    public int inversions() {
        return inversions;
    }

    /** The adjacent pairs compared by the last {@link #detect()}. */
    public int comparisons() {
        return comparisons;
    }

    /** Whether the two misplaced values are neighbours in the order, so one descent names both. */
    public boolean adjacentPair() {
        return inversions == 1;
    }

    /** Whether the last {@link #detect()} found anything out of place. */
    public boolean found() {
        return first != null;
    }

    /** The larger of the two misplaced values. */
    public int firstValue() {
        if (first == null) {
            throw new IllegalStateException("the order never decreases");
        }
        return first.value;
    }

    /** The smaller of the two misplaced values. */
    public int secondValue() {
        if (second == null) {
            throw new IllegalStateException("the order never decreases");
        }
        return second.value;
    }

    /** The values of the last {@link #detect()}, in order. */
    public List<Integer> orderValues() {
        List<Integer> values = new ArrayList<>(order.size());
        for (BstNode node : order) {
            values.add(node.value);
        }
        return values;
    }

    /** The tree with the two misplaced values exchanged, and every link where it was. */
    public BstNode repaired() {
        if (first == null) {
            return root;
        }
        return exchange(root, first.value, second.value);
    }

    /**
     * A copy of the tree with two values exchanged, which is how a broken tree is built from a
     * clean one without touching a value that never changes.
     */
    public static BstNode exchange(BstNode node, int one, int other) {
        if (node == null) {
            return null;
        }
        int value = node.value == one ? other : node.value == other ? one : node.value;
        BstNode fresh = new BstNode(value);
        fresh.left = exchange(node.left, one, other);
        fresh.right = exchange(node.right, one, other);
        return fresh;
    }

    /** The same question answered on a collected order, by position rather than by node. */
    public static final class ArrayForm {

        private final int[] values;
        private int inversions;
        private int firstIndex = -1;
        private int lastIndex = -1;
        private int comparisons;

        /** Reads the order into an array and scans it once. */
        public ArrayForm(int[] values) {
            this.values = values.clone();
            for (int i = 1; i < this.values.length; i++) {
                comparisons++;
                if (this.values[i - 1] > this.values[i]) {
                    inversions++;
                    if (firstIndex < 0) {
                        firstIndex = i - 1;
                    }
                    lastIndex = i;
                }
            }
        }

        /** The descents in the array. */
        public int inversions() {
            return inversions;
        }

        /** The adjacent pairs compared. */
        public int comparisons() {
            return comparisons;
        }

        /** The larger of the two misplaced values, by position. */
        public int firstValue() {
            if (firstIndex < 0) {
                throw new IllegalStateException("the order never decreases");
            }
            return values[firstIndex];
        }

        /** The smaller of the two misplaced values, by position. */
        public int secondValue() {
            if (lastIndex < 0) {
                throw new IllegalStateException("the order never decreases");
            }
            return values[lastIndex];
        }

        /** The array with the two misplaced values exchanged. */
        public int[] repaired() {
            int[] fixed = values.clone();
            if (firstIndex < 0) {
                return fixed;
            }
            int held = fixed[firstIndex];
            fixed[firstIndex] = fixed[lastIndex];
            fixed[lastIndex] = held;
            return fixed;
        }
    }
}
