package atlas.atbst;

/**
 * Builds a height-balanced search tree from values that are already in order, by splitting the
 * range in the middle and recursing on the two halves.
 *
 * <p>A sorted sequence gives the tree away. The middle value has as many values below it as above
 * it, so making it the root leaves two halves of nearly equal size, and recursing on each half
 * builds two subtrees of nearly equal height. Every node is chosen the same way, so the finished
 * tree is balanced by construction rather than by repair.</p>
 *
 * <p>The range is carried as two indexes into the same array, so no copy is made and every value is
 * read once. Taking the lower middle and taking the upper middle build different trees of the same
 * height, which is why a judge that accepts any balanced answer accepts both.</p>
 *
 * <p>The linked-list form cannot index into the middle, so it builds the shape first and fills the
 * values in order afterwards: the recursion walks left, then the node, then right, and a cursor over
 * the list hands out the values in exactly that order.</p>
 */
public final class BstBalanced {

    private final int[] values;
    private int calls;
    private int nodes;

    private BstBalanced(int[] values) {
        this.values = values.clone();
    }

    /** Prepares a build from values that are already in increasing order. */
    public static BstBalanced of(int... sorted) {
        return new BstBalanced(sorted);
    }

    /** Builds with the lower middle of each range as its root. */
    public BstNode build() {
        calls = 0;
        nodes = 0;
        return build(0, values.length - 1, false);
    }

    /** Builds with the upper middle of each range as its root. */
    public BstNode buildUpperMiddle() {
        calls = 0;
        nodes = 0;
        return build(0, values.length - 1, true);
    }

    private BstNode build(int low, int high, boolean upper) {
        calls++;
        if (low > high) {
            return null;
        }
        int middle = upper ? (low + high + 1) / 2 : (low + high) / 2;
        BstNode node = new BstNode(values[middle]);
        nodes++;
        node.left = build(low, middle - 1, upper);
        node.right = build(middle + 1, high, upper);
        return node;
    }

    /** The recursive calls made by the last build. */
    public int calls() {
        return calls;
    }

    /** The nodes made by the last build. */
    public int nodes() {
        return nodes;
    }

    /** The height of a tree, counting one for a single node and zero for an empty tree. */
    public static int height(BstNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    /** Whether every node's two subtrees differ in height by at most one. */
    public static boolean balanced(BstNode node) {
        return node == null || (Math.abs(height(node.left) - height(node.right)) <= 1
                && balanced(node.left) && balanced(node.right));
    }

    /** One link of a singly linked list of values in increasing order. */
    public static final class Chain {

        /** The value of this link. */
        public final int value;
        /** The next link, or null at the end of the chain. */
        public Chain next;

        private Chain(int value) {
            this.value = value;
        }

        /** Builds a chain from values given in increasing order. */
        public static Chain of(int... values) {
            Chain head = null;
            Chain tail = null;
            for (int value : values) {
                Chain link = new Chain(value);
                if (head == null) {
                    head = link;
                } else {
                    tail.next = link;
                }
                tail = link;
            }
            return head;
        }

        /** The length of the chain. */
        public int size() {
            int count = 0;
            for (Chain link = this; link != null; link = link.next) {
                count++;
            }
            return count;
        }
    }

    /**
     * The linked-list form: build the shape from the count, then fill the values in order, which is
     * the order the recursion visits the nodes.
     */
    public static final class FromList {

        private Chain cursor;
        private int calls;

        /** Builds the tree from a chain of values in increasing order. */
        public BstNode build(Chain head) {
            cursor = head;
            calls = 0;
            return build(head == null ? 0 : head.size());
        }

        private BstNode build(int size) {
            calls++;
            if (size == 0) {
                return null;
            }
            BstNode left = build(size / 2);
            BstNode node = new BstNode(cursor.value);
            cursor = cursor.next;
            node.left = left;
            node.right = build(size - size / 2 - 1);
            return node;
        }

        /** The recursive calls made by the last build. */
        public int calls() {
            return calls;
        }
    }
}
