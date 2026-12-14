package atlas.atpaths;

import java.util.ArrayList;
import java.util.List;

/**
 * Walks that keep one buffer and give it back: every root to leaf path is recorded when the walk
 * reaches a leaf, and the buffer is unwound on the way back up.
 */
public final class PathWalk {

    private int visits;
    private int leaves;
    private int copies;
    private int deepest;

    public int visits() {
        return visits;
    }

    public int leaves() {
        return leaves;
    }

    public int copies() {
        return copies;
    }

    public int deepest() {
        return deepest;
    }

    /** Every root to leaf path, in left to right order. */
    public List<List<Integer>> allPaths(PathsNode root) {
        reset();
        List<List<Integer>> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        collect(root, new ArrayList<>(), found);
        return found;
    }

    private void collect(PathsNode node, List<Integer> path, List<List<Integer>> found) {
        visits++;
        path.add(node.value);
        deepest = Math.max(deepest, path.size());
        if (node.left == null && node.right == null) {
            leaves++;
            found.add(new ArrayList<>(path));
            copies++;
            path.remove(path.size() - 1);
            return;
        }
        if (node.left != null) {
            collect(node.left, path, found);
        }
        if (node.right != null) {
            collect(node.right, path, found);
        }
        path.remove(path.size() - 1);
    }

    /** The directions from the root to the first node holding the value, or an empty string. */
    public String pathTo(PathsNode root, int value) {
        reset();
        if (root == null) {
            return "";
        }
        StringBuilder steps = new StringBuilder();
        return search(root, value, steps) ? steps.toString() : "";
    }

    private boolean search(PathsNode node, int value, StringBuilder steps) {
        visits++;
        if (node.value == value) {
            return true;
        }
        if (node.left != null) {
            steps.append('L');
            if (search(node.left, value, steps)) {
                return true;
            }
            steps.setLength(steps.length() - 1);
        }
        if (node.right != null) {
            steps.append('R');
            if (search(node.right, value, steps)) {
                return true;
            }
            steps.setLength(steps.length() - 1);
        }
        return false;
    }

    private void reset() {
        visits = 0;
        leaves = 0;
        copies = 0;
        deepest = 0;
    }
}
