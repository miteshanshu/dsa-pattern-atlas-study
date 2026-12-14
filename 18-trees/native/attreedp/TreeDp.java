package atlas.attreedp;

import java.util.ArrayList;
import java.util.List;

/** Two ways a subtree's answer travels up: a pair of states, and one aggregate. */
public final class TreeDp {

    /** A node is either not covered yet, covered with no camera here, or holds a camera. */
    public static final int NEEDS = 0;
    public static final int COVERED = 1;
    public static final int CAMERA = 2;

    private int cameras;
    private int visits;
    private long best;
    private long total;
    private int splits;

    public int cameras() {
        return cameras;
    }

    public int visits() {
        return visits;
    }

    public long best() {
        return best;
    }

    public long total() {
        return total;
    }

    public int splits() {
        return splits;
    }

    /** The fewest cameras that watch every node, read from the three states each subtree reports. */
    public int minCameras(DpNode root) {
        cameras = 0;
        visits = 0;
        if (root == null) {
            return 0;
        }
        if (watch(root) == NEEDS) {
            cameras++;
        }
        return cameras;
    }

    private int watch(DpNode node) {
        if (node == null) {
            return COVERED;
        }
        visits++;
        int left = watch(node.left);
        int right = watch(node.right);
        if (left == NEEDS || right == NEEDS) {
            cameras++;
            return CAMERA;
        }
        if (left == CAMERA || right == CAMERA) {
            return COVERED;
        }
        return NEEDS;
    }

    /** The largest product of the two sums a single edge can make, from one pass of subtree sums. */
    public long maxProduct(DpNode root) {
        total = sum(root);
        best = 0;
        splits = 0;
        long whole = total;
        gather(root, whole);
        return best % 1000000007L;
    }

    private long sum(DpNode node) {
        if (node == null) {
            return 0;
        }
        return node.value + sum(node.left) + sum(node.right);
    }

    private long gather(DpNode node, long whole) {
        if (node == null) {
            return 0;
        }
        long below = node.value + gather(node.left, whole) + gather(node.right, whole);
        long other = whole - below;
        splits++;
        if (below * other > best) {
            best = below * other;
        }
        return below;
    }

    /** The sum of every subtree, which is the aggregate the second technique passes up. */
    public long[] subtreeSums(DpNode root) {
        List<Long> out = new ArrayList<>();
        sums(root, out);
        long[] values = new long[out.size()];
        for (int at = 0; at < values.length; at++) {
            values[at] = out.get(at);
        }
        return values;
    }

    private long sums(DpNode node, List<Long> out) {
        if (node == null) {
            return 0;
        }
        long below = node.value + sums(node.left, out) + sums(node.right, out);
        out.add(below);
        return below;
    }

    /** The queue form written back as references, which is how the problems state a tree. */
    public static DpNode fromQueue(Integer[] queue) {
        if (queue.length == 0 || queue[0] == null) {
            return null;
        }
        DpNode root = new DpNode(queue[0]);
        java.util.List<DpNode> open = new ArrayList<>();
        open.add(root);
        int at = 1;
        for (int index = 0; index < open.size() && at < queue.length; index++) {
            DpNode node = open.get(index);
            Integer leftValue = queue[at++];
            if (leftValue != null) {
                node.left = new DpNode(leftValue);
                open.add(node.left);
            }
            if (at < queue.length) {
                Integer rightValue = queue[at++];
                if (rightValue != null) {
                    node.right = new DpNode(rightValue);
                    open.add(node.right);
                }
            }
        }
        return root;
    }

    /** The slot form written back as references. */
    public static DpNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        DpNode[] built = new DpNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            DpNode node = new DpNode(slots[index]);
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
