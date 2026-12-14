package atlas.atlrv;

import java.util.ArrayList;
import java.util.List;

/** The left and right views of one tree, read two ways: a level walk and a depth-first walk. */
public final class LrvViews {

    private int visits;
    private int levels;

    public int visits() {
        return visits;
    }

    public int levels() {
        return levels;
    }

    /** The first value on each level, top to bottom. */
    public List<Integer> leftByLevel(LrvNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        List<LrvNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) {
            found.add(level.get(0).value);
            List<LrvNode> next = new ArrayList<>();
            for (LrvNode node : level) {
                visits++;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            level = next;
            levels++;
        }
        return found;
    }

    /** The last value on each level, top to bottom. */
    public List<Integer> rightByLevel(LrvNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        List<LrvNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) {
            found.add(level.get(level.size() - 1).value);
            List<LrvNode> next = new ArrayList<>();
            for (LrvNode node : level) {
                visits++;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            level = next;
            levels++;
        }
        return found;
    }

    /** The first value met at each depth, walking left first. */
    public List<Integer> leftByDepth(LrvNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        sweep(root, 0, found);
        return found;
    }

    /** The first value met at each depth, walking right first. */
    public List<Integer> rightByDepth(LrvNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        sweepRight(root, 0, found);
        return found;
    }

    private void sweep(LrvNode node, int depth, List<Integer> found) {
        if (node == null) {
            return;
        }
        visits++;
        if (depth == found.size()) {
            found.add(node.value);
        }
        levels = Math.max(levels, depth + 1);
        sweep(node.left, depth + 1, found);
        sweep(node.right, depth + 1, found);
    }

    private void sweepRight(LrvNode node, int depth, List<Integer> found) {
        if (node == null) {
            return;
        }
        visits++;
        if (depth == found.size()) {
            found.add(node.value);
        }
        levels = Math.max(levels, depth + 1);
        sweepRight(node.right, depth + 1, found);
        sweepRight(node.left, depth + 1, found);
    }

    private void reset() {
        visits = 0;
        levels = 0;
    }
}
