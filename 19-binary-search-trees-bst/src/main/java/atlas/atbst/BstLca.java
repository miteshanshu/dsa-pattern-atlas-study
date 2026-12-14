package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/**
 * The lowest common ancestor of two values in a search tree, found by one descent along the rule,
 * and the same answer found by comparing the two search paths.
 *
 * <p>The rule settles the question at every node. When both values are smaller the answer is
 * somewhere on the left, when both are larger it is somewhere on the right, and when they part, or
 * one of them is the node itself, the node is the answer. One descent therefore answers the
 * question in the depth of the tree, and no walk of either subtree is needed.</p>
 *
 * <p>The same answer can be found without the rule by writing down the path of each search and
 * taking the last value the two paths share, which costs both paths and needs a list.</p>
 */
public final class BstLca {

    private int steps;
    private final List<Integer> path = new ArrayList<>();

    /** The lowest node whose interval holds both values, or null when the tree is empty. */
    public Integer lca(BstNode root, int a, int b) {
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (a < node.value && b < node.value) {
                node = node.left;
            } else if (a > node.value && b > node.value) {
                node = node.right;
            } else {
                return node.value;
            }
        }
        return null;
    }

    /** The same answer as a recursion, which carries the two values down the calls. */
    public Integer lcaRecursive(BstNode node, int a, int b) {
        if (node == null) {
            return null;
        }
        steps++;
        path.add(node.value);
        if (a < node.value && b < node.value) {
            return lcaRecursive(node.left, a, b);
        }
        if (a > node.value && b > node.value) {
            return lcaRecursive(node.right, a, b);
        }
        return node.value;
    }

    /** The last value the two search paths share, or null when both searches leave the tree. */
    public Integer lcaByPaths(BstNode root, int a, int b) {
        boolean[] hit = new boolean[2];
        List<Integer> first = searchPath(root, a, hit, 0);
        List<Integer> second = searchPath(root, b, hit, 1);
        Integer shared = null;
        for (int i = 0; i < first.size() && i < second.size(); i++) {
            if (!first.get(i).equals(second.get(i))) {
                break;
            }
            shared = first.get(i);
        }
        if (shared != null && !hit[0] && !hit[1] && first.equals(second)) {
            return null;
        }
        return shared;
    }

    private List<Integer> searchPath(BstNode root, int value, boolean[] hit, int which) {
        List<Integer> out = new ArrayList<>();
        BstNode node = root;
        while (node != null) {
            steps++;
            out.add(node.value);
            if (value < node.value) {
                node = node.left;
            } else if (value > node.value) {
                node = node.right;
            } else {
                hit[which] = true;
                break;
            }
        }
        return out;
    }

    /** The two routes side by side, each from its own count. */
    public String routes(BstNode root, int a, int b) {
        reset();
        Integer one = lca(root, a, b);
        int down = steps;
        reset();
        Integer two = lcaByPaths(root, a, b);
        int both = steps;
        return "descent " + one + " in " + down + " steps, paths " + two + " in " + both + " steps";
    }

    /** The values the last call compared, from the root down. */
    public int[] visited() {
        int[] out = new int[path.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = path.get(i);
        }
        return out;
    }

    /** The comparisons made since the last reset. */
    public int steps() {
        return steps;
    }

    /** Clears the count and the path. */
    public void reset() {
        steps = 0;
        path.clear();
    }
}
