package atlas.atbal;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class BalOracle {

    private BalOracle() {
    }

    /** Whether every slot's two subtrees differ in height by at most one, over the slots. */
    public static boolean balanced(Integer[] slots) {
        return height(slots, 0) >= 0;
    }

    private static int height(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return 0;
        }
        int left = height(slots, 2 * index + 1);
        int right = height(slots, 2 * index + 2);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }

    /** Whether the in-order reading of the slots is strictly increasing. */
    public static boolean searchTree(Integer[] slots) {
        Integer previous = null;
        for (int index : inOrder(slots)) {
            if (previous != null && slots[index] <= previous) {
                return false;
            }
            previous = slots[index];
        }
        return true;
    }

    private static java.util.List<Integer> inOrder(Integer[] slots) {
        java.util.List<Integer> order = new java.util.ArrayList<>();
        walk(slots, 0, order);
        return order;
    }

    private static void walk(Integer[] slots, int index, java.util.List<Integer> order) {
        if (index >= slots.length || slots[index] == null) {
            return;
        }
        walk(slots, 2 * index + 1, order);
        order.add(index);
        walk(slots, 2 * index + 2, order);
    }

    /** The value of the lowest common ancestor of two values, found by walking the slots. */
    public static int lca(Integer[] slots, int first, int second) {
        int at = indexOf(slots, first);
        int other = indexOf(slots, second);
        while (at != other) {
            if (at > other) {
                at = (at - 1) / 2;
            } else {
                other = (other - 1) / 2;
            }
        }
        return slots[at];
    }

    private static int indexOf(Integer[] slots, int value) {
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] != null && slots[index] == value) {
                return index;
            }
        }
        return -1;
    }

    /** The array form written back as references. */
    public static BalNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        BalNode[] built = new BalNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            BalNode node = new BalNode(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                node.left = built[left];
            }
            if (right < slots.length) {
                node.right = built[right];
            }
            built[index] = node;
        }
        return built[0];
    }

    /** The node holding a value, for the ancestor problem's tests. */
    public static BalNode find(BalNode root, int value) {
        if (root == null) {
            return null;
        }
        if (root.value == value) {
            return root;
        }
        BalNode left = find(root.left, value);
        return left != null ? left : find(root.right, value);
    }
}
