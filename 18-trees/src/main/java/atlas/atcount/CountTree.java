package atlas.atcount;

import java.util.ArrayList;
import java.util.List;

/** Counting the nodes of a complete tree by comparing the two heights at each step. */
public final class CountTree {

    private int visits;
    private int perfects;

    public int visits() {
        return visits;
    }

    public int perfects() {
        return perfects;
    }

    /** The number of nodes, found by finishing one perfect subtree at a time. */
    public int countComplete(CountNode root) {
        visits = 0;
        perfects = 0;
        return count(root);
    }

    private int count(CountNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        if (leftHeight == rightHeight) {
            perfects++;
            return (1 << leftHeight) + count(node.right);
        }
        perfects++;
        return (1 << rightHeight) + count(node.left);
    }

    /** The height of a tree, which on a complete tree is found by following the left children only. */
    public int height(CountNode node) {
        int height = 0;
        while (node != null) {
            height++;
            node = node.left;
        }
        return height;
    }

    /** The number of nodes by visiting every one of them, for comparison. */
    public int countAll(CountNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countAll(node.left) + countAll(node.right);
    }

    /** Whether every level but the last is full and the last is filled from the left. */
    public boolean isComplete(CountNode root) {
        List<CountNode> open = new ArrayList<>();
        open.add(root);
        boolean seenGap = false;
        for (int at = 0; at < open.size(); at++) {
            CountNode node = open.get(at);
            if (node == null) {
                seenGap = true;
                continue;
            }
            if (seenGap) {
                return false;
            }
            open.add(node.left);
            open.add(node.right);
        }
        return true;
    }

    /** A complete tree of the given size, filled level by level from the left. */
    public static CountNode complete(int size) {
        if (size <= 0) {
            return null;
        }
        CountNode[] nodes = new CountNode[size];
        for (int at = 0; at < size; at++) {
            nodes[at] = new CountNode(at + 1);
        }
        for (int at = 0; at < size; at++) {
            int left = 2 * at + 1;
            int right = 2 * at + 2;
            if (left < size) {
                nodes[at].left = nodes[left];
            }
            if (right < size) {
                nodes[at].right = nodes[right];
            }
        }
        return nodes[0];
    }

    /** The slot form written back as references, for a tree the tests build by hand. */
    public static CountNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        CountNode[] built = new CountNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            CountNode node = new CountNode(slots[index]);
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
}
