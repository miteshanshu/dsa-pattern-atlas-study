package atlas.atbst;

/**
 * One value with a left and a right reference, the node every row of this chapter shares.
 *
 * <p>The class is deliberately open: the ordering rule of a search tree is a property of the
 * shape, not of the constructor, so an invalid shape can be built here and then judged by the
 * engine. That is what makes the rule testable.</p>
 */
public final class BstNode {

    public final int value;
    public BstNode left;
    public BstNode right;

    public BstNode(int value) {
        this.value = value;
    }

    public BstNode(int value, BstNode left, BstNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }

    /**
     * Builds any shape from a slot array, where the children of slot i sit at 2i + 1 and 2i + 2.
     *
     * <p>A hole keeps its slot, so a value after a hole stays where the array put it. This form
     * can build a shape no insertion would ever produce, which is the point.</p>
     */
    public static BstNode fromSlots(Integer[] slots) {
        if (slots == null || slots.length == 0 || slots[0] == null) {
            return null;
        }
        BstNode[] built = new BstNode[slots.length];
        built[0] = new BstNode(slots[0]);
        for (int i = 1; i < slots.length; i++) {
            if (slots[i] == null) {
                continue;
            }
            int parent = (i - 1) / 2;
            if (built[parent] == null) {
                throw new IllegalArgumentException("slot " + i + " has no parent");
            }
            built[i] = new BstNode(slots[i]);
            if (i % 2 == 1) {
                built[parent].left = built[i];
            } else {
                built[parent].right = built[i];
            }
        }
        return built[0];
    }

    /**
     * Builds a shape from the level-order form a judge prints, where a hole is skipped rather
     * than kept, so the next value belongs to the next node that still has room.
     */
    public static BstNode fromQueue(Integer[] values) {
        if (values == null || values.length == 0 || values[0] == null) {
            return null;
        }
        BstNode root = new BstNode(values[0]);
        java.util.ArrayDeque<BstNode> queue = new java.util.ArrayDeque<>();
        queue.add(root);
        int i = 1;
        while (i < values.length && !queue.isEmpty()) {
            BstNode node = queue.remove();
            if (i < values.length && values[i] != null) {
                node.left = new BstNode(values[i]);
                queue.add(node.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                node.right = new BstNode(values[i]);
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }

    /** The values of this shape in level order, holes written as nulls and the tail trimmed. */
    public static Integer[] toQueue(BstNode root) {
        java.util.ArrayList<Integer> out = new java.util.ArrayList<>();
        java.util.ArrayList<BstNode> queue = new java.util.ArrayList<>();
        if (root != null) {
            queue.add(root);
        }
        for (int i = 0; i < queue.size(); i++) {
            BstNode node = queue.get(i);
            if (node == null) {
                out.add(null);
                continue;
            }
            out.add(node.value);
            queue.add(node.left);
            queue.add(node.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1) == null) {
            out.remove(out.size() - 1);
        }
        return out.toArray(new Integer[0]);
    }
}
