package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * Balances a search tree by reading it in order and rebuilding from the middle outwards.
 *
 * <p>The order in order of a search tree is its values in increasing order, and a sorted sequence
 * builds a height-balanced tree by taking the middle of each range as the node. So the two rows fit
 * together: read the values once, then rebuild from the middle, and the result is balanced by
 * construction rather than by rotations.</p>
 *
 * <p>The old shape is thrown away. That is the trade this reading makes: it costs the whole tree in
 * space for the collected order and one pass over it, and it leaves the tree balanced with the
 * smallest possible height, where a rotation reading would keep the nodes and pay in pointers
 * instead.</p>
 */
public final class BstRebalance {

    private final BstNode root;
    private final List<Integer> order = new ArrayList<>();
    private int calls;
    private int nodes;

    private BstRebalance(BstNode root) {
        this.root = root;
    }

    /** Prepares a rebalance of a tree. */
    public static BstRebalance of(BstNode root) {
        return new BstRebalance(root);
    }

    /** Reads the tree in order and rebuilds it balanced, resetting the counts of the last build. */
    public BstNode rebalance() {
        order.clear();
        calls = 0;
        nodes = 0;
        collect(root);
        int[] values = new int[order.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = order.get(i);
        }
        return build(values, 0, values.length - 1);
    }

    private void collect(BstNode node) {
        if (node == null) {
            return;
        }
        collect(node.left);
        order.add(node.value);
        collect(node.right);
    }

    private BstNode build(int[] values, int low, int high) {
        calls++;
        if (low > high) {
            return null;
        }
        int middle = (low + high) >>> 1;
        BstNode node = new BstNode(values[middle]);
        nodes++;
        node.left = build(values, low, middle - 1);
        node.right = build(values, middle + 1, high);
        return node;
    }

    /** The values read by the last rebalance, in order. */
    public List<Integer> orderValues() {
        return new ArrayList<>(order);
    }

    /** The nodes the last rebalance made. */
    public int nodes() {
        return nodes;
    }

    /** The recursive calls the last rebalance made while rebuilding. */
    public int calls() {
        return calls;
    }
}
