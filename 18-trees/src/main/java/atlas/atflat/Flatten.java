package atlas.atflat;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Flattening a tree into one right chain, by the reverse preorder walk and by rewiring in place. */
public final class Flatten {

    private FlatNode tail;
    private int visits;
    private int steps;
    private int links;

    public int visits() {
        return visits;
    }

    public int steps() {
        return steps;
    }

    public int links() {
        return links;
    }

    /** The tree flattened into a right chain in preorder order, by the reverse preorder walk. */
    public FlatNode reversePreorder(FlatNode root) {
        visits = 0;
        tail = null;
        walk(root);
        return tail;
    }

    private void walk(FlatNode node) {
        if (node == null) {
            return;
        }
        visits++;
        walk(node.right);
        walk(node.left);
        node.left = null;
        node.right = tail;
        links++;
        tail = node;
    }

    /** The same chain built by moving each left subtree under the right end of its own right subtree. */
    public FlatNode rewire(FlatNode root) {
        steps = 0;
        links = 0;
        FlatNode node = root;
        while (node != null) {
            steps++;
            if (node.left != null) {
                FlatNode last = node.left;
                while (last.right != null) {
                    last = last.right;
                }
                last.right = node.right;
                links++;
                node.right = node.left;
                links++;
                node.left = null;
                links++;
            }
            node = node.right;
        }
        return root;
    }

    /** The values of the right chain, which is what a flattened tree should be. */
    public static int[] chain(FlatNode root) {
        List<Integer> values = new ArrayList<>();
        FlatNode node = root;
        while (node != null) {
            values.add(node.value);
            node = node.right;
        }
        int[] out = new int[values.size()];
        for (int at = 0; at < out.length; at++) {
            out[at] = values.get(at);
        }
        return out;
    }

    /** Whether every node of the tree has no left child. */
    public static boolean isChain(FlatNode root) {
        FlatNode node = root;
        while (node != null) {
            if (node.left != null) {
                return false;
            }
            node = node.right;
        }
        return true;
    }

    /** The preorder of a tree, which is the order the flattened chain must keep. */
    public static int[] preorderOf(FlatNode root) {
        List<Integer> out = new ArrayList<>();
        pre(root, out);
        int[] values = new int[out.size()];
        for (int at = 0; at < values.length; at++) {
            values[at] = out.get(at);
        }
        return values;
    }

    private static void pre(FlatNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.value);
        pre(node.left, out);
        pre(node.right, out);
    }

    /** A copy of the tree, so one build can be flattened twice. */
    public static FlatNode copy(FlatNode node) {
        if (node == null) {
            return null;
        }
        return new FlatNode(node.value, copy(node.left), copy(node.right));
    }

    /** The slot form written back as references. */
    public static FlatNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        FlatNode[] built = new FlatNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            FlatNode node = new FlatNode(slots[index]);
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

    /** The queue form written back as references, which is how the problems state a tree. */
    public static FlatNode fromQueue(Integer[] queue) {
        if (queue.length == 0 || queue[0] == null) {
            return null;
        }
        FlatNode root = new FlatNode(queue[0]);
        Deque<FlatNode> open = new ArrayDeque<>();
        open.add(root);
        int at = 1;
        while (!open.isEmpty() && at < queue.length) {
            FlatNode node = open.poll();
            Integer leftValue = queue[at++];
            if (leftValue != null) {
                node.left = new FlatNode(leftValue);
                open.add(node.left);
            }
            if (at < queue.length) {
                Integer rightValue = queue[at++];
                if (rightValue != null) {
                    node.right = new FlatNode(rightValue);
                    open.add(node.right);
                }
            }
        }
        return root;
    }

    /** The queue form of a tree, so a result can be compared with an official answer. */
    public static Integer[] slots(FlatNode root) {
        List<FlatNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            FlatNode node = queue.get(at);
            int index = where.get(at);
            at++;
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        return values.toArray(new Integer[0]);
    }
}
