package atlas.greedy;

import java.util.PriorityQueue;

/**
 * Builds the cheapest prefix code for a set of weights, by always merging the two lightest.
 *
 * <p>A prefix code is a binary tree whose leaves are the symbols, and the cost of the code is the sum of each
 * weight times the depth of its leaf. Building the tree from the bottom means every merge joins two subtrees
 * and adds their combined weight to the cost, so the total cost is the sum of the merged weights.</p>
 *
 * <p>Merging the two lightest each time is the greedy choice, and it is exact: the two lightest leaves are the
 * deepest in some best tree, because swapping a deeper leaf with a lighter one never raises the cost, so
 * joining them first costs nothing that a better tree avoids. The heap makes finding the two lightest a
 * logarithmic step, and the tree is built in one pass over the weights.</p>
 */
public final class Huffman {

    private Huffman() {
    }

    /** The cost of the merged tree, the number of merges and the depth of every weight's leaf. */
    public static final class Run {

        private final int cost;
        private final int steps;
        private final int[] lengths;

        Run(int cost, int steps, int[] lengths) {
            this.cost = cost;
            this.steps = steps;
            this.lengths = lengths;
        }

        /** The sum of the merged weights, which is the cost of the code. */
        public int cost() {
            return cost;
        }

        /** How many merges the build made. */
        public int steps() {
            return steps;
        }

        /** The depth of each weight's leaf, in the order the weights were given. */
        public int[] lengths() {
            return lengths;
        }
    }

    private static final class Node {

        private final int weight;
        private final int leaf;
        private final Node left;
        private final Node right;

        Node(int weight, int leaf, Node left, Node right) {
            this.weight = weight;
            this.leaf = leaf;
            this.left = left;
            this.right = right;
        }
    }

    /** Merges the two lightest weights until one tree is left, and reads the cost and the depths. */
    public static Run merge(int[] weights) {
        if (weights.length == 0) {
            return new Run(0, 0, new int[0]);
        }
        PriorityQueue<Node> heap = new PriorityQueue<>((a, b) -> a.weight == b.weight ? a.leaf - b.leaf
                : a.weight - b.weight);
        for (int at = 0; at < weights.length; at++) {
            heap.add(new Node(weights[at], at, null, null));
        }
        int cost = 0;
        int steps = 0;
        while (heap.size() > 1) {
            Node first = heap.poll();
            Node second = heap.poll();
            cost += first.weight + second.weight;
            steps++;
            heap.add(new Node(first.weight + second.weight, Math.min(first.leaf, second.leaf), first, second));
        }
        int[] lengths = new int[weights.length];
        depth(heap.peek(), 0, lengths);
        return new Run(cost, steps, lengths);
    }

    private static void depth(Node node, int level, int[] lengths) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            lengths[node.leaf] = level;
            return;
        }
        depth(node.left, level + 1, lengths);
        depth(node.right, level + 1, lengths);
    }

    /** The cost of the merged tree alone. */
    public static int cost(int[] weights) {
        return merge(weights).cost();
    }

    /**
     * The cheapest merge cost by trying every order of merges.
     *
     * <p>Each step joins any two of the weights still standing, so the search walks every possible tree and
     * returns the smallest total. It is exponential and meant for a handful of weights only, which is what
     * makes it a check on the heap reading rather than an answer.</p>
     */
    public static int brute(int[] weights) {
        int[] live = new int[weights.length];
        System.arraycopy(weights, 0, live, 0, weights.length);
        return walk(live, weights.length);
    }

    private static int walk(int[] live, int size) {
        if (size <= 1) {
            return 0;
        }
        int best = Integer.MAX_VALUE;
        for (int first = 0; first < size; first++) {
            for (int second = first + 1; second < size; second++) {
                int merged = live[first] + live[second];
                int[] next = new int[size - 1];
                int at = 0;
                for (int keep = 0; keep < size; keep++) {
                    if (keep != first && keep != second) {
                        next[at++] = live[keep];
                    }
                }
                next[at] = merged;
                int total = merged + walk(next, size - 1);
                if (total < best) {
                    best = total;
                }
            }
        }
        return best;
    }
}
