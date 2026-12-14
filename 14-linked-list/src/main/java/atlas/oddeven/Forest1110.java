package atlas.oddeven;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Problem 1110, Delete Nodes And Return Forest: cut the named nodes out and keep the pieces. */
public final class Forest1110 {
    public List<TNode> delNodes(TNode root, int[] toDelete) {
        Set<Integer> gone = new HashSet<>();
        for (int value : toDelete) {
            gone.add(value);
        }
        List<TNode> forest = new ArrayList<>();
        if (root != null && !gone.contains(root.value)) {
            forest.add(root);
        }
        cut(root, gone, forest);
        return forest;
    }

    private void cut(TNode node, Set<Integer> gone, List<TNode> forest) {
        if (node == null) {
            return;
        }
        if (node.left != null) {
            if (gone.contains(node.left.value)) {
                TNode child = node.left;
                node.left = null;
                cut(child, gone, forest);
            } else {
                cut(node.left, gone, forest);
            }
        }
        if (node.right != null) {
            if (gone.contains(node.right.value)) {
                TNode child = node.right;
                node.right = null;
                cut(child, gone, forest);
            } else {
                cut(node.right, gone, forest);
            }
        }
        if (gone.contains(node.value)) {
            if (node.left != null) {
                forest.add(node.left);
            }
            if (node.right != null) {
                forest.add(node.right);
            }
        }
    }

    /** The forest as a sorted list of level order readings, for the demo and the tests. */
    public static List<String> readings(List<TNode> forest) {
        List<String> out = new ArrayList<>();
        for (TNode root : forest) {
            out.add(levelOrder(root));
        }
        out.sort(String::compareTo);
        return out;
    }

    private static String levelOrder(TNode root) {
        List<String> out = new ArrayList<>();
        List<TNode> level = new ArrayList<>();
        level.add(root);
        boolean started = false;
        while (!level.isEmpty()) {
            List<TNode> next = new ArrayList<>();
            for (TNode node : level) {
                if (node == null) {
                    if (started) {
                        out.add("null");
                    }
                    continue;
                }
                started = true;
                out.add(Integer.toString(node.value));
                next.add(node.left);
                next.add(node.right);
            }
            level = next;
            while (!out.isEmpty() && out.get(out.size() - 1).equals("null")) {
                out.remove(out.size() - 1);
            }
        }
        return out.toString();
    }
}
