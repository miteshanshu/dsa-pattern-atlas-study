package atlas.atmorris;

import java.util.ArrayList;
import java.util.List;

/** The threaded walk: an inorder read with no stack and no recursion. */
public final class Morris {

    private int threads;
    private int unthreads;
    private int steps;

    public int threads() {
        return threads;
    }

    public int unthreads() {
        return unthreads;
    }

    public int steps() {
        return steps;
    }

    /** The inorder values, read by borrowing each node's right reference as a way back. */
    public int[] inorder(MorNode root) {
        threads = 0;
        unthreads = 0;
        steps = 0;
        List<Integer> out = new ArrayList<>();
        MorNode current = root;
        while (current != null) {
            steps++;
            if (current.left == null) {
                out.add(current.value);
                current = current.right;
            } else {
                MorNode last = current.left;
                while (last.right != null && last.right != current) {
                    last = last.right;
                }
                if (last.right == null) {
                    last.right = current;
                    threads++;
                    current = current.left;
                } else {
                    last.right = null;
                    unthreads++;
                    out.add(current.value);
                    current = current.right;
                }
            }
        }
        int[] values = new int[out.size()];
        for (int at = 0; at < values.length; at++) {
            values[at] = out.get(at);
        }
        return values;
    }

    /** The shape of a tree, so a test can prove the walk gave every thread back. */
    public static String shape(MorNode node) {
        if (node == null) {
            return "#";
        }
        return "(" + node.value + shape(node.left) + shape(node.right) + ")";
    }

    /** The slot form written back as references. */
    public static MorNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        MorNode[] built = new MorNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            MorNode node = new MorNode(slots[index]);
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

    /** A search tree built by inserting the values in order, which is how the problems state one. */
    public static MorNode searchTree(int[] values) {
        MorNode root = null;
        for (int value : values) {
            root = insert(root, value);
        }
        return root;
    }

    private static MorNode insert(MorNode node, int value) {
        if (node == null) {
            return new MorNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }
        return node;
    }
}
