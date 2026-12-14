package atlas.attreerep;

import java.util.ArrayList;
import java.util.List;

/**
 * The array form of a binary tree: a slot per position, the left child of slot i at 2i+1 and the
 * right child at 2i+2, and a missing child written as a gap.
 */
public final class ArrayTree {

    private final Integer[] slots;

    public ArrayTree(Integer[] levelOrder) {
        if (levelOrder == null) {
            throw new IllegalArgumentException("null array");
        }
        this.slots = levelOrder.clone();
    }

    public int slots() {
        return slots.length;
    }

    /** How many slots hold a value rather than a gap. */
    public int size() {
        int held = 0;
        for (Integer slot : slots) {
            if (slot != null) {
                held++;
            }
        }
        return held;
    }

    public int leftOf(int index) {
        check(index);
        return 2 * index + 1;
    }

    public int rightOf(int index) {
        check(index);
        return 2 * index + 2;
    }

    /** The slot above this one, or -1 when this slot holds the root. */
    public int parentOf(int index) {
        check(index);
        return index == 0 ? -1 : (index - 1) / 2;
    }

    private void check(int index) {
        if (index < 0 || index >= slots.length) {
            throw new IllegalArgumentException("no slot " + index);
        }
    }

    /** The pointer form, built from the slots; a gap means the child is missing. */
    public BinNode toNodes() {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        BinNode[] built = new BinNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            BinNode node = new BinNode(slots[index]);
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

    /** The array form of a pointer tree, written by slot so the two forms line up. */
    public static ArrayTree fromNodes(BinNode root) {
        List<BinNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        int widest = -1;
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        for (int at = 0; at < queue.size(); at++) {
            BinNode node = queue.get(at);
            int index = where.get(at);
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (index > widest) {
                widest = index;
            }
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        if (widest < 0) {
            return new ArrayTree(new Integer[0]);
        }
        Integer[] slots = new Integer[widest + 1];
        for (int index = 0; index <= widest; index++) {
            slots[index] = index < values.size() ? values.get(index) : null;
        }
        return new ArrayTree(slots);
    }

    public List<Integer> held() {
        List<Integer> found = new ArrayList<>();
        for (Integer slot : slots) {
            if (slot != null) {
                found.add(slot);
            }
        }
        return found;
    }
}
